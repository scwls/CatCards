package com.example.myapplication

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.google.firebase.database.*
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
internal fun StreakRestoreButton(onBusyChanged: (Boolean) -> Unit = {}, onRestored: () -> Unit) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("xp_prefs", Context.MODE_PRIVATE)
    val nickname = context.getSharedPreferences("user_preferences", Context.MODE_PRIVATE)
        .getString("nickname", null) ?: return
    var lost by remember { mutableIntStateOf(prefs.getInt("lost_streak", 0)) }
    var busy by remember { mutableStateOf(false) }
    var failed by remember { mutableStateOf(false) }
    val balance = rememberCurrencyBalance(nickname)
    if (lost <= 0 || !StreakRecovery.available(prefs.getString("lost_streak_date", null))) return
    Text(stringResource(R.string.streak_restore_hint, lost),
        style = MaterialTheme.typography.bodySmall)
    GlassButton(onClick = {
        if (StreakRecovery.restoring) return@GlassButton
        StreakRecovery.restoring = true
        busy = true
        onBusyChanged(true)
        failed = false
        val format = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val calendar = Calendar.getInstance()
        val today = format.format(calendar.time)
        calendar.add(Calendar.DAY_OF_YEAR, -1)
        val yesterday = format.format(calendar.time)
        val userRef = FirebaseDatabase.getInstance().getReference("users/$nickname")
        userRef.get().addOnSuccessListener {
            userRef.runTransaction(object : Transaction.Handler {
                override fun doTransaction(user: MutableData): Transaction.Result {
                    // Firebase can initially invoke this handler with an empty local cache.
                    // Submit it unchanged so the server can supply data and retry.
                    if (user.value == null) return Transaction.success(user)
                    val previous = (user.child("lost_streak").value as? Number)?.toInt() ?: 0
                    val paws = (user.child("currency_balance").value as? Number)?.toLong() ?: 0L
                    if (previous <= 0 || paws < 20 ||
                        !StreakRecovery.available(user.child("lost_streak_date").getValue(String::class.java)))
                        return Transaction.abort()
                    val completedToday = user.child("streak_date").value == today
                    val current = (user.child("streak").value as? Number)?.toInt() ?: 0
                    val active = completedToday || user.child("streak_date").value == yesterday
                    user.child("streak").value = previous + if (active) current else 0
                    user.child("streak_date").value = if (completedToday) today else yesterday
                    user.child("lost_streak").value = 0
                    user.child("lost_streak_date").value = ""
                    user.child("currency_balance").value = paws - 20
                    return Transaction.success(user)
                }
                override fun onComplete(error: DatabaseError?, committed: Boolean, snapshot: DataSnapshot?) {
                    StreakRecovery.restoring = false
                    busy = false
                    onBusyChanged(false)
                    if (error == null && committed && snapshot?.exists() == true &&
                        (snapshot.child("streak").value as? Number)?.toInt()?.let { it > 0 } == true &&
                        (snapshot.child("lost_streak").value as? Number)?.toInt() == 0) {
                        prefs.edit()
                            .putInt("current_streak", (snapshot.child("streak").value as? Number)?.toInt() ?: 0)
                            .putString("last_streak_date", snapshot.child("streak_date").getValue(String::class.java))
                            .putInt("lost_streak", 0).remove("lost_streak_date").apply()
                        lost = 0
                        onRestored()
                    } else failed = true
                }
            }, false)
        }.addOnFailureListener {
            StreakRecovery.restoring = false
            busy = false
            onBusyChanged(false)
            failed = true
        }
    }, enabled = !busy && balance >= 20, modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (busy) {
                CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                Spacer(Modifier.width(8.dp))
            }
            Text(stringResource(R.string.streak_restore_buy))
            Spacer(Modifier.width(6.dp))
            CurrencyIcon(Modifier.size(22.dp))
        }
    }
    if (balance < 20) Text(stringResource(R.string.avatar_not_enough_paws),
        style = MaterialTheme.typography.bodySmall)
    if (failed) Text(stringResource(R.string.streak_restore_error),
        color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
}

@Composable
internal fun StreakRestoreDialog(onDismiss: () -> Unit) {
    var busy by remember { mutableStateOf(false) }
    Dialog(onDismissRequest = { if (!busy) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth(), solid = true) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        DeckHeading(stringResource(R.string.streak_restore_title), Modifier.weight(1f))
                        GlassIconButton(onClick = { if (!busy) onDismiss() },
                            shape = RoundedCornerShape(17.dp)) {
                            Icon(Icons.Default.Close, stringResource(R.string.label_close),
                                tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                    Icon(Icons.Default.LocalFireDepartment, null,
                        Modifier.size(56.dp).align(Alignment.CenterHorizontally),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    StreakRestoreButton(onBusyChanged = { busy = it }, onRestored = onDismiss)
                }
            }
        }
    }
}
