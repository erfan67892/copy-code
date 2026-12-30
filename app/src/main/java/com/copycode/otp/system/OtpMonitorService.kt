package com.copycode.otp.system

import android.Manifest
import android.app.Service
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.database.ContentObserver
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.provider.Telephony
import android.util.Log
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.copycode.otp.CopyCodeApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Persistent foreground monitoring service keeping Copy Code alive on MIUI/HyperOS
 * and Android 10-15+ devices when the app UI is closed.
 *
 * Uses two complementary offline SMS detection paths:
 * 1) Dynamic BroadcastReceiver for SMS_RECEIVED (SYSTEM_HIGH_PRIORITY)
 * 2) Lightweight ContentObserver on Telephony.Sms.Inbox.CONTENT_URI (tracks _id > lastSeenSmsId)
 *
 * Duplicates across static receiver, dynamic receiver, and ContentObserver are suppressed
 * cleanly by RecentOtpDeduplicator inside OtpProcessingCoordinator.
 */
class OtpMonitorService : Service() {

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var dynamicSmsReceiver: BroadcastReceiver? = null
    private var smsObserver: ContentObserver? = null
    @Volatile
    private var lastSeenSmsId: Long = 0L

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        startForegroundCompat()
        registerDynamicSmsReceiver()
        initAndRegisterSmsObserver()
        _isRunning.value = true
        Log.d(TAG, "OtpMonitorService created and active")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForegroundCompat()
        if (smsObserver == null) {
            initAndRegisterSmsObserver()
        }
        _isRunning.value = true
        return START_STICKY
    }

    private fun startForegroundCompat() {
        try {
            val notification = OtpNotificationHelper.buildMonitorNotification(this)
            val fgsType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
            } else {
                0
            }
            ServiceCompat.startForeground(
                this,
                OtpNotificationHelper.MONITOR_NOTIFICATION_ID,
                notification,
                fgsType
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to enter foreground state in OtpMonitorService", e)
            stopSelf()
        }
    }

    private fun registerDynamicSmsReceiver() {
        if (dynamicSmsReceiver != null) return
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent?) {
                if (intent?.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return
                val messages = try {
                    Telephony.Sms.Intents.getMessagesFromIntent(intent)
                } catch (e: Exception) {
                    Log.e(TAG, "Dynamic SMS receiver PDU parse failed", e)
                    return
                }
                if (messages.isNullOrEmpty()) return

                val grouped = LinkedHashMap<String, StringBuilder>()
                for (sms in messages) {
                    val sender = sms.originatingAddress.orEmpty()
                    val body = sms.messageBody.orEmpty()
                    grouped.getOrPut(sender) { StringBuilder() }.append(body)
                }

                val now = System.currentTimeMillis()
                serviceScope.launch {
                    for ((sender, bodyBuilder) in grouped) {
                        try {
                            OtpProcessingCoordinator.processMessage(
                                context = applicationContext,
                                sender = sender,
                                body = bodyBuilder.toString(),
                                source = "SMS",
                                isNotificationSource = false,
                                timestampMillis = now
                            )
                        } catch (e: Exception) {
                            Log.e(TAG, "Dynamic SMS processing failed", e)
                        }
                    }
                }
            }
        }

        val filter = IntentFilter(Telephony.Sms.Intents.SMS_RECEIVED_ACTION).apply {
            priority = IntentFilter.SYSTEM_HIGH_PRIORITY
        }
        try {
            ContextCompat.registerReceiver(
                this,
                receiver,
                filter,
                ContextCompat.RECEIVER_EXPORTED
            )
            dynamicSmsReceiver = receiver
            Log.d(TAG, "Registered dynamic SMS_RECEIVED receiver")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to register dynamic SMS receiver", e)
        }
    }

    private fun initAndRegisterSmsObserver() {
        val hasReadSms = ContextCompat.checkSelfPermission(
            this, Manifest.permission.READ_SMS
        ) == PackageManager.PERMISSION_GRANTED
        if (!hasReadSms) {
            Log.d(TAG, "READ_SMS not granted; skipping inbox ContentObserver")
            return
        }

        // Initialize lastSeenSmsId to the current max _id so old SMS never re-trigger on startup
        serviceScope.launch {
            val currentMax = queryLatestInboxSmsId()
            lastSeenSmsId = currentMax
            runCatching {
                (applicationContext as CopyCodeApp).settingsRepository.updateLastSmsId(currentMax)
            }
            Log.d(TAG, "Initialized SMS ContentObserver baseline lastSeenSmsId=$currentMax")
        }

        val observer = object : ContentObserver(Handler(Looper.getMainLooper())) {
            override fun onChange(selfChange: Boolean, uri: Uri?) {
                super.onChange(selfChange, uri)
                serviceScope.launch {
                    checkForNewlyInsertedSms()
                }
            }
        }

        try {
            contentResolver.registerContentObserver(
                Telephony.Sms.Inbox.CONTENT_URI,
                true,
                observer
            )
            smsObserver = observer
            Log.d(TAG, "Registered SMS Inbox ContentObserver")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to register SMS ContentObserver", e)
        }
    }

    private fun queryLatestInboxSmsId(): Long {
        return try {
            contentResolver.query(
                Telephony.Sms.Inbox.CONTENT_URI,
                arrayOf(Telephony.Sms._ID),
                null,
                null,
                "${Telephony.Sms._ID} DESC LIMIT 1"
            )?.use { cursor ->
                if (cursor.moveToFirst()) cursor.getLong(0) else 0L
            } ?: 0L
        } catch (e: SecurityException) {
            Log.w(TAG, "READ_SMS denied querying latest SMS id: ${e.message}")
            0L
        } catch (e: Exception) {
            Log.w(TAG, "Failed querying latest SMS id: ${e.message}")
            0L
        }
    }

    private suspend fun checkForNewlyInsertedSms() {
        val projection = arrayOf(
            Telephony.Sms._ID,
            Telephony.Sms.ADDRESS,
            Telephony.Sms.BODY,
            Telephony.Sms.DATE
        )
        val selection = "${Telephony.Sms._ID} > ?"
        val selectionArgs = arrayOf(lastSeenSmsId.toString())
        val sortOrder = "${Telephony.Sms._ID} ASC"

        val newMessages = mutableListOf<Triple<Long, String, String>>()
        try {
            contentResolver.query(
                Telephony.Sms.Inbox.CONTENT_URI,
                projection,
                selection,
                selectionArgs,
                sortOrder
            )?.use { cursor ->
                val idIdx = cursor.getColumnIndex(Telephony.Sms._ID)
                val addrIdx = cursor.getColumnIndex(Telephony.Sms.ADDRESS)
                val bodyIdx = cursor.getColumnIndex(Telephony.Sms.BODY)

                while (cursor.moveToNext()) {
                    val id = if (idIdx >= 0) cursor.getLong(idIdx) else continue
                    val sender = if (addrIdx >= 0) cursor.getString(addrIdx).orEmpty() else ""
                    val body = if (bodyIdx >= 0) cursor.getString(bodyIdx).orEmpty() else ""
                    if (id > lastSeenSmsId) {
                        lastSeenSmsId = id
                        newMessages.add(Triple(id, sender, body))
                    }
                }
            }
        } catch (e: SecurityException) {
            Log.w(TAG, "READ_SMS missing in ContentObserver check", e)
            return
        } catch (e: Exception) {
            Log.e(TAG, "Error querying new inbox SMS", e)
            return
        }

        for ((id, sender, body) in newMessages) {
            try {
                OtpProcessingCoordinator.processMessage(
                    context = applicationContext,
                    sender = sender,
                    body = body,
                    source = "SMS-Observer",
                    isNotificationSource = false,
                    smsId = id,
                    timestampMillis = System.currentTimeMillis()
                )
            } catch (e: Exception) {
                Log.e(TAG, "ContentObserver OTP processing failed for smsId=$id", e)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _isRunning.value = false
        dynamicSmsReceiver?.let {
            try {
                unregisterReceiver(it)
            } catch (e: Exception) {
                Log.w(TAG, "unregisterReceiver failed: ${e.message}")
            }
            dynamicSmsReceiver = null
        }
        smsObserver?.let {
            try {
                contentResolver.unregisterContentObserver(it)
            } catch (e: Exception) {
                Log.w(TAG, "unregisterContentObserver failed: ${e.message}")
            }
            smsObserver = null
        }
        serviceScope.cancel()
        Log.d(TAG, "OtpMonitorService destroyed and cleaned up")
    }

    companion object {
        private const val TAG = "CopyOtp"

        private val _isRunning = MutableStateFlow(false)
        val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()

        fun start(context: Context) {
            val intent = Intent(context.applicationContext, OtpMonitorService::class.java)
            try {
                ContextCompat.startForegroundService(context.applicationContext, intent)
                Log.d(TAG, "Requested startForegroundService for OtpMonitorService")
            } catch (e: Exception) {
                Log.e(TAG, "Unable to start OtpMonitorService (likely FGS restriction)", e)
            }
        }

        fun stop(context: Context) {
            val intent = Intent(context.applicationContext, OtpMonitorService::class.java)
            try {
                context.applicationContext.stopService(intent)
                _isRunning.value = false
                Log.d(TAG, "Stopped OtpMonitorService")
            } catch (e: Exception) {
                Log.w(TAG, "Unable to stop OtpMonitorService: ${e.message}")
            }
        }
    }
}
