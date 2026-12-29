package com.copycode.otp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.FilterAltOff
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.copycode.otp.data.local.OtpHistoryEntity
import com.copycode.otp.domain.otp.OtpMatch
import com.copycode.otp.system.PermissionStatus
import com.copycode.otp.ui.HeroState
import com.copycode.otp.ui.components.LtrOtpText
import com.copycode.otp.ui.components.ServiceBadge
import com.copycode.otp.ui.components.formatPersianRelativeTime
import com.copycode.otp.ui.theme.CopyCodeTheme

private data class SamplePreset(
    val label: String,
    val sender: String,
    val body: String
)

private val samplePresets = listOf(
    SamplePreset(
        label = "بلوبانک",
        sender = "BluBank",
        body = "بلوبانک\nبفرمایید رمز پویا برای خرید از دیجی‌پی\nمبلغ: 4,381,668 ریال\nرمز: 352622\nساعت: 02:40"
    ),
    SamplePreset(
        label = "بانک ملت",
        sender = "BankMellat",
        body = "بانک ملت\nرمز دوم پویا: 618204\nمبلغ: 1,250,000 ریال"
    ),
    SamplePreset(
        label = "دیجی‌کالا",
        sender = "Digikala",
        body = "کد تایید ورود به حساب کاربری دیجی‌کالا: ۱۲۳۴۵۶"
    ),
    SamplePreset(
        label = "گوگل 2FA",
        sender = "Google",
        body = "G-648291 is your Google verification code."
    ),
    SamplePreset(
        label = "برداشت بدون کد",
        sender = "BankSaman",
        body = "بانک سامان\nبرداشت از حساب: ۲,۴۰۰,۰۰۰ ریال\nمانده: ۱۸,۵۰۰,۰۰۰ ریال\nکد پیگیری: ۷۴۱۲۰۹"
    )
)

@Composable
fun HomeScreen(
    heroState: HeroState,
    latestHistory: OtpHistoryEntity?,
    scanResults: List<OtpMatch>,
    permissionStatus: PermissionStatus,
    keepOriginalDigits: Boolean,
    onReadClipboard: () -> Unit,
    onScanSms: () -> Unit,
    onCopyCode: (String, String) -> Unit,
    onSendNotification: () -> Unit,
    onClearClipboardNow: () -> Unit,
    onExtractManual: (String, String) -> Unit,
    onOpenHistory: () -> Unit
) {
    val colors = CopyCodeTheme.colors
    var manualSender by remember { mutableStateOf("") }
    var manualText by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Side-by-side quick actions
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onReadClipboard,
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.accent,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ContentPaste,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("از کلیپ‌بورد", maxLines = 1)
                }

                OutlinedButton(
                    onClick = onScanSms,
                    modifier = Modifier.weight(1f).height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, colors.borderStrong),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = colors.card,
                        contentColor = colors.textPrimary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Sms,
                        contentDescription = null,
                        tint = if (permissionStatus.allSmsAndNotifGranted) colors.success else colors.warning,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (permissionStatus.allSmsAndNotifGranted) "اسکن پیامک‌ها" else "مجوز و اسکن SMS",
                        maxLines = 1,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }

        // Hero Card (4 states)
        item {
            HeroCard(
                heroState = heroState,
                latestHistory = latestHistory,
                keepOriginalDigits = keepOriginalDigits,
                onCopyCode = onCopyCode,
                onSendNotification = onSendNotification,
                onClearClipboardNow = onClearClipboardNow,
                onOpenHistory = onOpenHistory
            )
        }

        // Inbox scan results card
        if (scanResults.isNotEmpty()) {
            item {
                ScanResultsCard(
                    results = scanResults,
                    keepOriginalDigits = keepOriginalDigits,
                    onCopyCode = onCopyCode
                )
            }
        }

        // Manual extraction card
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(colors.card)
                    .border(1.dp, colors.border, RoundedCornerShape(20.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = colors.accentBright,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "استخراج دستی پیامک",
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.textPrimary
                    )
                }

                // Sample preset chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    samplePresets.forEach { preset ->
                        FilterChip(
                            selected = false,
                            onClick = {
                                manualSender = preset.sender
                                manualText = preset.body
                            },
                            label = {
                                Text(preset.label, style = MaterialTheme.typography.labelMedium)
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = colors.tabSurface,
                                labelColor = colors.textPrimary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = false,
                                borderColor = colors.border
                            )
                        )
                    }
                }

                val textFieldColors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = colors.surfaceInner,
                    unfocusedContainerColor = colors.surfaceInner,
                    focusedBorderColor = colors.accentBright,
                    unfocusedBorderColor = colors.border,
                    focusedTextColor = colors.textPrimary,
                    unfocusedTextColor = colors.textPrimary,
                    focusedLabelColor = colors.accentBright,
                    unfocusedLabelColor = colors.textSecondary
                )

                OutlinedTextField(
                    value = manualSender,
                    onValueChange = { manualSender = it },
                    label = { Text("فرستنده (اختیاری)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = textFieldColors
                )

                OutlinedTextField(
                    value = manualText,
                    onValueChange = { manualText = it },
                    label = { Text("متن پیامک یا اعلان") },
                    minLines = 3,
                    maxLines = 6,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = textFieldColors,
                    trailingIcon = {
                        if (manualText.isNotEmpty()) {
                            IconButton(onClick = {
                                manualText = ""
                                manualSender = ""
                            }) {
                                Icon(
                                    imageVector = Icons.Rounded.Clear,
                                    contentDescription = "پاک کردن متن",
                                    tint = colors.textSecondary
                                )
                            }
                        }
                    }
                )

                Button(
                    onClick = { onExtractManual(manualSender, manualText) },
                    enabled = manualText.isNotBlank(),
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.accent,
                        contentColor = Color.White,
                        disabledContainerColor = colors.tabSurface,
                        disabledContentColor = colors.textSecondary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("استخراج و کپی کد")
                }
            }
        }
    }
}

