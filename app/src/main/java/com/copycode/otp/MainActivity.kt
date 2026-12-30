package com.copycode.otp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.copycode.otp.system.PermissionUtils
import com.copycode.otp.ui.MainViewModel
import com.copycode.otp.ui.components.SegmentedPillTabs
import com.copycode.otp.ui.components.SegmentedTabItem
import com.copycode.otp.ui.components.StatusChip
import com.copycode.otp.ui.screens.HistoryScreen
import com.copycode.otp.ui.screens.HomeScreen
import com.copycode.otp.ui.screens.SettingsScreen
import com.copycode.otp.ui.theme.CopyCodeTheme

private enum class AppRoute(val route: String, val label: String, val icon: ImageVector) {
    HOME("home", "خانه", Icons.Rounded.Home),
    HISTORY("history", "تاریخچه", Icons.Rounded.History),
    SETTINGS("settings", "تنظیمات", Icons.Rounded.Settings)
}

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        handleIncomingIntent(intent)

        setContent {
            val settings by viewModel.settings.collectAsStateWithLifecycle()
            CopyCodeTheme(themeMode = settings.themeMode) {
                CopyCodeRoot(viewModel = viewModel)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIncomingIntent(intent)
    }

    private fun handleIncomingIntent(intent: Intent?) {
        if (intent == null) return
        when (intent.action) {
            Intent.ACTION_SEND -> {
                if (intent.type?.startsWith("text/plain") == true) {
                    val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT).orEmpty()
                    if (sharedText.isNotBlank()) {
                        viewModel.handleExternalText(sharedText, sourceLabel = "Manual")
                    }
                }
            }

            Intent.ACTION_PROCESS_TEXT -> {
                val selectedText = intent.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT)?.toString().orEmpty()
                if (selectedText.isNotBlank()) {
                    viewModel.handleExternalText(selectedText, sourceLabel = "Manual")
                }
            }
        }
    }
}

