package com.copycode.otp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.copycode.otp.data.settings.AppSettings
import com.copycode.otp.data.settings.ThemeMode
import com.copycode.otp.system.PermissionStatus
import com.copycode.otp.system.PermissionUtils
import com.copycode.otp.ui.components.SegmentedPillTabs
import com.copycode.otp.ui.components.SegmentedTabItem
import com.copycode.otp.ui.components.StatusChip
import com.copycode.otp.ui.components.formatDiagnosticTimestamp
import com.copycode.otp.ui.theme.CopyCodeTheme

@Composable
fun SettingsScreen(
    settings: AppSettings,
    permissionStatus: PermissionStatus,
    isMonitorRunning: Boolean,
    onThemeSelected: (ThemeMode) -> Unit,
    onRequestPermissions: () -> Unit,
    onAutoListenSmsChanged: (Boolean) -> Unit,
    onBackgroundMonitorChanged: (Boolean) -> Unit,
    onAutoCopyOverlayChanged: (Boolean) -> Unit,
    onAutoCopyNotificationChanged: (Boolean) -> Unit,
    onKeepOriginalDigitsChanged: (Boolean) -> Unit,
    onAutoClearSecondsChanged: (Int) -> Unit,
    onShowToastChanged: (Boolean) -> Unit,
    onSilentNotificationChanged: (Boolean) -> Unit,
    onHistoryEnabledChanged: (Boolean) -> Unit,
    onAddIgnoredSender: (String) -> Unit,
    onRemoveIgnoredSender: (String) -> Unit,
    onAddIgnoredKeyword: (String) -> Unit,
    onRemoveIgnoredKeyword: (String) -> Unit
) {
    val context = LocalContext.current
    val colors = CopyCodeTheme.colors
    var senderInput by remember { mutableStateOf("") }
    var keywordInput by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Theme selector
        item {
            SettingsCard(title = "پوسته ظاهری") {
                SegmentedPillTabs(
                    items = ThemeMode.entries.map { SegmentedTabItem(it, it.labelFa) },
                    selected = settings.themeMode,
                    onSelect = onThemeSelected
                )
            }
        }

        // 2. Auto-listen SMS, Background Monitor & Notifications
        item {
            SettingsCard(title = "شنود خودکار پیامک و اعلان‌ها") {
                PermissionRow("دریافت پیامک (RECEIVE_SMS)", permissionStatus.receiveSms)
                PermissionRow("خواندن پیامک (READ_SMS)", permissionStatus.readSms)
                PermissionRow("ارسال اعلان (POST_NOTIFICATIONS)", permissionStatus.postNotifications)
                PermissionRow("شنود اعلان‌ها (Notification Listener)", permissionStatus.notificationListener)
                PermissionRow(
                    "معافیت از محدودیت باتری",
                    permissionStatus.ignoringBatteryOptimizations,
                    activeText = "معاف",
                    inactiveText = "محدود"
                )
                PermissionRow(
                    "نمایش روی سایر برنامه‌ها (SYSTEM_ALERT_WINDOW)",
                    permissionStatus.overlayGranted
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onRequestPermissions,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = colors.accent, contentColor = Color.White)
                    ) {
                        Text("درخواست مجوزها", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = { PermissionUtils.openNotificationListenerSettings(context) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, colors.borderStrong)
                    ) {
                        Text("تنظیمات شنود اعلان", color = colors.textPrimary, maxLines = 1)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { PermissionUtils.requestIgnoreBatteryOptimizations(context) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, colors.borderStrong)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.BatteryChargingFull,
                            contentDescription = null,
                            tint = if (permissionStatus.ignoringBatteryOptimizations) colors.success else colors.warning,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("معافیت باتری", color = colors.textPrimary, maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = { PermissionUtils.openOverlayPermissionSettings(context) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, colors.borderStrong)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Layers,
                            contentDescription = null,
                            tint = if (permissionStatus.overlayGranted) colors.success else colors.accentBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text("مجوز روی برنامه‌ها", color = colors.textPrimary, maxLines = 1)
                    }
                }

                HorizontalDivider(color = colors.border)

                SwitchRow(
                    title = "شنود خودکار پیامک",
                    subtitle = "استخراج فوری کد تایید هنگام دریافت SMS جدید",
                    checked = settings.autoListenSms,
                    onCheckedChange = onAutoListenSmsChanged
                )
                SwitchRow(
                    title = "سرویس پایش پایدار در پس‌زمینه",
                    subtitle = "با اعلان ثابت کم‌اهمیت، گیرنده پویا و ContentObserver مانع توقف شنود پیامک در MIUI/HyperOS می‌شود.",
                    checked = settings.backgroundMonitorEnabled,
                    onCheckedChange = onBackgroundMonitorChanged
                )
                SwitchRow(
                    title = "کپی خودکار واقعی در پس‌زمینه (نمایش روی برنامه‌های دیگر)",
                    subtitle = "اختیاری: اگر مجوز SYSTEM_ALERT_WINDOW فعال باشد، هنگام بسته بودن اپ کد بدون نیاز به لمس اعلان کپی می‌شود.",
                    checked = settings.autoCopyOverlayEnabled,
                    onCheckedChange = onAutoCopyOverlayChanged
                )
                SwitchRow(
                    title = "کپی خودکار از شنود اعلان‌ها",
                    subtitle = "برای فعال شدن باید هم دسترسی سیستم (Notification Listener) و هم این کلید روشن باشد.",
                    checked = settings.autoCopyFromNotificationListener,
                    onCheckedChange = onAutoCopyNotificationChanged
                )
            }
        }

        // 3. Xiaomi / Poco (MIUI / HyperOS) & Android 13 Guide with one-tap shortcuts
        item {
            SettingsCard(title = "راهنمای شیائومی / پوکو (MIUI / HyperOS) و اندروید ۱۳") {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.PhoneAndroid, contentDescription = null, tint = colors.warning, modifier = Modifier.size(18.dp))
                    Text(
                        text = "برای عملکرد بدون توقف در پس‌زمینه موارد زیر را بررسی کنید:",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary
                    )
                }

                GuideStep("۱", "شروع خودکار (Autostart) را برای «کپی کد» فعال کنید.")
                GuideStep("۲", "در بخش صرفه‌جویی باتری (Battery saver) گزینه No restrictions را انتخاب کنید.")
                GuideStep("۳", "در Other permissions مقدار Service SMS را روی Always allow قرار دهید (در صورت نیاز Display pop-up windows while running in the background را نیز مجاز کنید).")
                GuideStep("۴", "اگر APK را دستی (Sideload) در اندروید ۱۳ نصب کرده‌اید، قبل از فعال‌سازی شنود اعلان‌ها وارد App Info شده و Allow restricted settings را بزنید.")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { PermissionUtils.openMiuiAutostartSettings(context) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, colors.borderStrong)
                    ) {
                        Icon(Icons.Rounded.RocketLaunch, contentDescription = null, tint = colors.warning, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Autostart", color = colors.textPrimary, maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = { PermissionUtils.openMiuiOtherPermissions(context) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, colors.borderStrong)
                    ) {
                        Icon(Icons.Rounded.Tune, contentDescription = null, tint = colors.accentBright, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Other perms", color = colors.textPrimary, maxLines = 1)
                    }
                }

                OutlinedButton(
                    onClick = { PermissionUtils.openAppDetailsSettings(context) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, colors.borderStrong)
                ) {
                    Icon(Icons.Rounded.Settings, contentDescription = null, tint = colors.accentBright, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("باز کردن صفحه اطلاعات برنامه (App Info)", color = colors.textPrimary)
                }
            }
        }

        // 4. Offline Diagnostics Card
        item {
            SettingsCard(title = "عیب‌یابی آفلاین") {
                val diag = settings.diagnostics
                DiagnosticRow(
                    "سرویس پایش پس‌زمینه (OtpMonitorService)",
                    if (isMonitorRunning) "فعال" else "متوقف",
                    valueColor = if (isMonitorRunning) colors.success else colors.warning
                )
                DiagnosticRow(
                    "محدودیت باتری",
                    if (permissionStatus.ignoringBatteryOptimizations) "معاف" else "محدود",
                    valueColor = if (permissionStatus.ignoringBatteryOptimizations) colors.success else colors.warning
                )
                DiagnosticRow(
                    "مجوز نمایش روی سایر برنامه‌ها",
                    if (permissionStatus.overlayGranted) "فعال" else "غیرفعال",
                    valueColor = if (permissionStatus.overlayGranted) colors.success else colors.textSecondary
                )
                DiagnosticRow("آخرین شناسه پیامک (ContentObserver)", if (diag.lastSmsId > 0L) diag.lastSmsId.toString() else "—")
                DiagnosticRow("آخرین پیامک دریافتی", formatDiagnosticTimestamp(diag.lastSmsBroadcastMillis))
                DiagnosticRow("آخرین اعلان بررسی‌شده", formatDiagnosticTimestamp(diag.lastNotificationMillis))
                DiagnosticRow("آخرین منبع", diag.lastSource)
                DiagnosticRow("نتیجه پارسر", diag.lastParserStatus)
                if (diag.lastParserReason.isNotBlank()) {
                    DiagnosticRow("توضیح پارسر", diag.lastParserReason)
                }
                if (diag.lastError.isNotBlank()) {
                    DiagnosticRow("آخرین خطا", diag.lastError, valueColor = colors.error)
                }
            }
        }

        // 5. Number & clipboard format
        item {
            SettingsCard(title = "قالب اعداد و کلیپ‌بورد") {
                SwitchRow(
                    title = "حفظ ارقام فارسی/عربی اصلی",
                    subtitle = "در حالت پیش‌فرض (خاموش) ارقام به انگلیسی تبدیل می‌شوند.",
                    checked = settings.keepOriginalDigits,
                    onCheckedChange = onKeepOriginalDigitsChanged
                )

                Text(
                    text = "تاخیر پاک‌سازی خودکار کلیپ‌بورد",
                    style = MaterialTheme.typography.titleSmall,
                    color = colors.textPrimary
                )
                SegmentedPillTabs(
                    items = listOf(
                        SegmentedTabItem(30, "۳۰ ثانیه"),
                        SegmentedTabItem(60, "۶۰ ثانیه"),
                        SegmentedTabItem(0, "هرگز")
                    ),
                    selected = settings.autoClearSeconds,
                    onSelect = onAutoClearSecondsChanged
                )
                Text(
                    text = "توجه فنی اندروید ۱۰+: به دلیل محدودیت سیستم‌عامل، خواندن کلیپ‌بورد در پس‌زمینه ممکن نیست؛ بنابراین پاک‌سازی زمان‌بندی‌شده بدون بررسی محتوای فعلی انجام می‌شود.",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary
                )

                HorizontalDivider(color = colors.border)

                SwitchRow(
                    title = "نمایش Toast هنگام کپی",
                    subtitle = "در صورت خاموش بودن، تنها پیام Snackbar داخلی نمایش داده می‌شود.",
                    checked = settings.showToastOnCopy,
                    onCheckedChange = onShowToastChanged
                )
            }
        }

        // 6. Notifications & history
        item {
            SettingsCard(title = "اعلان‌ها و تاریخچه") {
                SwitchRow(
                    title = "اعلان بی‌صدا",
                    subtitle = "در حالت خاموش، اعلان به‌صورت هشدار بالای صفحه (heads-up) نمایش داده می‌شود.",
                    checked = settings.silentNotification,
                    onCheckedChange = onSilentNotificationChanged
                )
                SwitchRow(
                    title = "نمایش و ذخیره تاریخچه",
                    subtitle = "نگهداری حداکثر ۲۰ کد اخیر به‌صورت محلی در Room.",
                    checked = settings.historyEnabled,
                    onCheckedChange = onHistoryEnabledChanged
                )
            }
        }

        // 7. Ignore lists
        item {
            val fieldColors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colors.surfaceInner,
                unfocusedContainerColor = colors.surfaceInner,
                focusedBorderColor = colors.accentBright,
                unfocusedBorderColor = colors.border,
                focusedTextColor = colors.textPrimary,
                unfocusedTextColor = colors.textPrimary
            )

            SettingsCard(title = "لیست نادیده‌گرفتن (فیلتر اختصاصی)") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = senderInput,
                        onValueChange = { senderInput = it },
                        label = { Text("فرستنده یا پیشوند") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = fieldColors
                    )
                    IconButton(onClick = {
                        if (senderInput.isNotBlank()) {
                            onAddIgnoredSender(senderInput)
                            senderInput = ""
                        }
                    }) {
                        Icon(Icons.Rounded.Add, contentDescription = "افزودن فرستنده", tint = colors.accentBright)
                    }
                }
                if (settings.ignoredSenders.isNotEmpty()) {
                    RemovableChipRow(settings.ignoredSenders, onRemoveIgnoredSender)
                }

                HorizontalDivider(color = colors.border)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = keywordInput,
                        onValueChange = { keywordInput = it },
                        label = { Text("کلمه مسدودشده") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = fieldColors
                    )
                    IconButton(onClick = {
                        if (keywordInput.isNotBlank()) {
                            onAddIgnoredKeyword(keywordInput)
                            keywordInput = ""
                        }
                    }) {
                        Icon(Icons.Rounded.Add, contentDescription = "افزودن کلمه", tint = colors.accentBright)
                    }
                }
                if (settings.ignoredKeywords.isNotEmpty()) {
                    RemovableChipRow(settings.ignoredKeywords, onRemoveIgnoredKeyword)
                }
            }
        }

        // 8. Security & 100% offline card
        item {
            SettingsCard(title = "امنیت و حریم خصوصی ۱۰۰٪ آفلاین") {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Security,
                        contentDescription = null,
                        tint = colors.success,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "برنامه «کپی کد» فاقد مجوز INTERNET در AndroidManifest.xml است. تمامی پردازش‌های متن، تنظیمات و تاریخچه کدها فقط روی حافظه محلی دستگاه شما انجام و ذخیره می‌شوند و هیچ داده‌ای به بیرون ارسال نمی‌گردد.",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.textSecondary
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    val colors = CopyCodeTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colors.card)
            .border(1.dp, colors.border, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = colors.textPrimary
        )
        content()
    }
}

