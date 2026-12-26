package com.example.myapplication

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.MutableData
import com.google.firebase.database.Transaction
import com.google.firebase.database.ValueEventListener
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

private data class RewardDay(val date: String, val weekStart: String, val index: Int)
internal data class DailyReward(val xp: Int = 0, val paws: Int = 0)

private val weeklyRewardScenarios = listOf(
    listOf(
        DailyReward(xp = 20), DailyReward(paws = 3), DailyReward(xp = 30),
        DailyReward(paws = 5), DailyReward(xp = 40), DailyReward(paws = 7),
        DailyReward(xp = 60, paws = 10)
    ),
    listOf(
        DailyReward(xp = 25), DailyReward(paws = 4), DailyReward(xp = 35),
        DailyReward(paws = 6), DailyReward(xp = 40), DailyReward(paws = 7),
        DailyReward(xp = 50, paws = 8)
    ),
    listOf(
        DailyReward(xp = 30), DailyReward(paws = 5), DailyReward(xp = 30),
        DailyReward(paws = 5), DailyReward(xp = 45), DailyReward(paws = 6),
        DailyReward(xp = 45, paws = 9)
    ),
    listOf(
        DailyReward(xp = 20), DailyReward(paws = 4), DailyReward(xp = 40),
        DailyReward(paws = 5), DailyReward(xp = 40), DailyReward(paws = 5),
        DailyReward(xp = 50, paws = 11)
    )
)

internal fun weeklyRewardsFor(weekStart: String): List<DailyReward> {
    // Use UTC for date arithmetic so daylight-saving changes cannot shift the cycle.
    val format = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
        isLenient = false
    }
    val anchor = format.parse("2026-12-21")!!.time
    val week = (format.parse(weekStart)!!.time - anchor) / (7L * 24 * 60 * 60 * 1000)
    val index = ((week % 4 + 4) % 4).toInt()
    return weeklyRewardScenarios[index]
}

private fun rewardDayNow(): RewardDay {
    val calendar = Calendar.getInstance()
    val index = (calendar.get(Calendar.DAY_OF_WEEK) + 5) % 7
    val format = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    val date = format.format(calendar.time)
    calendar.add(Calendar.DAY_OF_YEAR, -index)
    return RewardDay(date, format.format(calendar.time), index)
}

private fun claimMask(snapshot: DataSnapshot, weekStart: String): Int {
    if (snapshot.child("week_start").getValue(String::class.java) != weekStart) return 0
    return (0..6).fold(0) { mask, index ->
        if (snapshot.child("claimed/$index").getValue(Boolean::class.java) == true)
            mask or (1 shl index) else mask
    }
}

private fun cachedMask(prefs: SharedPreferences, nickname: String, weekStart: String): Int =
    if (prefs.getString("${nickname}_week", null) == weekStart)
        prefs.getInt("${nickname}_mask", 0) else 0

private fun saveMask(prefs: SharedPreferences, nickname: String, weekStart: String, mask: Int) {
    prefs.edit().putString("${nickname}_week", weekStart).putInt("${nickname}_mask", mask).apply()
}

