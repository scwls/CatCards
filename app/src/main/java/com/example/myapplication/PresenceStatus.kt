package com.example.myapplication

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import java.text.DateFormat
import java.util.Date

internal data class PresenceInfo(val isOnline: Boolean, val lastSeen: Long?)

@Composable
internal fun PresenceText(info: PresenceInfo, modifier: Modifier = Modifier) {
    val label = when {
        info.isOnline -> stringResource(R.string.status_online)
        info.lastSeen != null -> stringResource(
            R.string.status_last_seen_at,
            DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT)
                .format(Date(info.lastSeen))
        )
        else -> stringResource(R.string.status_was_online)
    }
    Text(label, modifier, style = MaterialTheme.typography.bodySmall,
        color = if (info.isOnline) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1, overflow = TextOverflow.Ellipsis)
}