@Composable
private fun PermissionRow(
    label: String,
    granted: Boolean,
    activeText: String = "فعال",
    inactiveText: String = "غیرفعال"
) {
    val colors = CopyCodeTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textPrimary,
            modifier = Modifier.weight(1f)
        )
        StatusChip(
            label = if (granted) activeText else inactiveText,
            dotColor = if (granted) colors.success else colors.error
        )
    }
}

@Composable
private fun SwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val colors = CopyCodeTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 10.dp)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge, color = colors.textPrimary)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = colors.accent
            )
        )
    }
}

@Composable
private fun GuideStep(number: String, text: String) {
    val colors = CopyCodeTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "$number.",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            color = colors.warning
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = colors.textPrimary
        )
    }
}

@Composable
private fun DiagnosticRow(
    label: String,
    value: String,
    valueColor: Color = CopyCodeTheme.colors.textPrimary
) {
    val colors = CopyCodeTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = colors.textSecondary)
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            color = valueColor
        )
    }
}

@Composable
private fun RemovableChipRow(items: Set<String>, onRemove: (String) -> Unit) {
    val colors = CopyCodeTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items.forEach { item ->
            InputChip(
                selected = false,
                onClick = { onRemove(item) },
                label = { Text(item) },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "حذف",
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = InputChipDefaults.inputChipColors(
                    containerColor = colors.tabSurface,
                    labelColor = colors.textPrimary,
                    trailingIconColor = colors.textSecondary
                )
            )
        }
    }
}