private fun claimReward(
    context: Context, nickname: String, day: RewardDay,
    onComplete: (claimed: Boolean, xp: Int?) -> Unit
) {
    val reward = weeklyRewardsFor(day.weekStart)[day.index]
    val ref = FirebaseDatabase.getInstance().getReference("users/$nickname")
    val localXp = context.getSharedPreferences("xp_prefs", Context.MODE_PRIVATE)
        .getInt("total_xp", 0).toLong()
    ref.runTransaction(object : Transaction.Handler {
        override fun doTransaction(user: MutableData): Transaction.Result {
            val state = user.child("daily_rewards")
            if (state.child("week_start").value != day.weekStart) {
                state.value = mapOf("week_start" to day.weekStart)
            }
            val claim = state.child("claimed").child(day.index.toString())
            if (claim.value == true) return Transaction.abort()
            claim.value = true
            val xp = (user.child("xp").value as? Number)?.toLong() ?: 0L
            val paws = (user.child("currency_balance").value as? Number)?.toLong() ?: 0L
            user.child("xp").value = maxOf(xp, localXp) + reward.xp
            user.child("currency_balance").value = paws + reward.paws
            return Transaction.success(user)
        }

        override fun onComplete(error: DatabaseError?, committed: Boolean, snapshot: DataSnapshot?) {
            val claimed = error == null && snapshot?.child("daily_rewards/claimed/${day.index}")
                ?.getValue(Boolean::class.java) == true &&
                snapshot.child("daily_rewards/week_start").getValue(String::class.java) == day.weekStart
            if (claimed) {
                val xpPrefs = context.getSharedPreferences("xp_prefs", Context.MODE_PRIVATE)
                val xp = maxOf(
                    ((snapshot?.child("xp")?.value as? Number)?.toLong() ?: 0L)
                        .coerceIn(0L, Int.MAX_VALUE.toLong()).toInt(),
                    xpPrefs.getInt("total_xp", 0)
                )
                xpPrefs.edit().putInt("total_xp", xp).apply()
                val paws = ((snapshot?.child("currency_balance")?.value as? Number)?.toLong() ?: 0L)
                    .coerceIn(0L, Int.MAX_VALUE.toLong()).toInt()
                context.getSharedPreferences("currency_balances", Context.MODE_PRIVATE)
                    .edit().putInt(nickname, paws).apply()
                onComplete(true, xp)
            } else {
                onComplete(false, null)
            }
        }
    }, false)
}

@Composable
private fun RewardCell(reward: DailyReward, width: androidx.compose.ui.unit.Dp,
                       selected: Boolean, claimed: Boolean, label: String) {
    val c = MaterialTheme.colorScheme
    val accent = if (selected) c.primary else c.onSurfaceVariant
    Column(Modifier.width(width).height(92.dp)
        .deckPanel(shape = RoundedCornerShape(13.dp), tint = accent.copy(alpha = if (selected) .11f else .02f))
        .padding(horizontal = 2.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = accent, fontSize = 10.sp, fontWeight = FontWeight.Bold,
            maxLines = 1, textAlign = TextAlign.Center)
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(1.dp)) {
            if (reward.xp > 0) {
                Icon(Icons.Default.Star, null, Modifier.size(15.dp), tint = c.primary)
                Text("${reward.xp} XP", fontSize = 9.sp, lineHeight = 11.sp,
                    maxLines = 1, textAlign = TextAlign.Center)
            }
            if (reward.paws > 0) {
                CurrencyIcon(Modifier.size(16.dp))
                Text("×${reward.paws}", fontSize = 10.sp, lineHeight = 11.sp,
                    maxLines = 1, textAlign = TextAlign.Center)
            }
        }
        if (claimed) Icon(Icons.Default.Check, stringResource(R.string.daily_reward_claimed),
            Modifier.size(12.dp), tint = c.primary)
        else Spacer(Modifier.height(12.dp))
    }
}