@Composable
private fun HeroCard(
    heroState: HeroState,
    latestHistory: OtpHistoryEntity?,
    keepOriginalDigits: Boolean,
    onCopyCode: (String, String) -> Unit,
    onSendNotification: () -> Unit,
    onClearClipboardNow: () -> Unit,
    onOpenHistory: () -> Unit
) {
    val colors = CopyCodeTheme.colors
    val cardShape = RoundedCornerShape(22.dp)

    when (heroState) {
        is HeroState.Success -> {
            val isCountdownActive = heroState.autoClearTotalSeconds > 0 && heroState.autoClearRemainingSeconds > 0
            val borderColor = if (isCountdownActive) colors.success.copy(alpha = 0.65f) else colors.borderStrong
            val bgBrush = if (isCountdownActive) {
                Brush.verticalGradient(
                    listOf(
                        colors.success.copy(alpha = if (colors.isDark) 0.14f else 0.08f),
                        colors.cardElevated
                    )
                )
            } else {
                Brush.verticalGradient(listOf(colors.cardElevated, colors.card))
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(cardShape)
                    .background(bgBrush)
                    .border(1.2.dp, borderColor, cardShape)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ServiceBadge(
                            iconKey = heroState.match.iconKey,
                            accentHex = heroState.match.accentHex,
                            size = 46.dp
                        )
                        Column {
                            Text(
                                text = heroState.match.serviceName,
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.textPrimary
                            )
                            Text(
                                text = "${heroState.match.category.labelFa} • اطمینان ${heroState.match.confidence}%",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textSecondary
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = colors.success,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (isCountdownActive) "کپی شده" else "استخراج‌شده",
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.success
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(colors.surfaceInner)
                        .border(1.dp, colors.border, RoundedCornerShape(16.dp))
                        .padding(vertical = 18.dp),
                    contentAlignment = Alignment.Center
                ) {
                    LtrOtpText(
                        code = heroState.displayCode,
                        fontSize = 36.sp,
                        letterSpacing = 4.sp,
                        color = colors.textPrimary
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onCopyCode(heroState.displayCode, heroState.match.serviceName) },
                        modifier = Modifier.weight(1f).height(46.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.success,
                            contentColor = Color.White
                        )
                    ) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("کپی کد")
                    }

                    if (heroState.isFreshResult) {
                        OutlinedButton(
                            onClick = onSendNotification,
                            modifier = Modifier.height(46.dp),
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, colors.borderStrong)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.NotificationsActive,
                                contentDescription = "ارسال اعلان",
                                tint = colors.accentBright,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("ارسال اعلان", color = colors.textPrimary)
                        }
                    }
                }

                if (isCountdownActive) {
                    val progress = (heroState.autoClearRemainingSeconds.toFloat() /
                        heroState.autoClearTotalSeconds.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(999.dp)),
                            color = colors.success,
                            trackColor = colors.tabSurface
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "پاک‌سازی خودکار کلیپ‌بورد تا ${heroState.autoClearRemainingSeconds} ثانیه دیگر",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textSecondary
                            )
                            TextButton(
                                onClick = onClearClipboardNow,
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.DeleteSweep,
                                    contentDescription = null,
                                    tint = colors.error,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("پاک‌سازی فوری", color = colors.error, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }
        }

        is HeroState.Ignored -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(cardShape)
                    .background(colors.card)
                    .border(1.dp, colors.warning.copy(alpha = 0.55f), cardShape)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(colors.warning.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Shield, contentDescription = null, tint = colors.warning)
                    }
                    Text(
                        text = "پیام توسط فیلتر نادیده گرفته شد",
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.warning
                    )
                }
                Text(
                    text = heroState.reason,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textSecondary
                )
            }
        }

        is HeroState.NotFound -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(cardShape)
                    .background(colors.card)
                    .border(1.dp, colors.borderStrong, cardShape)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(colors.error.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.FilterAltOff, contentDescription = null, tint = colors.error)
                    }
                    Text(
                        text = "کد تاییدی پیدا نشد",
                        style = MaterialTheme.typography.titleMedium,
                        color = colors.textPrimary
                    )
                }
                Text(
                    text = heroState.reason,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textSecondary
                )
                Text(
                    text = "مبالغ مالی، شماره کارت‌ها، تاریخ، ساعت و کدهای پیگیری به‌صورت خودکار نادیده گرفته می‌شوند.",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.textSecondary
                )
            }
        }

        HeroState.Standby -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(cardShape)
                    .background(colors.cardElevated)
                    .border(1.dp, colors.border, cardShape)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (latestHistory != null) {
                    val code = if (keepOriginalDigits) latestHistory.originalCode else latestHistory.code
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ServiceBadge(
                                iconKey = latestHistory.iconKey,
                                accentHex = latestHistory.accentHex,
                                size = 42.dp
                            )
                            Column {
                                Text(
                                    text = "آخرین کد ثبت‌شده • ${latestHistory.serviceName}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = colors.textPrimary
                                )
                                Text(
                                    text = formatPersianRelativeTime(latestHistory.timestampMillis),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = colors.textSecondary
                                )
                            }
                        }
                        TextButton(onClick = onOpenHistory) {
                            Text("تاریخچه", color = colors.accentBright)
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(colors.surfaceInner)
                            .border(1.dp, colors.border, RoundedCornerShape(14.dp))
                            .clickable { onCopyCode(code, latestHistory.serviceName) }
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LtrOtpText(
                            code = code,
                            fontSize = 28.sp,
                            letterSpacing = 3.sp,
                            color = colors.textPrimary
                        )
                        Icon(
                            imageVector = Icons.Rounded.ContentCopy,
                            contentDescription = "کپی",
                            tint = colors.accentBright
                        )
                    }
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(colors.accent.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Shield,
                                contentDescription = null,
                                tint = colors.accentBright
                            )
                        }
                        Column {
                            Text(
                                text = "آماده دریافت کد تایید",
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.textPrimary
                            )
                            Text(
                                text = "پردازش ۱۰۰٪ آفلاین روی گوشی بدون دسترسی اینترنت. پیامک جدید را منتظر بمانید یا از کلیپ‌بورد استخراج کنید.",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.textSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScanResultsCard(
    results: List<OtpMatch>,
    keepOriginalDigits: Boolean,
    onCopyCode: (String, String) -> Unit
) {
    val colors = CopyCodeTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colors.card)
            .border(1.dp, colors.border, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "کدهای اخیر یافت‌شده در صندوق پیامک (${results.size})",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary
        )

        results.forEachIndexed { index, match ->
            val code = if (keepOriginalDigits) match.originalCode else match.code
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onCopyCode(code, match.serviceName) }
                    .padding(vertical = 6.dp, horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    ServiceBadge(iconKey = match.iconKey, accentHex = match.accentHex, size = 38.dp)
                    Column {
                        Text(
                            text = match.serviceName,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = colors.textPrimary
                        )
                        Text(
                            text = formatPersianRelativeTime(match.timestampMillis),
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.textSecondary
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LtrOtpText(
                        code = code,
                        fontSize = 19.sp,
                        letterSpacing = 1.5.sp,
                        color = colors.accentBright
                    )
                    Icon(
                        imageVector = Icons.Rounded.ContentCopy,
                        contentDescription = "کپی",
                        tint = colors.textSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            if (index < results.lastIndex) {
                HorizontalDivider(color = colors.border)
            }
        }
    }
}
