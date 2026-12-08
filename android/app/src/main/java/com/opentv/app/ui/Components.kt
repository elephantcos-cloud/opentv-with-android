package com.opentv.app.ui

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.opentv.app.data.ChannelRef
import com.opentv.app.ui.theme.Accent
import com.opentv.app.ui.theme.Surface1
import com.opentv.app.ui.theme.Surface2

fun Context.findActivity(): Activity? {
    var c = this
    while (c is ContextWrapper) {
        if (c is Activity) return c
        c = c.baseContext
    }
    return null
}

/** 🇧🇩-style flag from a country code (iptv-org uses "UK" for the United Kingdom). */
fun flagEmoji(code: String): String {
    val c = if (code.equals("UK", ignoreCase = true)) "GB" else code.uppercase()
    if (c.length != 2 || !c.all { it in 'A'..'Z' }) return "🌐"
    fun cp(ch: Char) = String(Character.toChars(0x1F1E6 + (ch - 'A')))
    return cp(c[0]) + cp(c[1])
}

@Composable
fun ChannelLogo(ref: ChannelRef, showLogo: Boolean, modifier: Modifier = Modifier.size(44.dp)) {
    val initial: @Composable () -> Unit = {
        Box(Modifier.background(Surface2), contentAlignment = Alignment.Center) {
            Text(
                ref.name.take(1).uppercase(),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
            )
        }
    }
    Box(modifier.clip(RoundedCornerShape(10.dp)).background(Surface2), contentAlignment = Alignment.Center) {
        if (showLogo && ref.logo.isNotBlank()) {
            SubcomposeAsyncImage(
                model = ref.logo,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(44.dp).padding(4.dp),
                loading = { initial() },
                error = { initial() },
            )
        } else initial()
    }
}

@Composable
fun ChannelRow(
    ref: ChannelRef,
    isPlaying: Boolean,
    isFavorite: Boolean,
    showLogo: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (isPlaying) Accent.copy(alpha = 0.16f) else Surface1)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ChannelLogo(ref, showLogo)
        Text(
            ref.name,
            Modifier.weight(1f).padding(horizontal = 14.dp),
            color = if (isPlaying) Accent else MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        IconButton(onClick = onToggleFavorite) {
            Icon(
                if (isFavorite) Icons.Filled.Star else Icons.Filled.StarBorder,
                contentDescription = if (isFavorite) "Remove favorite" else "Add favorite",
                tint = if (isFavorite) Accent else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/** Compact "now playing" bar shown on browse screens while a channel is tuned. */
@Composable
fun NowPlayingBar(title: String, onOpen: () -> Unit, onClose: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier
            .fillMaxWidth()
            .background(Surface2)
            .clickable(onClick = onOpen)
            .padding(start = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("● LIVE", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Text(
            title,
            Modifier.weight(1f).padding(horizontal = 12.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = MaterialTheme.colorScheme.onSurface,
        )
        IconButton(onClick = onClose) { Icon(Icons.Filled.Close, contentDescription = "Stop") }
    }
}