@Composable
internal fun DailyRewardsHost(onXpChanged: (Int) -> Unit) {
    val context = LocalContext.current
    val nickname = context.getSharedPreferences("user_preferences", Context.MODE_PRIVATE)
        .getString("nickname", null)
    if (nickname.isNullOrBlank()) return

    val prefs = remember(context) { context.getSharedPreferences("daily_reward_prefs", Context.MODE_PRIVATE) }
    val lifecycleOwner = LocalLifecycleOwner.current
    var day by remember(nickname) { mutableStateOf(rewardDayNow()) }
    var claimedDays by remember(nickname) { mutableIntStateOf(cachedMask(prefs, nickname, day.weekStart)) }
    var show by remember(nickname) { mutableStateOf(false) }
    var claiming by remember { mutableStateOf(false) }
    var connected by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf(false) }
    var showRestore by remember(nickname) { mutableStateOf(false) }

    fun finishDailyRewards() {
        show = false
        XpSystem.syncStreak(context)
        val date = rewardDayNow().date
        val shownKey = "${nickname}_streak_restore_shown"
        if (XpSystem.brokenStreak(context) && prefs.getString(shownKey, null) != date) {
            prefs.edit().putString(shownKey, date).apply()
            showRestore = true
        }
    }

    DisposableEffect(nickname, lifecycleOwner) {
        val db = FirebaseDatabase.getInstance()
        val rewardsRef = db.getReference("users/$nickname/daily_rewards")
        val connectionRef = db.getReference(".info/connected")
        val rewardsListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val mask = claimMask(snapshot, day.weekStart)
                claimedDays = mask
                saveMask(prefs, nickname, day.weekStart, mask)
            }
            override fun onCancelled(error: DatabaseError) = Unit
        }
        val connectionListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                connected = snapshot.getValue(Boolean::class.java) == true
            }
            override fun onCancelled(error: DatabaseError) { connected = false }
        }
        rewardsRef.addValueEventListener(rewardsListener)
        connectionRef.addValueEventListener(connectionListener)
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                if (showRestore) return@LifecycleEventObserver
                val current = rewardDayNow()
                if (current.weekStart != day.weekStart) {
                    claimedDays = cachedMask(prefs, nickname, current.weekStart)
                }
                day = current
                if (claimedDays and (1 shl current.index) != 0) return@LifecycleEventObserver
                error = false
                show = true
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            rewardsRef.removeEventListener(rewardsListener)
            connectionRef.removeEventListener(connectionListener)
        }
    }
    if (showRestore && !show) {
        StreakRestoreDialog(onDismiss = { showRestore = false })
    }
    if (!show) return
    val claimedToday = claimedDays and (1 shl day.index) != 0

    val labels = listOf(
        stringResource(R.string.daily_reward_mon), stringResource(R.string.daily_reward_tue),
        stringResource(R.string.daily_reward_wed), stringResource(R.string.daily_reward_thu),
        stringResource(R.string.daily_reward_fri), stringResource(R.string.daily_reward_sat),
        stringResource(R.string.daily_reward_sun)
    )
    Dialog(onDismissRequest = { if (!claiming) finishDailyRewards() },
        properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
            GlassCard(modifier = Modifier.widthIn(max = 480.dp).fillMaxWidth(), solid = true) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        DeckHeading(stringResource(R.string.daily_rewards_title), Modifier.weight(1f))
                        GlassIconButton(onClick = { if (!claiming) finishDailyRewards() },
                            shape = RoundedCornerShape(17.dp)) {
                            Icon(Icons.Default.Close, stringResource(R.string.label_close),
                                tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                    Text(stringResource(R.string.daily_rewards_hint),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    BoxWithConstraints(Modifier.fillMaxWidth()) {
                        val cellWidth = ((maxWidth - 18.dp) / 7).coerceAtLeast(32.dp)
                        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            weeklyRewardsFor(day.weekStart).forEachIndexed { index, reward ->
                                RewardCell(reward, cellWidth,
                                    selected = index == day.index,
                                    claimed = claimedDays and (1 shl index) != 0,
                                    label = labels[index])
                            }
                        }
                    }
                    if (error) Text(stringResource(R.string.daily_reward_error),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall)
                    if (!connected && !claimedToday) Text(stringResource(R.string.daily_reward_offline),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall)
                    GlassButton(onClick = {
                        val current = rewardDayNow()
                        if (current.date != day.date) {
                            day = current
                            claimedDays = cachedMask(prefs, nickname, current.weekStart)
                            return@GlassButton
                        }
                        claiming = true
                        error = false
                        claimReward(context, nickname, day) { claimed, xp ->
                            claiming = false
                            if (claimed) {
                                claimedDays = claimedDays or (1 shl day.index)
                                saveMask(prefs, nickname, day.weekStart, claimedDays)
                                xp?.let(onXpChanged)
                                finishDailyRewards()
                            } else error = true
                        }
                    }, modifier = Modifier.fillMaxWidth(), enabled = connected && !claiming && !claimedToday,
                        shape = RoundedCornerShape(17.dp)) {
                        if (claiming) CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp)
                        else Text(stringResource(if (claimedToday) R.string.daily_reward_claimed
                            else R.string.daily_reward_claim))
                    }
                }
            }
        }
    }
}
