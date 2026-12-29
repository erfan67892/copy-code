package com.copycode.otp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.copycode.otp.ui.theme.CopyCodeTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LtrOtpText(
    code: String,
    fontSize: TextUnit,
    color: Color,
    modifier: Modifier = Modifier,
    letterSpacing: TextUnit = 2.sp,
    fontWeight: FontWeight = FontWeight.Bold
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Text(
            text = code,
            modifier = modifier,
            style = TextStyle(
                fontFamily = MaterialTheme.typography.headlineMedium.fontFamily,
                fontSize = fontSize,
                fontWeight = fontWeight,
                letterSpacing = letterSpacing,
                color = color,
                fontFeatureSettings = "tnum"
            ),
            maxLines = 1
        )
    }
}

@Composable
fun StatusChip(
    label: String,
    dotColor: Color,
    modifier: Modifier = Modifier
) {
    val colors = CopyCodeTheme.colors
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(colors.tabSurface)
            .border(1.dp, colors.border, RoundedCornerShape(999.dp))
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(dotColor)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = colors.textPrimary,
            maxLines = 1
        )
    }
}

fun formatPersianRelativeTime(timestampMillis: Long, nowMillis: Long = System.currentTimeMillis()): String {
    if (timestampMillis <= 0L) return "—"
    val diffSec = ((nowMillis - timestampMillis) / 1000L).coerceAtLeast(0L)
    return when {
        diffSec < 60L -> "هم‌اکنون"
        diffSec < 3600L -> "${diffSec / 60L} دقیقه پیش"
        else -> {
            val fmt = SimpleDateFormat("HH:mm", Locale.US)
            fmt.format(Date(timestampMillis))
        }
    }
}

fun formatDiagnosticTimestamp(timestampMillis: Long): String {
    if (timestampMillis <= 0L) return "ثبت نشده"
    val fmt = SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.US)
    return fmt.format(Date(timestampMillis))
}