@Composable
private fun CopyCodeRoot(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = AppRoute.entries.firstOrNull {
        it.route == backStackEntry?.destination?.route
    } ?: AppRoute.HOME

    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val history by viewModel.history.collectAsStateWithLifecycle()
    val heroState by viewModel.heroState.collectAsStateWithLifecycle()
    val scanResults by viewModel.scanResults.collectAsStateWithLifecycle()
    val permissionStatus by viewModel.permissionStatus.collectAsStateWithLifecycle()
    val isMonitorRunning by viewModel.isMonitorRunning.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.refreshPermissions()
                viewModel.syncMonitorService()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(Unit) {
        viewModel.snackbarMessages.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { _ ->
        viewModel.refreshPermissions()
        val updated = viewModel.permissionStatus.value
        if (updated.readSms) {
            viewModel.scanSmsInbox()
        }
    }

    val requestAllPermissionsAndScan: () -> Unit = {
        val status = viewModel.permissionStatus.value
        if (status.readSms) {
            viewModel.scanSmsInbox()
            if (!status.postNotifications) {
                viewModel.showMessage("اسکن انجام شد؛ برای نمایش اعلان کدهای جدید، مجوز اعلان را فعال کنید.")
            }
        } else {
            permissionLauncher.launch(PermissionUtils.requiredRuntimePermissions())
        }
    }

    val requestAllPermissionsOnly: () -> Unit = {
        permissionLauncher.launch(PermissionUtils.requiredRuntimePermissions())
    }

    val colors = CopyCodeTheme.colors
    val statusDotColor: Color = when (permissionStatus.statusDotColorKey) {
        "green" -> colors.success
        "amber" -> colors.warning
        else -> colors.error
    }
    val statusLabel: String = when (permissionStatus.statusDotColorKey) {
        "green" -> "آماده و فعال"
        "amber" -> "دسترسی ناقص"
        else -> "نیاز به مجوز"
    }

    val navigateTo: (AppRoute) -> Unit = { route ->
        if (currentRoute != route) {
            navController.navigate(route.route) {
                popUpTo(AppRoute.HOME.route) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    Scaffold(
        containerColor = colors.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val isWide = maxWidth >= 600.dp

            if (isWide) {
                Row(modifier = Modifier.fillMaxSize()) {
                    NavigationRail(
                        containerColor = colors.card,
                        contentColor = colors.textPrimary,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "کپی کد",
                                style = MaterialTheme.typography.titleSmall,
                                color = colors.textPrimary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            AppRoute.entries.forEach { route ->
                                NavigationRailItem(
                                    selected = currentRoute == route,
                                    onClick = { navigateTo(route) },
                                    icon = { Icon(route.icon, contentDescription = route.label) },
                                    label = { Text(route.label) }
                                )
                            }
                        }
                    }

                    Column(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        AppHeaderBar(
                            statusLabel = statusLabel,
                            statusDotColor = statusDotColor,
                            isDark = colors.isDark,
                            onToggleTheme = viewModel::toggleDarkLight,
                            onOpenSettings = { navigateTo(AppRoute.SETTINGS) },
                            showSettingsShortcut = currentRoute != AppRoute.SETTINGS
                        )
                        AppNavHost(
                            navController = navController,
                            viewModel = viewModel,
                            settings = settings,
                            history = history,
                            heroState = heroState,
                            scanResults = scanResults,
                            permissionStatus = permissionStatus,
                        isMonitorRunning = isMonitorRunning,
                            isMonitorRunning = isMonitorRunning,
                            onScanOrRequestPermissions = requestAllPermissionsAndScan,
                            onRequestPermissions = requestAllPermissionsOnly,
                            onNavigateToHistory = { navigateTo(AppRoute.HISTORY) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            } else {
                Column(modifier = Modifier.fillMaxSize()) {
                    AppHeaderBar(
                        statusLabel = statusLabel,
                        statusDotColor = statusDotColor,
                        isDark = colors.isDark,
                        onToggleTheme = viewModel::toggleDarkLight,
                        onOpenSettings = { navigateTo(AppRoute.SETTINGS) },
                        showSettingsShortcut = true
                    )

                    SegmentedPillTabs(
                        items = AppRoute.entries.map { SegmentedTabItem(it, it.label) },
                        selected = currentRoute,
                        onSelect = navigateTo,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )

                    AppNavHost(
                        navController = navController,
                        viewModel = viewModel,
                        settings = settings,
                        history = history,
                        heroState = heroState,
                        scanResults = scanResults,
                        permissionStatus = permissionStatus,
                        onScanOrRequestPermissions = requestAllPermissionsAndScan,
                        onRequestPermissions = requestAllPermissionsOnly,
                        onNavigateToHistory = { navigateTo(AppRoute.HISTORY) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun AppHeaderBar(
    statusLabel: String,
    statusDotColor: Color,
    isDark: Boolean,
    onToggleTheme: () -> Unit,
    onOpenSettings: () -> Unit,
    showSettingsShortcut: Boolean
) {
    val colors = CopyCodeTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(colors.accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "ک",
                    color = colors.accentBright,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = "کپی کد",
                style = MaterialTheme.typography.titleLarge,
                color = colors.textPrimary
            )
            StatusChip(label = statusLabel, dotColor = statusDotColor)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onToggleTheme) {
                Icon(
                    imageVector = if (isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                    contentDescription = "تغییر پوسته",
                    tint = colors.textSecondary
                )
            }
            if (showSettingsShortcut) {
                IconButton(onClick = onOpenSettings) {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = "تنظیمات",
                        tint = colors.textSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun AppNavHost(
    navController: androidx.navigation.NavHostController,
    viewModel: MainViewModel,
    settings: com.copycode.otp.data.settings.AppSettings,
    history: List<com.copycode.otp.data.local.OtpHistoryEntity>,
    heroState: com.copycode.otp.ui.HeroState,
    scanResults: List<com.copycode.otp.domain.otp.OtpMatch>,
    permissionStatus: com.copycode.otp.system.PermissionStatus,
    isMonitorRunning: Boolean,
    onScanOrRequestPermissions: () -> Unit,
    onRequestPermissions: () -> Unit,
    onNavigateToHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = AppRoute.HOME.route,
        modifier = modifier
    ) {
        composable(AppRoute.HOME.route) {
            HomeScreen(
                heroState = heroState,
                latestHistory = history.firstOrNull(),
                scanResults = scanResults,
                permissionStatus = permissionStatus,
                keepOriginalDigits = settings.keepOriginalDigits,
                onReadClipboard = viewModel::extractFromClipboard,
                onScanSms = onScanOrRequestPermissions,
                onCopyCode = viewModel::copyCodeDirectly,
                onSendNotification = viewModel::sendNotificationForHero,
                onClearClipboardNow = viewModel::clearClipboardImmediately,
                onExtractManual = viewModel::extractManual,
                onOpenHistory = onNavigateToHistory
            )
        }
        composable(AppRoute.HISTORY.route) {
            HistoryScreen(
                historyEnabled = settings.historyEnabled,
                items = history,
                keepOriginalDigits = settings.keepOriginalDigits,
                onEnableHistory = { viewModel.setHistoryEnabled(true) },
                onCopy = viewModel::copyCodeDirectly,
                onDelete = viewModel::deleteHistoryItem,
                onDeleteAll = viewModel::deleteAllHistory
            )
        }
        composable(AppRoute.SETTINGS.route) {
            SettingsScreen(
                settings = settings,
                permissionStatus = permissionStatus,
                isMonitorRunning = isMonitorRunning,
                onThemeSelected = viewModel::setThemeMode,
                onRequestPermissions = onRequestPermissions,
                onAutoListenSmsChanged = viewModel::setAutoListenSms,
                onBackgroundMonitorChanged = viewModel::setBackgroundMonitorEnabled,
                onAutoCopyOverlayChanged = viewModel::setAutoCopyOverlayEnabled,
                onAutoCopyNotificationChanged = viewModel::setAutoCopyFromNotificationListener,
                onKeepOriginalDigitsChanged = viewModel::setKeepOriginalDigits,
                onAutoClearSecondsChanged = viewModel::setAutoClearSeconds,
                onShowToastChanged = viewModel::setShowToastOnCopy,
                onSilentNotificationChanged = viewModel::setSilentNotification,
                onHistoryEnabledChanged = viewModel::setHistoryEnabled,
                onAddIgnoredSender = viewModel::addIgnoredSender,
                onRemoveIgnoredSender = viewModel::removeIgnoredSender,
                onAddIgnoredKeyword = viewModel::addIgnoredKeyword,
                onRemoveIgnoredKeyword = viewModel::removeIgnoredKeyword
            )
        }
    }
}
