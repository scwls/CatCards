package com.example.myapplication

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubble

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.BorderStroke
import android.Manifest
import com.example.myapplication.ui.theme.AppTheme
import com.example.myapplication.ui.theme.LocalAppTheme
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.ViewCarousel
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.ui.graphics.vector.ImageVector
import android.app.Activity
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.compose.ui.res.stringResource
import android.os.Bundle
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.mutableStateListOf
import android.provider.OpenableColumns
import java.io.InputStreamReader
import java.io.BufferedReader
import java.io.File
import java.io.ObjectInputStream
import java.io.ObjectOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.imePadding
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.lerp
import kotlin.math.abs
import kotlin.math.min
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.background
import kotlinx.coroutines.delay
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.draw.clip
import androidx.compose.animation.AnimatedVisibility
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Text
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material.icons.automirrored.filled.List
import androidx.activity.result.IntentSenderRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Switch
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TextButton
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.graphics.Brush
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Calendar
import androidx.core.app.NotificationCompat
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ServerValue
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.MutableData
import com.google.firebase.database.Transaction
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.functions.FirebaseFunctions
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.AuthResult
import java.nio.charset.StandardCharsets
import android.util.Log
import android.util.Patterns
import androidx.compose.foundation.ScrollState
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.key
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.core.app.Person
import androidx.core.app.RemoteInput
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.IconCompat
import androidx.credentials.exceptions.GetCredentialCancellationException
import com.google.android.gms.tasks.Task
import com.google.firebase.database.DatabaseReference
import java.io.Serializable
import java.lang.IllegalStateException
import kotlin.math.floor
import kotlin.math.sqrt

private const val STUDY_PREFS = "study_preferences"
private const val NICKNAME_PREFS = "user_preferences"
private const val NICKNAME_KEY = "nickname"
private const val FIREBASE_STORAGE_BUCKET = "gs://card-eng.firebasestorage.app"
private const val ERROR_REPORT_MAX_BYTES = 5L * 1024L * 1024L

object XpSystem {
    private const val XP_PREFS = "xp_prefs"
    private const val TOTAL_XP = "total_xp"
    private const val CURRENT_STREAK = "current_streak"
    private const val LAST_STREAK_DATE = "last_streak_date"
    const val DAILY_STUDY_TARGET = 20

    private fun getTodayString(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }

    private fun getYesterdayString(): String {
        val calendar = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(calendar.time)
    }

    fun visibleStreak(streak: Int, lastStreakDate: String?): Int =
        if (lastStreakDate == getTodayString() || lastStreakDate == getYesterdayString() ||
            StreakRecovery.available(lastStreakDate)) streak else 0

    fun brokenStreak(context: Context): Boolean {
        val prefs = context.getSharedPreferences(XP_PREFS, Context.MODE_PRIVATE)
        return prefs.getInt("lost_streak", 0) > 0 &&
            StreakRecovery.available(prefs.getString("lost_streak_date", null))
    }

    fun currentStreak(context: Context): Int {
        val prefs = context.getSharedPreferences(XP_PREFS, Context.MODE_PRIVATE)
        if (brokenStreak(context)) return prefs.getInt("lost_streak", 0)
        return visibleStreak(prefs.getInt(CURRENT_STREAK, 0), prefs.getString(LAST_STREAK_DATE, null))
    }

    fun syncStreak(context: Context) {
        if (StreakRecovery.restoring) return
        val prefs = context.getSharedPreferences(XP_PREFS, Context.MODE_PRIVATE)
        val lastDate = prefs.getString(LAST_STREAK_DATE, null) ?: return
        val old = prefs.getInt(CURRENT_STREAK, 0)
        val active = if (lastDate == getTodayString() || lastDate == getYesterdayString()) old else 0
        if (active != prefs.getInt(CURRENT_STREAK, 0)) {
            prefs.edit()
                .putInt("lost_streak", old)
                .putString("lost_streak_date", lastDate)
                .putInt(CURRENT_STREAK, active).apply()
        }
        if (!StreakRecovery.available(prefs.getString("lost_streak_date", null))) {
            prefs.edit().putInt("lost_streak", 0).remove("lost_streak_date").apply()
        }
        val nickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
            .getString(NICKNAME_KEY, null)
        if (!nickname.isNullOrBlank()) {
            FirebaseDatabase.getInstance().getReference("users/$nickname")
                .updateChildren(mapOf("streak" to active, "streak_date" to lastDate,
                    "lost_streak" to prefs.getInt("lost_streak", 0),
                    "lost_streak_date" to prefs.getString("lost_streak_date", "").orEmpty()))
        }
    }

    fun awardXp(context: Context, amount: Int) {
        if (amount == 0) return
        val prefs = context.getSharedPreferences(XP_PREFS, Context.MODE_PRIVATE)
        val currentXp = prefs.getInt(TOTAL_XP, 0)
        val newXp = currentXp + amount
        prefs.edit().putInt(TOTAL_XP, newXp).apply()

        val nicknamePrefs = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        val nickname = nicknamePrefs.getString(NICKNAME_KEY, null)
        if (!nickname.isNullOrEmpty()) {
            val dbRef = FirebaseDatabase.getInstance().getReference("users/$nickname/xp")
            dbRef.setValue(newXp)
        }
    }

    private var comboCounter = 0

    fun processCardStudiedForXp(context: Context, cardText: String, mode: String, isCorrect: Boolean): Pair<Int, Int> {
        val today = getTodayString()
        val prefs = context.getSharedPreferences(XP_PREFS, Context.MODE_PRIVATE)
        val todayPrefs = context.getSharedPreferences("xp_today_prefs", Context.MODE_PRIVATE)
        val lastTrackingDate = prefs.getString("last_study_date_tracking", "")
        
        if (today != lastTrackingDate) {
            // Очищаем историю ошибок и наград, так как начался новый день
            todayPrefs.edit().clear().apply()
            prefs.edit()
                .putString("last_study_date_tracking", today)
                .apply()
        }

        var awardedComboBonus = 0
        var awardedBaseXp = 0
        val cardHash = "${cardText.hashCode()}_$mode"
        
        if (isCorrect) {
            comboCounter++
            if (comboCounter > 0 && comboCounter % 10 == 0) {
                awardedComboBonus = 20
                awardXp(context, awardedComboBonus)
            }

            val alreadyAwarded = todayPrefs.getBoolean("awarded_$cardHash", false)

            if (!alreadyAwarded) {
                todayPrefs.edit().putBoolean("awarded_$cardHash", true).apply()

                val mistakes = todayPrefs.getInt("mistakes_$cardHash", 0)
                
                val baseXP = when (mode.uppercase(Locale.US)) {
                    "SWIPE" -> 2
                    "TILES" -> 4
                    "INPUT" -> 10
                    else -> 2
                }
                
                val finalXP = when (mistakes) {
                    0 -> baseXP
                    1 -> baseXP / 2 // Половина опыта, если была одна ошибка
                    else -> 0       // 0 опыта, если было 2 и более ошибок
                }

                if (finalXP > 0) {
                    awardXp(context, finalXP)
                    awardedBaseXp = finalXP
                }

            }
            val studiedToday = getLearnedToday(context)
            if (studiedToday >= DAILY_STUDY_TARGET) processStreakLogic(context)
        } else {
            comboCounter = 0
            val currentMistakes = todayPrefs.getInt("mistakes_$cardHash", 0)
            todayPrefs.edit().putInt("mistakes_$cardHash", currentMistakes + 1).apply()
        }
        return Pair(awardedBaseXp, awardedComboBonus)
    }

    private fun processStreakLogic(context: Context) {
        syncStreak(context)
        val today = getTodayString()
        val prefs = context.getSharedPreferences(XP_PREFS, Context.MODE_PRIVATE)
        val lastStreakDate = prefs.getString(LAST_STREAK_DATE, "")
        if (lastStreakDate == today) return

        val yesterday = getYesterdayString()

        var streak = prefs.getInt(CURRENT_STREAK, 0)

        if (streak > 0 && lastStreakDate != yesterday) {
            prefs.edit().putInt("lost_streak", streak)
                .putString("lost_streak_date", lastStreakDate).apply()
        }
        streak = if (lastStreakDate == yesterday) streak + 1 else 1
        
        prefs.edit()
            .putInt(CURRENT_STREAK, streak)
            .putString(LAST_STREAK_DATE, today)
            .apply()

        // Sync streak to Firebase
        val nicknamePrefs = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        val nickname = nicknamePrefs.getString(NICKNAME_KEY, null)
        if (!nickname.isNullOrEmpty()) {
            FirebaseDatabase.getInstance().getReference("users/$nickname")
                .updateChildren(mapOf("streak" to streak, "streak_date" to today,
                    "lost_streak" to prefs.getInt("lost_streak", 0),
                    "lost_streak_date" to prefs.getString("lost_streak_date", "").orEmpty()))
            StreakPawRewards.enqueue(context, nickname, today, streak)
        }
        
        val streakBonus = when {
            streak == 1 -> 20
            streak == 2 -> 0
            streak == 3 -> 50
            streak == 5 -> 80
            streak == 10 -> 150
            streak % 30 == 0 -> 300
            streak == 365 -> 1000
            streak == 730 -> 2000
            else -> 10
        }
        
        if (streakBonus > 0) {
            awardXp(context, streakBonus)
        }
    }

    fun getLevel(xp: Int): Int {
        return floor(sqrt(xp / 20.0)).toInt() + 1
    }

    fun getXpForLevel(level: Int): Int {
        val base = level - 1
        return base * base * 20
    }
}

enum class MainTab { PROFILE, DECKS, SETTINGS, CHAT }

data class UserActivity(val learned: Long, val wrong: Long, val avatar: String = MALE_DEFAULT_AVATAR)

fun incrementWrongToday(context: Context) {
    val prefs = context.getSharedPreferences(STUDY_PREFS, Context.MODE_PRIVATE)
    val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    val count = if (prefs.getString("wrong_date", "") == today) prefs.getInt("wrong_value", 0) + 1 else 1
    prefs.edit().putString("wrong_date", today).putInt("wrong_value", count).apply()
    context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE).getString(NICKNAME_KEY, null)?.let {
        val updates = mapOf<String, Any>(
            "wrong_today" to count,
            "last_active_date" to today
        )
        FirebaseDatabase.getInstance().getReference("users/$it").updateChildren(updates)
    }
}

// Функция настройки ежедневных будильников на 14:00 и 20:00
fun scheduleDailyAlarms(context: Context) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    fun setAlarmForHour(hour: Int, requestCode: Int) {
        val intent = Intent(context, StudyReminderReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val calendar = Calendar.getInstance().apply {
            timeInMillis = System.currentTimeMillis()
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
        }

        if (calendar.timeInMillis <= System.currentTimeMillis()) {
            calendar.add(Calendar.DAY_OF_YEAR, 1)
        }

        alarmManager.setRepeating(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            AlarmManager.INTERVAL_DAY,
            pendingIntent
        )
    }

    setAlarmForHour(14, 14)
    setAlarmForHour(20, 20)
}

fun sendSmartNotification(
    context: Context,
    targetNickname: String,
    notificationData: Map<String, Any>
) {
    val currentNickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        .getString(NICKNAME_KEY, "") ?: ""
    val db = FirebaseDatabase.getInstance()
    db.getReference("users/$targetNickname")
        .addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val isOnline = snapshot.child("is_online").getValue(Boolean::class.java) ?: false
                val activeChatWith = snapshot.child("active_chat_with").getValue(String::class.java) ?: ""

                // Отправляем пуш ТОЛЬКО если пользователь оффлайн И он сейчас не находится в диалоге с нами
                if (!isOnline && activeChatWith != currentNickname) {
                    db.getReference("notificationRequests/$targetNickname")
                        .push()
                        .setValue(notificationData)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                db.getReference("notificationRequests/$targetNickname")
                    .push()
                    .setValue(notificationData)
            }
        })
}

data class InAppBannerData(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val message: String,
    val avatarId: String,
    val senderNickname: String
)

@Composable
fun InAppNotificationBanner(
    banner: InAppBannerData,
    onClick: () -> Unit,
    onSendReply: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    var offsetX by remember { mutableStateOf(0f) }
    var isReplying by remember { mutableStateOf(false) }
    var replyText by remember { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(banner.id, isReplying) {
        visible = true
        if (!isReplying) {
            delay(3500)
            visible = false
            delay(300)
            onDismiss()
        }
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(300)) + slideInVertically(initialOffsetY = { -it }),
        // Убрали анимацию выезда наверх при закрытии, так как баннер уже улетел вбок
        exit = fadeOut(tween(150)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .offset { IntOffset(offsetX.roundToInt(), 0) }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        // Понизил порог до 1/3 ширины экрана или 200 пикселей (золотая середина)
                        if (abs(offsetX) > size.width / 3f || abs(offsetX) > 200f) {
                            // Берем размер экрана с хорошим запасом, чтобы баннер гарантированно улетел за края
                            val targetOffset = if (offsetX > 0) size.width.toFloat() * 1.5f else -size.width.toFloat() * 1.5f
                            coroutineScope.launch {
                                // Замедляем анимацию смахивания с 200мс до 350мс
                                animateSwipeOffset(offsetX, targetOffset, 350) { offsetX = it }
                                visible = false
                                delay(50)
                                onDismiss()
                            }
                        } else {
                            coroutineScope.launch {
                                // Возврат на место тоже делаем чуть более плавным (с 150мс до 250мс)
                                animateSwipeOffset(offsetX, 0f, 250) { offsetX = it }
                            }
                        }
                    },
                    onHorizontalDrag = { change, dragAmount ->
                        change.consume()
                        offsetX += dragAmount
                    }
                )
            }
    ) {
        GlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .clickable(enabled = !isReplying) {
                    onDismiss()
                    onClick()
                },
            shape = RoundedCornerShape(24.dp),
            tint = MaterialTheme.colorScheme.primaryContainer.copy(.83f)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(MaterialTheme.colorScheme.surface, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        AvatarImage(avatar = banner.avatarId, size = 40.dp)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = banner.title,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = banner.message,
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                        )
                    }
                    if (!isReplying) {
                        GlassIconButton(onClick = { isReplying = true }) {
                            GlassIcon(Icons.Filled.Edit, contentDescription = stringResource(R.string.reply), tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                
                AnimatedVisibility(visible = isReplying) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, bottom = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            colors = glassFieldColors(),
                            shape = RoundedCornerShape(20.dp),
                            value = replyText,
                            onValueChange = { if (it.length <= 500) replyText = it },
                            modifier = Modifier.weight(1f).focusRequester(focusRequester),
                            placeholder = { Text(stringResource(R.string.your_answer)) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                        )
                        Spacer(Modifier.width(8.dp))
                        GlassIconButton(
                            onClick = {
                                if (replyText.isNotBlank()) {
                                    onSendReply(replyText)
                                    visible = false
                                    coroutineScope.launch {
                                        delay(300)
                                        onDismiss()
                                    }
                                }
                            },
                            enabled = replyText.isNotBlank()
                        ) {
                            GlassIcon(Icons.Filled.Check, contentDescription = stringResource(R.string.send), tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                    
                    LaunchedEffect(Unit) {
                        focusRequester.requestFocus()
                    }
                }
            }
        }
    }
}

fun textToBitmap(text: String): Bitmap {
    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 100f
        textAlign = Paint.Align.CENTER
    }
    val baseline = -paint.ascent()
    val width = (paint.measureText(text) + 20f).toInt().coerceAtLeast(1)
    val height = (baseline + paint.descent() + 20f).toInt().coerceAtLeast(1)
    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    canvas.drawText(text, width / 2f, baseline + 10f, paint)
    return bitmap
}

fun getAvatarBitmap(context: Context, avatar: String): Bitmap {
    val resId = context.resources.getIdentifier(avatar, "drawable", context.packageName)
    if (resId != 0) {
        val drawable = ContextCompat.getDrawable(context, resId)
        if (drawable != null) {
            val width = drawable.intrinsicWidth.coerceAtLeast(100)
            val height = drawable.intrinsicHeight.coerceAtLeast(100)
            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            drawable.setBounds(0, 0, canvas.width, canvas.height)
            drawable.draw(canvas)
            return bitmap
        }
    }
    return textToBitmap(if (avatar.isNotBlank()) avatar else MALE_DEFAULT_AVATAR)
}

fun showAdminMessageNotification(
    context: Context,
    message: String,
    title: String = "CatCards",
    avatar: String = MALE_DEFAULT_AVATAR
) {
    val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    val channelId = "admin_msg_v2"
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        notificationManager.createNotificationChannel(
            NotificationChannel(
                channelId,
                context.getString(R.string.messages),
                NotificationManager.IMPORTANCE_HIGH
            )
        )
    }
    val intent = Intent(context, MainActivity::class.java)
    val pendingIntent = PendingIntent.getActivity(
        context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val avatarBitmap = getAvatarBitmap(context, avatar)
    val userIcon = IconCompat.createWithBitmap(avatarBitmap)
    
    val senderPerson = Person.Builder()
        .setName(title)
        .setIcon(userIcon)
        .build()

    val messagingStyle = NotificationCompat.MessagingStyle(senderPerson)
        .addMessage(message, System.currentTimeMillis(), senderPerson)
        
    // --- Добавляем логику Direct Reply ---
    val replyLabel = "Ответить..."
    val remoteInput: RemoteInput = RemoteInput.Builder("key_text_reply")
        .setLabel(replyLabel)
        .build()

    // Для каждого пользователя мы создаем уникальный ID уведомления,
    // чтобы при ответе закрывать именно его
    val notificationId = title.hashCode()

    val replyIntent = Intent(context, DirectReplyReceiver::class.java).apply {
        action = "REPLY_ACTION"
        putExtra("recipient_nickname", title) // title - это ник отправителя
        putExtra("notification_id", notificationId)
    }
    
    // Используем FLAG_MUTABLE, так как RemoteInput требует изменения интента системой
    val replyPendingIntent: PendingIntent =
        PendingIntent.getBroadcast(
            context,
            notificationId,
            replyIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
        )

    val action: NotificationCompat.Action =
        NotificationCompat.Action.Builder(
            android.R.drawable.ic_dialog_info, // Иконка (в современных Android не отображается)
            "Ответить",
            replyPendingIntent
        )
        .addRemoteInput(remoteInput)
        .setAllowGeneratedReplies(true)
        .build()
    // -------------------------------------

    val notification = NotificationCompat.Builder(context, channelId)
        .setSmallIcon(android.R.drawable.ic_dialog_info)
        .setStyle(messagingStyle)
        .addAction(action)
        .setContentIntent(pendingIntent)
        .setAutoCancel(true)
        .build()

    notificationManager.notify(notificationId, notification)
}

private fun initialThemeForGender(gender: String, context: Context): AppTheme? = when (gender) {
    "male" -> AppTheme.BLUE
    "female" -> if (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK ==
        Configuration.UI_MODE_NIGHT_YES) AppTheme.OBSIDIAN else AppTheme.PINK
    else -> null
}

open class MainActivity : ComponentActivity() {
    private fun updateNavigationBarVisibility() {
        val modeId = resources.getIdentifier("config_navBarInteractionMode", "integer", "android")
        val buttonNavigation = if (modeId != 0) {
            resources.getInteger(modeId) == 0
        } else if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            true
        } else {
            val gestures = androidx.core.view.ViewCompat.getRootWindowInsets(window.decorView)
                ?.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemGestures())
            gestures != null && gestures.left == 0 && gestures.right == 0
        }
        val controller = androidx.core.view.WindowCompat.getInsetsController(window, window.decorView)
        if (buttonNavigation) {
            controller.systemBarsBehavior =
                androidx.core.view.WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            controller.hide(androidx.core.view.WindowInsetsCompat.Type.navigationBars())
        } else {
            controller.show(androidx.core.view.WindowInsetsCompat.Type.navigationBars())
        }
    }

    override fun onResume() {
        super.onResume()
        updateNavigationBarVisibility()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) updateNavigationBarVisibility()
    }

    override fun attachBaseContext(base: Context) {
        val prefs = base.getSharedPreferences(NICKNAME_PREFS, MODE_PRIVATE)
        val savedLanguage = prefs.getString("app_language", null)
        val language = if (savedLanguage == "ru" || savedLanguage == "en") {
            savedLanguage
        } else {
            val systemLanguage = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                base.resources.configuration.locales[0].language
            } else {
                @Suppress("DEPRECATION")
                base.resources.configuration.locale.language
            }
            val selected = if (systemLanguage == "ru") "ru" else "en"
            prefs.edit().putString("app_language", selected).apply()
            selected
        }
        val configuration = android.content.res.Configuration(base.resources.configuration)
        configuration.setLocale(Locale.forLanguageTag(language))
        super.attachBaseContext(base.createConfigurationContext(configuration))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_MyApplication)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            getSystemService(NotificationManager::class.java).createNotificationChannel(
                NotificationChannel(
                    "admin_msg_v2",
                    "Сообщения от разработчика",
                    NotificationManager.IMPORTANCE_HIGH
                )
            )
        }

        // Запускаем будильники при старте
        scheduleDailyAlarms(this)
        
        // Уведомления доставляются через Firebase Cloud Messaging.
        setContent {
            val context = LocalContext.current
            val prefs = context.getSharedPreferences(NICKNAME_PREFS, MODE_PRIVATE)
            var theme by remember {
                mutableStateOf(AppTheme.restore(prefs.getString("app_theme", null), prefs.getBoolean("is_pink_theme", false)))
            }
            LaunchedEffect(theme) { updateLauncherForTheme(theme) }
            var showingCat by rememberSaveable { mutableStateOf(savedInstanceState == null) }
            if (showingCat) {
                MyApplicationTheme(theme = theme) {
                    LaunchCat { showingCat = false }
                }
                return@setContent
            }

            // Читаем сохраненную тему из настроек, чтобы передать ее в тему приложения

            // Запрос разрешения на уведомления для Android 13+
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                val permissionLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestPermission()
                ) { _ -> }
                LaunchedEffect(Unit) {
                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }

            MyApplicationTheme(theme = theme) {
                androidx.compose.runtime.SideEffect {
                    val bars = androidx.core.view.WindowCompat.getInsetsController(window, window.decorView)
                    bars.isAppearanceLightStatusBars = theme == AppTheme.PINK
                    bars.isAppearanceLightNavigationBars = theme == AppTheme.PINK
                }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.fillMaxSize().ambient().padding(innerPadding)) {
                        var googlePendingAuth by remember { mutableStateOf<Pair<String, String>?>(null) }
                        var hasNickname by remember {
                            mutableStateOf(FirebaseAuth.getInstance().currentUser != null &&
                                !context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
                                    .getString(NICKNAME_KEY, null).isNullOrBlank())
                        }
                        var backupSetupCompleted by remember {
                            mutableStateOf(context.getSharedPreferences(NICKNAME_PREFS,
                                MODE_PRIVATE
                            )
                                .getBoolean("backup_setup_completed", false))
                        }
                        // Keep the system Back button from finishing the activity on screens
                        // outside the study session, including registration.
                        BackHandler(enabled = googlePendingAuth != null || !hasNickname || !backupSetupCompleted) {
                            // Intentionally stay on the current screen.
                        }
                        if (googlePendingAuth != null) {
                            GoogleNicknameSetupScreen(
                                email = googlePendingAuth!!.second,
                                onNicknameSet = {
                                    initialThemeForGender(prefs.getString("gender", "unspecified").orEmpty(), context)?.let {
                                        theme = it
                                        prefs.edit().putString("app_theme", it.name).apply()
                                    }
                                    googlePendingAuth = null
                                    hasNickname = true
                                }
                            )
                        } else if (!hasNickname) {
                            AuthScreen(
                                onGoogleNeedsNickname = { uid, email ->
                                    googlePendingAuth = Pair(uid, email)
                                },
                                onAuthenticated = { uid, email, username, isSignUpAction, age, gender ->
                                    if (isSignUpAction) {
                                        val shortId = String.format(Locale.US, "%04d", (0..9999).random())
                                        val defaultAvatar = defaultAvatarForGender(gender)
                                        // При регистрации сохраняем и username, и email, и сгенерированный ID
                                        context.getSharedPreferences(NICKNAME_PREFS,
                                            MODE_PRIVATE
                                        )
                                            .edit()
                                            .putString(NICKNAME_KEY, username)
                                            .putString("email", email)
                                            .putString("short_id", shortId)
                                            .putInt("age", age)
                                            .putString("gender", gender)
                                            .putString("user_avatar", defaultAvatar)
                                            .apply()
                                        
                                        FirebaseDatabase.getInstance().getReference("users/$username").apply {
                                            child("email").setValue(email)
                                            child("learned_today").setValue(0L)
                                            child("short_id").setValue(shortId)
                                            child("age").setValue(age)
                                            child("gender").setValue(gender)
                                            child("avatar").setValue(defaultAvatar)
                                            child("currency_balance").setValue(0L)
                                        }
                                        initialThemeForGender(gender, context)?.let {
                                            theme = it
                                            prefs.edit().putString("app_theme", it.name).apply()
                                        }
                                    } else {
                                        // При входе берем никнейм из базы, так как мы его не знаем
                                        FirebaseDatabase.getInstance().getReference("users").orderByChild("email").equalTo(email)
                                            .addListenerForSingleValueEvent(object : ValueEventListener {
                                                override fun onDataChange(snapshot: DataSnapshot) {
                                                    val userNode = snapshot.children.firstOrNull()
                                                    val foundUsername = userNode?.key
                                                    val foundShortId = userNode?.child("short_id")?.getValue(String::class.java) ?: ""
                                                    if (foundUsername != null) {
                                                        context.getSharedPreferences(NICKNAME_PREFS,
                                                            MODE_PRIVATE
                                                        )
                                                            .edit()
                                                            .putString(NICKNAME_KEY, foundUsername)
                                                            .putString("email", email)
                                                            .putString("short_id", foundShortId)
                                                            .apply()
                                                    }
                                                }
                                                override fun onCancelled(error: DatabaseError) {}
                                            })
                                    }
                                    hasNickname = true
                                }
                            )
                        } else if (!backupSetupCompleted) {
                            BackupSetupScreen(
                                onComplete = { backupSetupCompleted = true }
                            )
                        } else {
                            // Передаем OnThemeChange в FlashcardApp, чтобы она могла поменять тему
                            FlashcardApp(
                                theme = theme,
                                onThemeChange = {
                                    theme = it
                                    prefs.edit().putString("app_theme", it.name).apply()
                                },
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AuthScreen(
    onAuthenticated: (String, String, String, Boolean, Int, String) -> Unit,
    onGoogleNeedsNickname: (String, String) -> Unit = { _, _ -> }
) {
    val context = LocalContext.current
    val auth = remember { FirebaseAuth.getInstance() }
    var isSignUp by remember { mutableStateOf(false) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("unspecified") }
    var username by remember { mutableStateOf("") } // Новое поле для имени пользователя
    var error by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    var showPassword by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    var resetMessage by remember { mutableStateOf<String?>(null) }
    val hasEnoughLength = password.length >= 8
    val hasUppercase = password.any { it.isUpperCase() }
    val hasSpecialCharacter = password.any { !it.isLetterOrDigit() }
    val passwordScore = listOf(hasEnoughLength, hasUppercase, hasSpecialCharacter).count { it }
    val passwordProgress by animateFloatAsState(
        targetValue = passwordScore / 3f,
        animationSpec = tween(durationMillis = 300),
        label = "password-strength"
    )
    val passwordColor by animateColorAsState(
        targetValue = when (passwordScore) {
            3 -> MaterialTheme.colorScheme.tertiary
            2 -> Color(0xFFF9A825)
            else -> MaterialTheme.colorScheme.error
        },
        animationSpec = tween(durationMillis = 300),
        label = "password-strength-color"
    )
    val passwordStatus = listOf(
        hasEnoughLength to stringResource(com.example.myapplication.R.string.password_requirement_length),
        hasUppercase to stringResource(com.example.myapplication.R.string.password_requirement_uppercase),
        hasSpecialCharacter to stringResource(com.example.myapplication.R.string.password_requirement_special)
    )
    var isWaitingForVerification by remember { mutableStateOf(false) }

    // Автоматическая проверка статуса верификации, если мы ждем подтверждения
    LaunchedEffect(isWaitingForVerification) {
        if (isWaitingForVerification) {
            while (true) {
                delay(3000) // Проверяем каждые 3 секунды
                val user = auth.currentUser
                if (user != null) {
                    user.reload().addOnSuccessListener {
                        if (user.isEmailVerified) {
                            isWaitingForVerification = false
                            onAuthenticated(user.uid, user.email ?: "", username.trim(), isSignUp, age.toIntOrNull() ?: 0, gender)
                        }
                    }
                }
            }
        }
    }

    AuthForm {
        AuthTabs(signUp = isSignUp, enabled = !busy) {
            isSignUp = it
            error = null
        }
        AuthFields(
            signUp = isSignUp, name = username, email = email, password = password,
            visible = showPassword,
            onName = { username = it }, onEmail = { email = it }, onPassword = { password = it },
            toggle = { showPassword = !showPassword }
        )

        if (isSignUp) {
            Spacer(Modifier.height(12.dp))
            RegistrationDetails(age, { age = it }, gender, { gender = it })
            Column(modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 12.dp)) {
                LinearProgressIndicator(
                    progress = { passwordProgress },
                    color = passwordColor,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth().height(6.dp)
                )
                Text(
                    text = when (passwordScore) {
                        3 -> stringResource(com.example.myapplication.R.string.password_strength_high)
                        2 -> stringResource(com.example.myapplication.R.string.password_strength_medium)
                        1 -> stringResource(com.example.myapplication.R.string.password_strength_low)
                        else -> stringResource(com.example.myapplication.R.string.password_strength_none)
                    },
                    color = passwordColor,
                    style = MaterialTheme.typography.labelMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
                passwordStatus.forEach { (passed, requirement) ->
                    Text(
                        text = "${if (passed) "✓" else "○"} $requirement",
                        color = if (passed) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        } else {
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(bottom = 8.dp)) }
        AuthAction(enabled = !busy, onClick = {
            val normalizedEmail = email.trim()
            val normalizedUsername = username.trim()
            if (isSignUp && normalizedUsername.isBlank()) {
                error = context.getString(com.example.myapplication.R.string.error_enter_username)
            } else if (!Patterns.EMAIL_ADDRESS.matcher(normalizedEmail).matches()) {
                error = context.getString(com.example.myapplication.R.string.error_invalid_email)
            } else if (isSignUp && age.toIntOrNull() !in 1..120) {
                error = context.getString(R.string.registration_age_error)
            } else if (isSignUp && passwordScore < 3) {
                error = context.getString(com.example.myapplication.R.string.error_weak_password)
            } else {
                busy = true
                error = null
                val task = if (isSignUp) auth.createUserWithEmailAndPassword(normalizedEmail, password)
                else auth.signInWithEmailAndPassword(normalizedEmail, password)
                
                task.addOnSuccessListener { result ->
                    val user = result.user
                    if (user != null) {
                        if (isSignUp) {
                            user.sendEmailVerification()
                            error = context.getString(com.example.myapplication.R.string.account_created_email_sent, normalizedEmail)
                            isWaitingForVerification = true // Запускаем цикл проверки
                            // Убрали auth.signOut(), чтобы reload() работал и мы могли проверять статус
                        } else {
                            // Пытается войти
                            if (user.isEmailVerified) {
                                // Если это вход (не регистрация), передаем пустую строку, так как мы берем ник из БД
                                onAuthenticated(user.uid, normalizedEmail, "", isSignUp, 0, "unspecified")
                            } else {
                                user.sendEmailVerification() // На всякий случай отправляем еще раз
                                error = context.getString(com.example.myapplication.R.string.error_email_not_verified_email_sent, normalizedEmail)
                                isWaitingForVerification = true
                            }
                        }
                    }
                }.addOnFailureListener { exception ->
                    error = when {
                        exception.message?.contains("CONFIGURATION_NOT_FOUND", ignoreCase = true) == true ->
                            context.getString(com.example.myapplication.R.string.error_firebase_auth_not_configured)
                        exception.message?.contains("INVALID_LOGIN_CREDENTIALS", ignoreCase = true) == true ||
                        exception.message?.contains("INVALID_PASSWORD", ignoreCase = true) == true ||
                        exception.message?.contains("USER_NOT_FOUND", ignoreCase = true) == true ||
                        exception.message?.contains("credential is incorrect", ignoreCase = true) == true ->
                            context.getString(com.example.myapplication.R.string.error_invalid_credentials)
                        exception.message?.contains("EMAIL_EXISTS", ignoreCase = true) == true ->
                            context.getString(com.example.myapplication.R.string.error_email_exists)
                        else ->
                            exception.message ?: context.getString(com.example.myapplication.R.string.error_operation_failed)
                    }
                }.addOnCompleteListener { busy = false }
            }
        }, label = if (busy) stringResource(com.example.myapplication.R.string.label_please_wait) else if (isSignUp) stringResource(com.example.myapplication.R.string.label_register) else stringResource(com.example.myapplication.R.string.label_login))

        val coroutineScope = rememberCoroutineScope()
        val googleAuthManager = remember { GoogleAuthManager(context) }

        Spacer(modifier = Modifier.height(8.dp))

        AuthAction(
            google = true,
            enabled = !busy,
            onClick = {
                busy = true
                error = null
                coroutineScope.launch {
                    try {
                        val googleUserData = googleAuthManager.signIn(context)
                        if (googleUserData != null) {
                            val uid = googleAuthManager.firebaseAuthWithGoogle(googleUserData.idToken)
                            val email = googleUserData.email
                            
                            val db = FirebaseDatabase.getInstance()
                            db.getReference("users").orderByChild("email").equalTo(email)
                                .addListenerForSingleValueEvent(object : ValueEventListener {
                                    override fun onDataChange(snapshot: DataSnapshot) {
                                        val userNode = snapshot.children.firstOrNull()
                                        val foundUsername = userNode?.key
                                        val foundShortId = userNode?.child("short_id")?.getValue(String::class.java) ?: ""

                                        if (userNode != null && !foundUsername.isNullOrBlank()) {
                                            context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
                                                .edit()
                                                .putString(NICKNAME_KEY, foundUsername)
                                                .putString("email", email)
                                                .putString("short_id", foundShortId)
                                                .apply()
                                            onAuthenticated(uid, email, foundUsername, false, 0, "unspecified")
                                        } else {
                                            onGoogleNeedsNickname(uid, email)
                                        }
                                        busy = false
                                    }

                                    override fun onCancelled(dbError: DatabaseError) {
                                        error = context.getString(com.example.myapplication.R.string.error_database, dbError.message)
                                        busy = false
                                    }
                                })
                        } else {
                            busy = false
                        }
                    } catch (e: Exception) {
                        busy = false
                        if (e !is GetCredentialCancellationException) {
                            error = context.getString(com.example.myapplication.R.string.error_google_sign_in, e.message)
                        }
                    }
                }
            },
            label = stringResource(com.example.myapplication.R.string.label_google_sign_in)
        )

        if (!isSignUp) {
            TextButton(onClick = { resetMessage = null; showResetDialog = true }) {
                Text(stringResource(com.example.myapplication.R.string.label_forgot_password), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            modifier = Modifier.dialogGlass(),
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.Transparent,
            textContentColor = MaterialTheme.colorScheme.onSurface,            onDismissRequest = { if (!busy) showResetDialog = false },
            title = { Text(androidx.compose.ui.res.stringResource(com.example.myapplication.R.string.title_password_recovery)) },
            text = {
                Column {
                    Text(stringResource(com.example.myapplication.R.string.desc_password_recovery))
                    OutlinedTextField(
                        colors = glassFieldColors(),
                        shape = RoundedCornerShape(20.dp),
                        value = email,
                        onValueChange = { email = it; resetMessage = null },
                        label = { Text(androidx.compose.ui.res.stringResource(com.example.myapplication.R.string.label_email)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                    )
                    resetMessage?.let { Text(it, modifier = Modifier.padding(top = 8.dp)) }
                }
            },
            confirmButton = {
                TextButton(enabled = !busy, onClick = {
                    val normalizedEmail = email.trim()
                    if (!Patterns.EMAIL_ADDRESS.matcher(normalizedEmail).matches()) {
                        resetMessage = context.getString(com.example.myapplication.R.string.error_invalid_email)
                    } else {
                        busy = true
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                            auth.setLanguageCode(context.resources.configuration.locales[0].language)
                        } else {
                            @Suppress("DEPRECATION")
                            auth.setLanguageCode(context.resources.configuration.locale.language)
                        }
                        auth.sendPasswordResetEmail(normalizedEmail)
                            .addOnSuccessListener {
                                resetMessage = context.getString(com.example.myapplication.R.string.msg_recovery_email_sent)
                            }
                            .addOnFailureListener { exception ->
                                resetMessage = exception.message ?: context.getString(com.example.myapplication.R.string.error_recovery_email_failed)
                            }
                            .addOnCompleteListener { busy = false }
                    }
                }) { Text(stringResource(com.example.myapplication.R.string.label_send)) }
            },
            dismissButton = {
                TextButton(enabled = !busy, onClick = { showResetDialog = false }) { Text(
                    stringResource(com.example.myapplication.R.string.label_close)
                ) }
            }
        )
    }
}

@Composable
fun GoogleNicknameSetupScreen(
    email: String,
    onNicknameSet: (String) -> Unit
) {
    val context = LocalContext.current
    var nickname by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("unspecified") }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var isSaving by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Brand()
        Spacer(Modifier.height(16.dp))
        Text(
            "Придумайте никнейм",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            "Вы вошли через Google ($email). Укажите никнейм для вашего профиля в CatCards.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            colors = glassFieldColors(),
            shape = RoundedCornerShape(20.dp),
            value = nickname,
            onValueChange = { newValue ->
                if (newValue.all { it in 'a'..'z' || it in 'A'..'Z' || it in '0'..'9' || it == '_' }) {
                    nickname = newValue
                    errorMsg = null
                }
            },
            label = { Text("Никнейм") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            "Используйте латинские буквы, цифры и знак подчеркивания",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        RegistrationDetails(age, { age = it }, gender, { gender = it })
        Spacer(Modifier.height(16.dp))
        errorMsg?.let {
            Text(
                it,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 16.dp),
                textAlign = TextAlign.Center
            )
        }

        GlassButton(
            enabled = !isSaving && nickname.isNotBlank(),
            onClick = {
                val cleanNickname = nickname.trim()
                if (cleanNickname.isBlank()) {
                    errorMsg = "Никнейм не может быть пустым"
                    return@GlassButton
                }
                if (age.toIntOrNull() !in 1..120) {
                    errorMsg = context.getString(R.string.registration_age_error)
                    return@GlassButton
                }
                isSaving = true
                errorMsg = null
                val db = FirebaseDatabase.getInstance()

                db.getReference("users/$cleanNickname")
                    .addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(snapshot: DataSnapshot) {
                            if (snapshot.exists()) {
                                errorMsg = "Этот никнейм уже занят!"
                                isSaving = false
                            } else {
                                val shortId = String.format(Locale.US, "%04d", (0..9999).random())
                                val defaultAvatar = defaultAvatarForGender(gender)
                                context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
                                    .edit()
                                    .putString(NICKNAME_KEY, cleanNickname)
                                    .putString("email", email)
                                    .putString("short_id", shortId)
                                    .putInt("age", age.toInt())
                                    .putString("gender", gender)
                                    .putString("user_avatar", defaultAvatar)
                                    .apply()

                                val userRef = db.getReference("users/$cleanNickname")
                                userRef.child("age").setValue(age.toInt())
                                userRef.child("gender").setValue(gender)
                                userRef.child("avatar").setValue(defaultAvatar)
                                userRef.child("email").setValue(email)
                                userRef.child("learned_today").setValue(0L)
                                userRef.child("currency_balance").setValue(0L)
                                userRef.child("short_id").setValue(shortId).addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        onNicknameSet(cleanNickname)
                                    } else {
                                        errorMsg = "Не удалось сохранить никнейм"
                                        isSaving = false
                                    }
                                }
                            }
                        }

                        override fun onCancelled(error: DatabaseError) {
                            errorMsg = "Ошибка базы данных: ${error.message}"
                            isSaving = false
                        }
                    })
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isSaving) "Сохранение..." else "Сохранить и продолжить")
        }
    }
}

@Composable
fun BackupSetupScreen(onComplete: () -> Unit) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
    var selectedFrequency by remember { mutableStateOf(prefs.getInt("backup_frequency", 0)) }
    var isConfiguring by remember { mutableStateOf(false) }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    
    val coroutineScope = rememberCoroutineScope()
    val driveBackupManager = remember { GoogleDriveBackupManager(context) }
    val authLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            prefs.edit().putInt("backup_frequency", selectedFrequency).putBoolean("backup_setup_completed", true).apply()
            CloudBackupWorker.schedule(context, selectedFrequency)
            onComplete()
        } else {
            errorMsg = "Авторизация отменена. Попробуйте еще раз или выберите 'Не делать'."
            isConfiguring = false
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        DeckHeading("Облачное сохранение", Modifier.padding(bottom = 16.dp))
        Text("Как часто вы хотите автоматически сохранять колоды в Google Диск?", textAlign = TextAlign.Center, modifier = Modifier.padding(bottom = 24.dp))
        
        val options = listOf(
            0 to "Не делать",
            3 to "Раз в 3 дня",
            7 to "Раз в неделю",
            30 to "Раз в месяц"
        )
        
        options.forEach { (days, label) ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)
                    .deckPanel(tint = if (selectedFrequency == days) MaterialTheme.colorScheme.primary.copy(.08f) else Color.Transparent)
                    .clickable { selectedFrequency = days }.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedFrequency == days,
                    onClick = { selectedFrequency = days }
                )
                Spacer(Modifier.width(8.dp))
                Text(label, style = MaterialTheme.typography.bodyLarge)
            }
        }
        
        errorMsg?.let {
            Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 16.dp), textAlign = TextAlign.Center)
        }

        Spacer(modifier = Modifier.height(24.dp))

        GlassButton(
            onClick = {
                if (selectedFrequency > 0) {
                    isConfiguring = true
                    errorMsg = null
                    coroutineScope.launch {
                        try {
                            driveBackupManager.getAccessToken() // Пытаемся авторизоваться
                            prefs.edit().putInt("backup_frequency", selectedFrequency).putBoolean("backup_setup_completed", true).apply()
                            CloudBackupWorker.schedule(context, selectedFrequency)
                            onComplete()
                        } catch (e: GoogleDriveBackupManager.ResolutionRequiredException) {
                            e.pendingIntent?.intentSender?.let { sender ->
                                authLauncher.launch(IntentSenderRequest.Builder(sender).build())
                            }
                        } catch (e: Exception) {
                            errorMsg = "Ошибка: ${e.message}"
                            isConfiguring = false
                        }
                    }
                } else {
                    prefs.edit().putInt("backup_frequency", 0).putBoolean("backup_setup_completed", true).apply()
                    CloudBackupWorker.schedule(context, 0)
                    onComplete()
                }
            },
            enabled = !isConfiguring,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isConfiguring) "Настройка..." else "Продолжить")
        }
    }
}

@Composable
fun GuestProfileScreen(
    userNickname: String,
    onBack: () -> Unit,
    onMessageClick: (String) -> Unit
) {
    BackHandler(enabled = true) {
        onBack()
    }

    var profile by remember(userNickname) { mutableStateOf<DataSnapshot?>(null) }
    var error by remember(userNickname) { mutableStateOf<String?>(null) }
    var loading by remember(userNickname) { mutableStateOf(true) }
    var showSendDeckDialog by remember(userNickname) { mutableStateOf(false) }
    val context = LocalContext.current
    DisposableEffect(userNickname) {
        val ref = FirebaseDatabase.getInstance().getReference("users/$userNickname")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                profile = snapshot
                error = if (snapshot.exists()) null else context.getString(R.string.guest_profile_not_found)
                loading = false
            }
            override fun onCancelled(databaseError: DatabaseError) {
                error = context.getString(R.string.guest_profile_failed_to_load)
                loading = false
            }
        }
        ref.addValueEventListener(listener)
        onDispose { ref.removeEventListener(listener) }
    }
    val data = profile
    if (!loading && error == null && data != null) {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val activeToday = data.child("last_active_date").getValue(String::class.java) == today
        fun number(key: String) = ((data.child(key).value as? Number)?.toLong() ?: 0L)
            .coerceIn(0L, Int.MAX_VALUE.toLong()).toInt()
        ProfileDashboard(
            nickname = userNickname,
            shortId = data.child("short_id").getValue(String::class.java).orEmpty(),
            avatar = data.child("avatar").getValue(String::class.java)
                ?: defaultAvatarForGender(data.child("gender").getValue(String::class.java).orEmpty()),
            xp = number("xp"),
            streak = data.child("streak_date").getValue(String::class.java)?.let {
                XpSystem.visibleStreak(number("streak"), it)
            }?.let { active ->
                if (StreakRecovery.available(data.child("lost_streak_date").getValue(String::class.java)))
                    number("lost_streak") else active
            } ?: number("streak"),
            streakBroken = StreakRecovery.available(data.child("lost_streak_date").getValue(String::class.java)) ||
                StreakRecovery.available(data.child("streak_date").getValue(String::class.java)),
            learned = if (activeToday) number("learned_today") else 0,
            wrong = if (activeToday) number("wrong_today") else 0,
            description = data.child("description").getValue(String::class.java).orEmpty(),
            editing = false,
            presence = PresenceInfo(
                data.child("is_online").getValue(Boolean::class.java) == true,
                (data.child("last_seen").value as? Number)?.toLong()
            ),
            currencyBalance = number("currency_balance"),
            onFriends = {}, onAvatar = {}, onDescription = {}, onEdit = {},
            onBack = onBack,
            onMessage = {
                onMessageClick(data.child("avatar").getValue(String::class.java)
                    ?: defaultAvatarForGender(data.child("gender").getValue(String::class.java).orEmpty()))
            },
            onSendDeck = { showSendDeckDialog = true }
        )
    } else {
        Column(Modifier.fillMaxSize().padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                GlassIconButton(onClick = onBack) {
                    GlassIcon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.label_back))
                }
                DeckHeading(stringResource(R.string.guest_profile_title))
            }
            Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                if (loading) CircularProgressIndicator()
                else Text(error.orEmpty(), color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }

    if (showSendDeckDialog) {
        SendDeckDialog(
            targetUserNickname = userNickname,
            onDismiss = { showSendDeckDialog = false }
        )
    }
}

@Composable
fun SendDeckDialog(
    targetUserNickname: String,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val myBlocks = remember { loadBlocksFromStorage(context) ?: emptyList() }
    var isSending by remember { mutableStateOf(false) }
    var sendStatusMessage by remember { mutableStateOf<String?>(null) }
    
    val csvPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            isSending = true
            val name = getFileName(context, uri).removeSuffix(".csv")
            val cards = loadFlashcardsFromUri(context, uri)
            if (cards.isNotEmpty()) {
                sendDeckToUser(
                    context = context,
                    targetUserNickname = targetUserNickname,
                    deckName = name,
                    cards = cards,
                    onSuccess = {
                        isSending = false
                        Toast.makeText(context, context.getString(R.string.deck_sent_success_format, name, targetUserNickname), Toast.LENGTH_SHORT).show()
                        onDismiss()
                    },
                    onFailure = { err ->
                        isSending = false
                        sendStatusMessage = err
                    }
                )
            } else {
                isSending = false
                sendStatusMessage = context.getString(R.string.deck_failed_to_read_file)
            }
        }
    }

    Dialog(onDismissRequest = { if (!isSending) onDismiss() }) {
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            solid = true
        ) {
            Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                DeckHeading(stringResource(R.string.send_deck_title))
                Text(stringResource(R.string.send_deck_select_for_format, targetUserNickname), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 16.dp))
                
                if (isSending) {
                    CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                } else {
                    if (myBlocks.isEmpty()) {
                        Text(stringResource(R.string.send_deck_no_saved_decks), color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 12.dp))
                    } else {
                        LazyColumn(modifier = Modifier.heightIn(max = 200.dp)) {
                            items(myBlocks) { block ->
                                GlassCard(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clip(RoundedCornerShape(24.dp))
                                        .clickable {
                                            isSending = true
                                            sendDeckToUser(
                                                context = context,
                                                targetUserNickname = targetUserNickname,
                                                deckName = block.name,
                                                cards = block.cards,
                                                onSuccess = {
                                                    isSending = false
                                                    Toast.makeText(context, context.getString(R.string.deck_sent_success_format, block.name, targetUserNickname), Toast.LENGTH_SHORT).show()
                                                    onDismiss()
                                                },
                                                onFailure = { err ->
                                                    isSending = false
                                                    sendStatusMessage = err
                                                }
                                            )
                                        }
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(block.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                        Text("${block.cards.size} ${stringResource(R.string.send_deck_items_count)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    GlassOutlinedButton(
                        onClick = { csvPicker.launch("*/*") },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.send_deck_from_file_csv))
                    }
                }
                
                sendStatusMessage?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                TextButton(
                    onClick = onDismiss,
                    enabled = !isSending,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.label_cancel))
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(blocks: MutableList<FlashcardBlock>, onChatDetailOpen: (Boolean) -> Unit = {}) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
    val defaultUser = stringResource(R.string.profile_default_user)
    val nickname = prefs.getString(NICKNAME_KEY, defaultUser) ?: defaultUser
    val shortId = prefs.getString("short_id", "") ?: ""
    
    var profileToView by remember { mutableStateOf<String?>(null) }
    var selectedChatUser by remember { mutableStateOf<String?>(null) }
    var selectedChatAvatar by remember { mutableStateOf<String?>(null) }

    if (profileToView != null) {
        GuestProfileScreen(
            userNickname = profileToView!!,
            onBack = { profileToView = null },
            onMessageClick = { avatar ->
                selectedChatUser = profileToView
                selectedChatAvatar = avatar
                profileToView = null
                onChatDetailOpen(true)
            }
        )
    } else if (selectedChatUser != null) {
        ChatDetailScreen(
            recipient = selectedChatUser!!,
            initialAvatar = selectedChatAvatar,
            onBack = {
                selectedChatUser = null
                onChatDetailOpen(false)
            },
            onViewProfile = { profileToView = selectedChatUser },
            blocks = blocks
        )
    } else {
        var description by remember { mutableStateOf(prefs.getString("user_description", "") ?: "") }
    var isEditingDescription by remember { mutableStateOf(false) }
    
    var selectedAvatar by remember { mutableStateOf(prefs.getString("user_avatar", null)
        ?: defaultAvatarForGender(prefs.getString("gender", "unspecified").orEmpty())) }
    var showAvatarDialog by remember { mutableStateOf(false) }
    
    
    val learnedToday = getLearnedToday(context)
    val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    val wrongToday = if (context.getSharedPreferences(STUDY_PREFS, Context.MODE_PRIVATE).getString("wrong_date", "") == today) {
        context.getSharedPreferences(STUDY_PREFS, Context.MODE_PRIVATE).getInt("wrong_value", 0)
    } else {
        0
    }

    var showFriendsDialog by remember { mutableStateOf(false) }
    val xpPrefs = context.getSharedPreferences("xp_prefs", Context.MODE_PRIVATE)
    val currencyBalance = rememberCurrencyBalance(nickname)
    var profileStreak by remember { mutableIntStateOf(XpSystem.currentStreak(context)) }
    var profileStreakBroken by remember { mutableStateOf(XpSystem.brokenStreak(context)) }
    LaunchedEffect(nickname) {
        while (true) {
            XpSystem.syncStreak(context)
            profileStreak = XpSystem.currentStreak(context)
            profileStreakBroken = XpSystem.brokenStreak(context)
            delay(30_000)
        }
    }
    ProfileDashboard(
        nickname = nickname,
        shortId = shortId,
        avatar = selectedAvatar,
        xp = xpPrefs.getInt("total_xp", 0),
        streak = profileStreak,
        streakBroken = profileStreakBroken,
        onStreakRestored = {
            profileStreak = XpSystem.currentStreak(context)
            profileStreakBroken = XpSystem.brokenStreak(context)
        },
        learned = learnedToday,
        wrong = wrongToday,
        currencyBalance = currencyBalance,
        description = description,
        editing = isEditingDescription,
        onFriends = { showFriendsDialog = true },
        onAvatar = { showAvatarDialog = true },
        onDescription = { description = it },
        onEdit = {
            if (isEditingDescription) {
                prefs.edit().putString("user_description", description).apply()
                FirebaseDatabase.getInstance().getReference("users/$nickname/description").setValue(description)
            }
            isEditingDescription = !isEditingDescription
        }
    )

    if (showAvatarDialog) {
        AvatarPicker(
            current = selectedAvatar,
            nickname = nickname,
            balance = currencyBalance,
            onDismiss = { showAvatarDialog = false },
            onSave = { avatar ->
                selectedAvatar = avatar
                showAvatarDialog = false
                prefs.edit().putString("user_avatar", avatar).apply()
                FirebaseDatabase.getInstance().getReference("users/$nickname/avatar").setValue(avatar)
            }
        )
    }

    if (showFriendsDialog) {
        FriendsDialog(
            currentNickname = nickname,
            onDismiss = { showFriendsDialog = false },
            onFriendClick = { profileToView = it }
        )
    }
}
}

@Composable
fun FriendsDialog(
    currentNickname: String,
    onDismiss: () -> Unit,
    onFriendClick: (String) -> Unit = {}
) {
    val context = LocalContext.current
    var currentTab by remember { mutableStateOf(0) } // 0 = Мои, 1 = Поиск, 2 = Запросы
    var friendIdInput by remember { mutableStateOf("") }
    var statusMessage by remember { mutableStateOf<String?>(null) }
    
    var incomingRequests by remember { mutableStateOf<List<String>>(emptyList()) }
    var friendsList by remember { mutableStateOf<List<Pair<String, String>>>(emptyList()) } // nickname to avatar
    
    var searchResultNickname by remember { mutableStateOf<String?>(null) }
    var searchResultAvatar by remember { mutableStateOf<String?>(null) }
    var isSearching by remember { mutableStateOf(false) }

    // Поиск по 4-значному ID
    LaunchedEffect(friendIdInput) {
        if (friendIdInput.length == 4) {
            isSearching = true
            statusMessage = null
            searchResultNickname = null
            searchResultAvatar = null
            val db = FirebaseDatabase.getInstance()
            db.getReference("users").orderByChild("short_id").equalTo(friendIdInput)
                .addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        isSearching = false
                        val targetNode = snapshot.children.firstOrNull()
                        if (targetNode != null) {
                            val targetNickname = targetNode.key ?: ""
                            if (targetNickname.equals(currentNickname, ignoreCase = true)) {
                                statusMessage = "Это ваш собственный ID"
                            } else {
                                searchResultNickname = targetNickname
                                searchResultAvatar = targetNode.child("avatar").getValue(String::class.java)
                                    ?: defaultAvatarForGender(targetNode.child("gender").getValue(String::class.java).orEmpty())
                            }
                        } else {
                            statusMessage = "Пользователь не найден"
                        }
                    }
                    override fun onCancelled(error: DatabaseError) {
                        isSearching = false
                        statusMessage = "Ошибка: ${error.message}"
                    }
                })
        } else {
            searchResultNickname = null
            searchResultAvatar = null
        }
    }
    
    // Загрузка входящих запросов и списка друзей
    LaunchedEffect(currentNickname) {
        val db = FirebaseDatabase.getInstance()
        
        // Входящие запросы
        db.getReference("friend_requests/$currentNickname")
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    incomingRequests = snapshot.children.mapNotNull { it.key }
                }
                override fun onCancelled(error: DatabaseError) {}
            })
            
        // Список друзей
        db.getReference("friends/$currentNickname")
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val friendIds = snapshot.children.mapNotNull { it.key }
                    if (friendIds.isEmpty()) {
                        friendsList = emptyList()
                        return
                    }
                    db.getReference("users").addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(usersSnap: DataSnapshot) {
                            friendsList = friendIds.mapNotNull { fId ->
                                val friendNode = usersSnap.child(fId)
                                val avatar = friendNode.child("avatar").getValue(String::class.java)
                                    ?: defaultAvatarForGender(friendNode.child("gender").getValue(String::class.java).orEmpty())
                                fId to avatar
                            }
                        }
                        override fun onCancelled(error: DatabaseError) {}
                    })
                }
                override fun onCancelled(error: DatabaseError) {}
            })
    }
    
    Dialog(onDismissRequest = onDismiss) {
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            solid = true
        ) {
            Column(Modifier.padding(20.dp).verticalScroll(rememberScrollState())) {
                DeckHeading("Друзья", Modifier.padding(bottom = 14.dp))
                
                DeckTabs(Modifier.padding(bottom = 16.dp)) {
                    DeckTab(
                        selected = currentTab == 0,
                        onClick = { currentTab = 0; statusMessage = null },
                    ) { Text("Мои", fontSize = 12.sp) }
                    DeckTab(
                        selected = currentTab == 1,
                        onClick = { currentTab = 1; statusMessage = null },
                    ) { Text("Поиск", fontSize = 12.sp) }
                    DeckTab(
                        selected = currentTab == 2,
                        onClick = { currentTab = 2; statusMessage = null },
                    ) { Text(if (incomingRequests.isEmpty()) "Запросы" else "Запросы ${incomingRequests.size}",
                        fontSize = 12.sp, lineHeight = 15.sp, textAlign = TextAlign.Center) }
                }
                
                when (currentTab) {
                    0 -> { // Мои друзья
                        if (friendsList.isEmpty()) {
                            Text(
                                "У вас пока нет друзей",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(vertical = 16.dp).align(Alignment.CenterHorizontally)
                            )
                        } else {
                            LazyColumn(modifier = Modifier.heightIn(max = 240.dp)) {
                                items(friendsList) { (friendNick, avatar) ->
                                    var showRemoveDialog by remember { mutableStateOf(false) }
                                    
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            modifier = Modifier.weight(1f).clickable {
                                                onDismiss()
                                                onFriendClick(friendNick)
                                            },
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier.size(40.dp).background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                                                contentAlignment = Alignment.Center
                                            ) { AvatarImage(avatar = avatar, size = 36.dp) }
                                            Spacer(Modifier.width(12.dp))
                                            Text(friendNick, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                        }
                                        
                                        GlassIconButton(onClick = { showRemoveDialog = true }) {
                                            GlassIcon(Icons.Filled.Close, contentDescription = "Удалить", tint = MaterialTheme.colorScheme.error)
                                        }
                                    }
                                    
                                    if (showRemoveDialog) {
                                        AlertDialog(
                                            modifier = Modifier.dialogGlass(),
                                            shape = RoundedCornerShape(24.dp),
                                            containerColor = Color.Transparent,
                                            textContentColor = MaterialTheme.colorScheme.onSurface,                                            onDismissRequest = { showRemoveDialog = false },
                                            title = { Text("Удалить из друзей?") },
                                            text = { Text("Вы уверены, что хотите удалить $friendNick из списка друзей?") },
                                            confirmButton = {
                                                TextButton(onClick = {
                                                    val db = FirebaseDatabase.getInstance()
                                                    db.getReference("friends/$currentNickname/$friendNick").removeValue()
                                                    db.getReference("friends/$friendNick/$currentNickname").removeValue()
                                                    showRemoveDialog = false
                                                }) { Text("Удалить", color = MaterialTheme.colorScheme.error) }
                                            },
                                            dismissButton = {
                                                TextButton(onClick = { showRemoveDialog = false }) { Text("Отмена") }
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                    1 -> { // Поиск (Добавить)
                        OutlinedTextField(
                            colors = glassFieldColors(),
                            shape = RoundedCornerShape(20.dp),
                            value = friendIdInput,
                            onValueChange = { newValue ->
                                if (newValue.all { it.isDigit() } && newValue.length <= 4) {
                                    friendIdInput = newValue
                                    if (newValue.length < 4) statusMessage = null
                                }
                            },
                            label = { Text("ID друга (4 цифры)") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        if (isSearching) {
                            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                        } else if (searchResultNickname != null) {
                            GlassCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(24.dp))
                                    .clickable {
                                        val target = searchResultNickname!!
                                        FirebaseDatabase.getInstance().getReference("friend_requests/$target/$currentNickname").setValue(true)
                                            .addOnSuccessListener {
                                                // Отправляем пуш-уведомление пользователю
                                                // Игнорируем ошибку, используем стандартную аватарку,
                                                // так как внутри LaunchedEffect не всегда есть доступ к context
                                                val userAvatar = MALE_DEFAULT_AVATAR
                                                val notificationData = mapOf(
                                                    "action" to "FRIEND_REQUEST",
                                                    "sender" to currentNickname,
                                                    "message" to "Хочет добавить вас в друзья!",
                                                    "avatarId" to userAvatar
                                                )
                                                sendSmartNotification(context, target, notificationData)
                                                    
                                                statusMessage = "Запрос отправлен!"
                                                friendIdInput = ""
                                                searchResultNickname = null
                                            }
                                    },
                                tint = MaterialTheme.colorScheme.primary.copy(.12f)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier.size(40.dp).background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) { AvatarImage(avatar = searchResultAvatar ?: MALE_DEFAULT_AVATAR, size = 36.dp) }
                                        Spacer(Modifier.width(12.dp))
                                        Text(searchResultNickname!!, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                    }
                                    GlassIcon(Icons.Filled.PersonAdd, contentDescription = "Добавить", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                        
                        statusMessage?.let {
                            Text(it, color = if (it.contains("отправлен")) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp).align(Alignment.CenterHorizontally))
                        }
                    }
                    2 -> { // Запросы
                        if (incomingRequests.isEmpty()) {
                            Text("Нет новых запросов", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 16.dp).align(Alignment.CenterHorizontally))
                        } else {
                            LazyColumn(modifier = Modifier.heightIn(max = 200.dp)) {
                                items(incomingRequests) { sender ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(sender, fontWeight = FontWeight.Bold)
                                        Row {
                                            GlassIconButton(onClick = {
                                                val db = FirebaseDatabase.getInstance()
                                                db.getReference("friends/$currentNickname/$sender").setValue(true)
                                                db.getReference("friends/$sender/$currentNickname").setValue(true)
                                                db.getReference("friend_requests/$currentNickname/$sender").removeValue()
                                                
                                                // Уведомляем отправителя, что мы приняли его заявку
                                                val userAvatar = MALE_DEFAULT_AVATAR
                                                val notificationData = mapOf(
                                                    "action" to "FRIEND_ACCEPT",
                                                    "sender" to currentNickname,
                                                    "message" to "Принял вашу заявку в друзья!",
                                                    "avatarId" to userAvatar
                                                )
                                                sendSmartNotification(context, sender, notificationData)
                                            }) {
                                                GlassIcon(Icons.Filled.Check, contentDescription = "Принять", tint = MaterialTheme.colorScheme.tertiary)
                                            }
                                            GlassIconButton(onClick = {
                                                FirebaseDatabase.getInstance().getReference("friend_requests/$currentNickname/$sender").removeValue()
                                            }) {
                                                GlassIcon(Icons.Filled.Close, contentDescription = "Отклонить", tint = MaterialTheme.colorScheme.error)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                TextButton(onClick = onDismiss, modifier = Modifier.fillMaxWidth()) {
                    Text("Закрыть")
                }
            }
        }
    }
}

@Composable
fun SettingsSectionCard(
    icon: ImageVector,
    accent: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    GlassCard(
        tint = accent.copy(.035f),
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(46.dp).glass(16, accent), contentAlignment = Alignment.Center) {
                GlassIcon(icon, null, Modifier.size(26.dp), accent)
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    theme: AppTheme,
    onThemeChange: (AppTheme) -> Unit
) {
    val accents = appAccents()
    val dataAccent = when (theme) {
        AppTheme.BLUE -> Color(0xFF3769AE)
        AppTheme.OBSIDIAN, AppTheme.PINK -> Color(0xFFB33855)
    }
    val buttonShape = RoundedCornerShape(17.dp)
    var currentDestination by remember { mutableStateOf<String?>(null) } // null = main, "account", "notifications", "appearance", "data"
    
    BackHandler(enabled = currentDestination != null) {
        currentDestination = null
    }

    var showRenameDialog by remember { mutableStateOf(false) }
    var newNickname by remember { mutableStateOf("") }
    var renameError by remember { mutableStateOf<String?>(null) }
    var isRenaming by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val prefs = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
    var currentNickname by remember { mutableStateOf(prefs.getString(NICKNAME_KEY, "") ?: "") }
        
    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri ->
        if (uri != null) {
            context.contentResolver.openOutputStream(uri)?.use { createBackup(context, it) }
            Toast.makeText(context, context.getString(com.example.myapplication.R.string.msg_backup_saved), Toast.LENGTH_SHORT).show()
        }
    }
    
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            context.contentResolver.openInputStream(uri)?.use { restoreBackup(context, it) }
            Toast.makeText(context, context.getString(com.example.myapplication.R.string.msg_data_restored_toast), Toast.LENGTH_LONG).show()
        }
    }
    
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, bottom = 16.dp)
    ) {
        DeckHeading(stringResource(com.example.myapplication.R.string.title_settings), Modifier.padding(top = 6.dp, bottom = 14.dp))
        
        SettingsSectionCard(
            icon = Icons.Default.Person,
            accent = accents.profile,
            title = stringResource(com.example.myapplication.R.string.title_account),
            subtitle = if (currentNickname.isNotBlank()) stringResource(com.example.myapplication.R.string.subtitle_nickname, currentNickname) else stringResource(com.example.myapplication.R.string.subtitle_account),
            onClick = { currentDestination = "account" }
        )
        
        SettingsSectionCard(
            icon = Icons.Default.Notifications,
            accent = accents.reward,
            title = stringResource(com.example.myapplication.R.string.title_notifications),
            subtitle = stringResource(com.example.myapplication.R.string.subtitle_notifications),
            onClick = { currentDestination = "notifications" }
        )
        
        SettingsSectionCard(
            icon = Icons.Default.Palette,
            accent = accents.settings,
            title = stringResource(com.example.myapplication.R.string.title_appearance),
            subtitle = stringResource(com.example.myapplication.R.string.subtitle_appearance),
            onClick = { currentDestination = "appearance" }
        )
        
        SettingsSectionCard(
            icon = Icons.Default.Storage,
            accent = dataAccent,
            title = stringResource(com.example.myapplication.R.string.title_data),
            subtitle = stringResource(com.example.myapplication.R.string.subtitle_data),
            onClick = { currentDestination = "data" }
        )
    }

    if (currentDestination != null) {
        @OptIn(ExperimentalMaterial3Api::class)
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { currentDestination = null },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface.copy(.96f),
            dragHandle = null,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 0.dp, bottomEnd = 0.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = LocalConfiguration.current.screenHeightDp.dp * 0.94f)
                    .imePadding()
                    .deckPanel(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp), solid = true)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val (titleText, sectionAccent) = when (currentDestination) {
                        "account" -> stringResource(com.example.myapplication.R.string.title_account) to accents.profile
                        "notifications" -> stringResource(com.example.myapplication.R.string.title_notifications) to accents.reward
                        "appearance" -> stringResource(com.example.myapplication.R.string.title_appearance) to accents.settings
                        "data" -> stringResource(com.example.myapplication.R.string.title_data) to dataAccent
                        else -> stringResource(com.example.myapplication.R.string.title_settings) to MaterialTheme.colorScheme.primary
                    }
                    DeckHeading(titleText, Modifier.weight(1f), accent = sectionAccent)
                    GlassIconButton(shape = RoundedCornerShape(17.dp), onClick = { currentDestination = null }) {
                        GlassIcon(Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.label_back),
                            tint = MaterialTheme.colorScheme.primary)
                    }
                }

                when (currentDestination) {
                    "account" -> {
                        val currentEmail = prefs.getString("email", "") ?: ""
                        if (currentEmail.isNotBlank()) {
                            Text(text = stringResource(com.example.myapplication.R.string.label_email), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(text = currentEmail, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))
                        }
                        
                        Text(text = stringResource(com.example.myapplication.R.string.label_nickname), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (currentNickname.isNotBlank()) currentNickname else stringResource(com.example.myapplication.R.string.label_not_specified),
                                modifier = Modifier.weight(1f).padding(end = 8.dp),
                                fontWeight = FontWeight.Bold
                            )
                            GlassOutlinedButton(shape = buttonShape, onClick = {
                                newNickname = currentNickname
                                renameError = null
                                showRenameDialog = true
                            }) {
                                Text(stringResource(com.example.myapplication.R.string.label_change))
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        var showPasswordDialog by remember { mutableStateOf(false) }
                        GlassOutlinedButton(shape = buttonShape, onClick = { showPasswordDialog = true }, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(com.example.myapplication.R.string.label_change_password))
                        }
                        if (showPasswordDialog) {
                            AlertDialog(
                                modifier = Modifier.dialogGlass(),
                                shape = RoundedCornerShape(24.dp),
                                containerColor = Color.Transparent,
                                textContentColor = MaterialTheme.colorScheme.onSurface,                                onDismissRequest = { showPasswordDialog = false },
                                title = { Text(stringResource(com.example.myapplication.R.string.title_change_password)) },
                                text = { Text(stringResource(com.example.myapplication.R.string.msg_send_reset_link, currentEmail)) },
                                confirmButton = {
                                    GlassOutlinedButton(shape = buttonShape, onClick = {
                                        FirebaseAuth.getInstance().sendPasswordResetEmail(currentEmail)
                                            .addOnSuccessListener {
                                                Toast.makeText(context, context.getString(com.example.myapplication.R.string.msg_link_sent), Toast.LENGTH_SHORT).show()
                                            }
                                            .addOnFailureListener { e ->
                                                Toast.makeText(context, context.getString(com.example.myapplication.R.string.error_generic, e.message), Toast.LENGTH_SHORT).show()
                                            }
                                        showPasswordDialog = false
                                    }) { Text(stringResource(com.example.myapplication.R.string.label_send)) }
                                },
                                dismissButton = {
                                    GlassOutlinedButton(shape = buttonShape, onClick = { showPasswordDialog = false }) { Text(stringResource(com.example.myapplication.R.string.label_cancel)) }
                                }
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        val coroutineScope = rememberCoroutineScope()
                        val googleAuthManager = remember { GoogleAuthManager(context) }
                        GlassOutlinedButton(shape = buttonShape,
                            onClick = {
                                coroutineScope.launch {
                                    googleAuthManager.signOut(context)
                                    prefs.edit().clear().apply()
                                    context.getSharedPreferences(STUDY_PREFS, Context.MODE_PRIVATE).edit().clear().apply()
                                    context.getSharedPreferences("xp_prefs", Context.MODE_PRIVATE).edit().clear().apply()
                                    context.getSharedPreferences("xp_today_prefs", Context.MODE_PRIVATE).edit().clear().apply()
                                    Toast.makeText(context, context.getString(com.example.myapplication.R.string.msg_logged_out), Toast.LENGTH_SHORT).show()
                                    val intent = Intent(context, MainActivity::class.java).apply {
                                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                    }
                                    context.startActivity(intent)
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(stringResource(com.example.myapplication.R.string.label_logout))
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        
                        var isDeletingAccount by remember { mutableStateOf(false) }
                        var showDeleteConfirmDialog by remember { mutableStateOf(false) }
                        var showPasswordConfirmDialog by remember { mutableStateOf(false) }
                        var deletePasswordInput by remember { mutableStateOf("") }
                        var deletePasswordError by remember { mutableStateOf<String?>(null) }
                        var showPasswordVisibility by remember { mutableStateOf(false) }

                        GlassOutlinedButton(shape = buttonShape,
                            enabled = !isDeletingAccount,
                            onClick = { showDeleteConfirmDialog = true },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (isDeletingAccount) stringResource(com.example.myapplication.R.string.label_deleting) else stringResource(com.example.myapplication.R.string.label_delete_account), color = MaterialTheme.colorScheme.error)
                        }

                        if (showDeleteConfirmDialog) {
                            AlertDialog(
                                modifier = Modifier.dialogGlass(),
                                shape = RoundedCornerShape(24.dp),
                                containerColor = Color.Transparent,
                                textContentColor = MaterialTheme.colorScheme.onSurface,
                                onDismissRequest = { if (!isDeletingAccount) showDeleteConfirmDialog = false },
                                title = { Text(stringResource(com.example.myapplication.R.string.title_delete_account)) },
                                text = { Text(stringResource(com.example.myapplication.R.string.msg_delete_account_warning)) },
                                confirmButton = {
                                    GlassOutlinedButton(shape = buttonShape,
                                        enabled = !isDeletingAccount,
                                        onClick = {
                                            showDeleteConfirmDialog = false
                                            val user = FirebaseAuth.getInstance().currentUser
                                            val isGoogleUser = user?.providerData?.any { it.providerId == "google.com" } == true

                                            if (isGoogleUser) {
                                                isDeletingAccount = true
                                                coroutineScope.launch {
                                                    try {
                                                        val googleUserData = googleAuthManager.signIn(context)
                                                        if (googleUserData != null && user != null) {
                                                            val credential = GoogleAuthProvider.getCredential(googleUserData.idToken, null)
                                                            user.reauthenticate(credential).addOnCompleteListener { reauthTask ->
                                                                if (reauthTask.isSuccessful) {
                                                                    executeFullUserDeletion(context, currentNickname, user)
                                                                } else {
                                                                    isDeletingAccount = false
                                                                    Toast.makeText(context, context.getString(com.example.myapplication.R.string.error_google_auth, reauthTask.exception?.message), Toast.LENGTH_LONG).show()
                                                                }
                                                            }
                                                        } else {
                                                            isDeletingAccount = false
                                                        }
                                                    } catch (e: Exception) {
                                                        isDeletingAccount = false
                                                        if (e !is GetCredentialCancellationException) {
                                                            Toast.makeText(context, context.getString(com.example.myapplication.R.string.error_google_auth, e.message), Toast.LENGTH_SHORT).show()
                                                        }
                                                    }
                                                }
                                            } else {
                                                deletePasswordInput = ""
                                                deletePasswordError = null
                                                showPasswordConfirmDialog = true
                                            }
                                        }
                                    ) { Text(stringResource(com.example.myapplication.R.string.label_continue), color = MaterialTheme.colorScheme.error) }
                                },
                                dismissButton = {
                                    GlassOutlinedButton(shape = buttonShape, enabled = !isDeletingAccount, onClick = { showDeleteConfirmDialog = false }) { Text(stringResource(com.example.myapplication.R.string.label_cancel)) }
                                }
                            )
                        }

                        if (showPasswordConfirmDialog) {
                            AlertDialog(
                                modifier = Modifier.dialogGlass(),
                                shape = RoundedCornerShape(24.dp),
                                containerColor = Color.Transparent,
                                textContentColor = MaterialTheme.colorScheme.onSurface,
                                onDismissRequest = { if (!isDeletingAccount) showPasswordConfirmDialog = false },
                                title = { Text(stringResource(com.example.myapplication.R.string.title_password_confirmation)) },
                                text = {
                                    Column {
                                        Text(stringResource(com.example.myapplication.R.string.msg_enter_password_delete))
                                        OutlinedTextField(
                                            colors = glassFieldColors(),
                                            shape = RoundedCornerShape(20.dp),
                                            value = deletePasswordInput,
                                            onValueChange = { deletePasswordInput = it; deletePasswordError = null },
                                            label = { Text(stringResource(com.example.myapplication.R.string.label_current_password)) },
                                            singleLine = true,
                                            visualTransformation = if (showPasswordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
                                            trailingIcon = {
                                                GlassIconButton(shape = RoundedCornerShape(13.dp), onClick = { showPasswordVisibility = !showPasswordVisibility }) {
                                                    GlassIcon(
                                                        imageVector = if (showPasswordVisibility) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                                        contentDescription = if (showPasswordVisibility) stringResource(com.example.myapplication.R.string.label_hide_password) else stringResource(com.example.myapplication.R.string.label_show_password)
                                                    )
                                                }
                                            },
                                            modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                                        )
                                        deletePasswordError?.let {
                                            Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
                                        }
                                    }
                                },
                                confirmButton = {
                                    GlassOutlinedButton(shape = buttonShape,
                                        enabled = !isDeletingAccount && deletePasswordInput.isNotBlank(),
                                        onClick = {
                                            val user = FirebaseAuth.getInstance().currentUser
                                            val email = user?.email ?: prefs.getString("email", "") ?: ""
                                            if (user != null && email.isNotBlank()) {
                                                isDeletingAccount = true
                                                val credential = EmailAuthProvider.getCredential(email, deletePasswordInput)
                                                user.reauthenticate(credential).addOnCompleteListener { task ->
                                                    if (task.isSuccessful) {
                                                        showPasswordConfirmDialog = false
                                                        executeFullUserDeletion(context, currentNickname, user)
                                                    } else {
                                                        isDeletingAccount = false
                                                        deletePasswordError = context.getString(com.example.myapplication.R.string.error_wrong_password)
                                                    }
                                                }
                                            } else {
                                                showPasswordConfirmDialog = false
                                                executeFullUserDeletion(context, currentNickname, user)
                                            }
                                        }
                                    ) { Text(if (isDeletingAccount) stringResource(com.example.myapplication.R.string.label_deleting) else stringResource(com.example.myapplication.R.string.label_delete_account), color = MaterialTheme.colorScheme.error) }
                                },
                                dismissButton = {
                                    GlassOutlinedButton(shape = buttonShape, enabled = !isDeletingAccount, onClick = { showPasswordConfirmDialog = false }) { Text(stringResource(com.example.myapplication.R.string.label_cancel)) }
                                }
                            )
                        }
                    }
                    "notifications" -> {
                        var pushEnabled by remember { mutableStateOf(prefs.getBoolean("push_enabled", true)) }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 16.dp)) {
                                Text(stringResource(com.example.myapplication.R.string.title_message_notifications), fontWeight = FontWeight.Bold)
                                Text(stringResource(com.example.myapplication.R.string.subtitle_message_notifications), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Switch(
                                checked = pushEnabled,
                                onCheckedChange = { isChecked ->
                                    pushEnabled = isChecked
                                    prefs.edit().putBoolean("push_enabled", isChecked).apply()
                                    
                                    if (isChecked) {
                                        FirebaseMessaging.getInstance().token.addOnSuccessListener { token ->
                                            FirebaseDatabase.getInstance().getReference("users/$currentNickname/fcmToken").setValue(token)
                                        }
                                    } else {
                                        FirebaseDatabase.getInstance().getReference("users/$currentNickname/fcmToken").removeValue()
                                    }
                                }
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        var studyRemindersEnabled by remember { mutableStateOf(prefs.getBoolean("study_reminders_enabled", true)) }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 16.dp)) {
                                Text(stringResource(com.example.myapplication.R.string.title_study_reminders), fontWeight = FontWeight.Bold)
                                Text(stringResource(com.example.myapplication.R.string.subtitle_study_reminders), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Switch(
                                checked = studyRemindersEnabled,
                                onCheckedChange = { isChecked ->
                                    studyRemindersEnabled = isChecked
                                    prefs.edit().putBoolean("study_reminders_enabled", isChecked).apply()
                                    
                                    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
                                    val intent = Intent(context, StudyReminderReceiver::class.java)
                                    
                                    val pendingIntent14 = PendingIntent.getBroadcast(context, 14, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
                                    val pendingIntent20 = PendingIntent.getBroadcast(context, 20, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
                                    
                                    if (isChecked) {
                                        scheduleDailyAlarms(context)
                                    } else {
                                        alarmManager.cancel(pendingIntent14)
                                        alarmManager.cancel(pendingIntent20)
                                    }
                                }
                            )
                        }
                    }
                    "appearance" -> {
                        Text(stringResource(com.example.myapplication.R.string.title_color_theme), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 8.dp))
                        
                        ThemePicker(theme, onThemeChange)
                        Spacer(Modifier.height(20.dp))
                        Text(stringResource(R.string.settings_language), style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 8.dp))
                        val selectedLanguage = prefs.getString("app_language", null)
                            ?: context.resources.configuration.locales[0].language
                        DeckTabs(shape = buttonShape) {
                            listOf("ru" to R.string.language_russian, "en" to R.string.language_english)
                                .forEach { (code, label) ->
                                    DeckTab(selected = selectedLanguage == code,
                                        onClick = {
                                            prefs.edit().putString("app_language", code).apply()
                                            (context as? Activity)?.recreate()
                                        },
                                        shape = buttonShape
                                    ) { Text(stringResource(label)) }
                                }
                        }
                    }
                    "data" -> {
                        var cloudBackupStatus by remember { mutableStateOf<String?>(null) }
                        var isCloudWorking by remember { mutableStateOf(false) }
                        var backupFrequency by remember { mutableStateOf(prefs.getInt("backup_frequency", 0)) }
                        var pendingFrequencyToSet by remember { mutableStateOf<Int?>(null) }
                        
                        val coroutineScope = rememberCoroutineScope()
                        val driveBackupManager = remember { GoogleDriveBackupManager(context) }
                        val authLauncher = rememberLauncherForActivityResult(
                            contract = ActivityResultContracts.StartIntentSenderForResult()
                        ) { result ->
                            if (result.resultCode == Activity.RESULT_OK) {
                                pendingFrequencyToSet?.let { freq ->
                                    backupFrequency = freq
                                    prefs.edit().putInt("backup_frequency", freq).apply()
                                    CloudBackupWorker.schedule(context, freq)
                                    pendingFrequencyToSet = null
                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.msg_auth_success_freq_saved)
                                } ?: run {
                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.msg_auth_success_retry)
                                }
                            } else {
                                cloudBackupStatus = context.getString(com.example.myapplication.R.string.error_auth_or_cancel)
                                isCloudWorking = false
                                pendingFrequencyToSet = null
                            }
                        }

                        val performCloudBackup = {
                            coroutineScope.launch {
                                isCloudWorking = true
                                cloudBackupStatus = context.getString(com.example.myapplication.R.string.status_authorizing)
                                try {
                                    val token = driveBackupManager.getAccessToken()
                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.status_preparing_data)
                                    
                                    val zipBytes = withContext(Dispatchers.IO) {
                                        val outputStream = ByteArrayOutputStream()
                                        createBackup(context, outputStream)
                                        outputStream.toByteArray()
                                    }
                                    
                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.status_uploading_drive)
                                    val existingFile = driveBackupManager.findBackupFile(token, "catcards_backup.zip")
                                    driveBackupManager.uploadBackup(token, "catcards_backup.zip", zipBytes, existingFile?.first)
                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.status_upload_success)
                                } catch (e: GoogleDriveBackupManager.ResolutionRequiredException) {
                                    e.pendingIntent?.intentSender?.let { sender ->
                                        authLauncher.launch(IntentSenderRequest.Builder(sender).build())
                                    }
                                } catch (e: Exception) {
                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.error_generic, e.message)
                                } finally {
                                    isCloudWorking = false
                                }
                            }
                        }
                        
                        val performCloudRestore = {
                            coroutineScope.launch {
                                isCloudWorking = true
                                cloudBackupStatus = context.getString(com.example.myapplication.R.string.status_authorizing)
                                try {
                                    val token = driveBackupManager.getAccessToken()
                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.status_searching_backup)
                                    val existingFile = driveBackupManager.findBackupFile(token, "catcards_backup.zip")
                                    
                                    if (existingFile != null) {
                                        cloudBackupStatus = context.getString(com.example.myapplication.R.string.status_downloading_data)
                                        val zipBytes = driveBackupManager.downloadBackup(token, existingFile.first)
                                        
                                        withContext(Dispatchers.IO) {
                                            val inputStream = zipBytes.inputStream()
                                            restoreBackup(context, inputStream)
                                        }
                                        cloudBackupStatus = context.getString(com.example.myapplication.R.string.msg_data_restored_restart)
                                        Toast.makeText(context, context.getString(com.example.myapplication.R.string.msg_data_restored_toast), Toast.LENGTH_LONG).show()
                                    } else {
                                        cloudBackupStatus = context.getString(com.example.myapplication.R.string.error_backup_not_found)
                                    }
                                } catch (e: GoogleDriveBackupManager.ResolutionRequiredException) {
                                    e.pendingIntent?.intentSender?.let { sender ->
                                        authLauncher.launch(IntentSenderRequest.Builder(sender).build())
                                    }
                                } catch (e: Exception) {
                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.error_generic, e.message)
                                } finally {
                                    isCloudWorking = false
                                }
                            }
                        }

                        Text(stringResource(com.example.myapplication.R.string.title_local_backup), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 4.dp))
                        Text(
                            stringResource(com.example.myapplication.R.string.subtitle_local_backup),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            GlassButton(shape = buttonShape, onClick = {
                                val date = SimpleDateFormat("yyyyMMdd", Locale.US).format(Date())
                                exportLauncher.launch("catcards_backup_$date.zip")
                            }, modifier = Modifier.weight(1f)) {
                                Text(stringResource(com.example.myapplication.R.string.label_export))
                            }
                            GlassOutlinedButton(shape = buttonShape, onClick = { importLauncher.launch("application/zip") }, modifier = Modifier.weight(1f)) {
                                Text(stringResource(com.example.myapplication.R.string.label_import))
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Text(stringResource(com.example.myapplication.R.string.title_cloud_backup), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 4.dp))
                        Text(
                            stringResource(com.example.myapplication.R.string.subtitle_cloud_backup),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        
                        DeckTabs(Modifier.padding(bottom = 16.dp), shape = buttonShape) {
                            val options = listOf(
                                0 to stringResource(com.example.myapplication.R.string.label_off),
                                3 to stringResource(com.example.myapplication.R.string.label_3_days),
                                7 to stringResource(com.example.myapplication.R.string.label_1_week),
                                30 to stringResource(com.example.myapplication.R.string.label_1_month)
                            )
                            options.forEach { (days, label) ->
                                DeckTab(
                                    shape = RoundedCornerShape(13.dp),
                                    selected = backupFrequency == days,
                                    onClick = {
                                        if (days > 0) {
                                            coroutineScope.launch {
                                                try {
                                                    driveBackupManager.getAccessToken() // Trigger auth check
                                                    backupFrequency = days
                                                    prefs.edit().putInt("backup_frequency", days).apply()
                                                    CloudBackupWorker.schedule(context, days)
                                                } catch (e: GoogleDriveBackupManager.ResolutionRequiredException) {
                                                    pendingFrequencyToSet = days
                                                    e.pendingIntent?.intentSender?.let { sender ->
                                                        authLauncher.launch(IntentSenderRequest.Builder(sender).build())
                                                    }
                                                } catch (e: Exception) {
                                                    cloudBackupStatus = context.getString(com.example.myapplication.R.string.error_auth_generic, e.message)
                                                }
                                            }
                                        } else {
                                            backupFrequency = 0
                                            prefs.edit().putInt("backup_frequency", 0).apply()
                                            CloudBackupWorker.schedule(context, 0)
                                        }
                                    },
                                ) { Text(label, fontSize = 12.sp) }
                            }
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            GlassButton(shape = buttonShape, onClick = { performCloudBackup() }, modifier = Modifier.weight(1f), enabled = !isCloudWorking) {
                                Text(stringResource(com.example.myapplication.R.string.label_to_cloud))
                            }
                            GlassOutlinedButton(shape = buttonShape, onClick = { performCloudRestore() }, modifier = Modifier.weight(1f), enabled = !isCloudWorking) {
                                Text(stringResource(com.example.myapplication.R.string.label_from_cloud))
                            }
                        }
                        
                        if (isCloudWorking) {
                            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 16.dp))
                        }
                        
                        cloudBackupStatus?.let {
                            Text(
                                text = it,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (it.contains("Ошибка")) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(top = 16.dp).align(Alignment.CenterHorizontally),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
    
    if (showRenameDialog) {
        AlertDialog(
            modifier = Modifier.dialogGlass(),
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.Transparent,
            textContentColor = MaterialTheme.colorScheme.onSurface,            onDismissRequest = { if (!isRenaming) showRenameDialog = false },
            title = { Text(stringResource(com.example.myapplication.R.string.title_change_nickname)) },
            text = {
                Column {
                    OutlinedTextField(
                        colors = glassFieldColors(),
                        shape = RoundedCornerShape(20.dp),
                        value = newNickname,
                        onValueChange = { newValue ->
                            if (newValue.all { it in 'a'..'z' || it in 'A'..'Z' || it in '0'..'9' || it == '_' }) {
                                newNickname = newValue
                                renameError = null
                            }
                        },
                        label = { Text(stringResource(com.example.myapplication.R.string.label_new_nickname)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        stringResource(com.example.myapplication.R.string.msg_nickname_rules),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    renameError?.let {
                        Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            },
            confirmButton = {
                GlassOutlinedButton(shape = buttonShape, enabled = !isRenaming && newNickname.isNotBlank() && newNickname != currentNickname, onClick = {
                    isRenaming = true
                    val db = FirebaseDatabase.getInstance()
                    
                    db.getReference("users/$newNickname").addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(snapshot: DataSnapshot) {
                            if (snapshot.exists()) {
                                renameError = context.getString(com.example.myapplication.R.string.error_nickname_taken)
                                isRenaming = false
                            } else {
                                db.getReference("users/$currentNickname").addListenerForSingleValueEvent(object : ValueEventListener {
                                    override fun onDataChange(oldDataSnapshot: DataSnapshot) {
                                        val data = oldDataSnapshot.value
                                        db.getReference("users/$newNickname").setValue(data).addOnCompleteListener { task ->
                                            if (task.isSuccessful) {
                                                db.getReference("users/$currentNickname").removeValue()
                                                prefs.edit().putString(NICKNAME_KEY, newNickname).apply()
                                                currentNickname = newNickname
                                                showRenameDialog = false
                                                isRenaming = false
                                                Toast.makeText(context, context.getString(com.example.myapplication.R.string.msg_nickname_changed), Toast.LENGTH_SHORT).show()
                                            } else {
                                                renameError = context.getString(com.example.myapplication.R.string.error_save_nickname)
                                                isRenaming = false
                                            }
                                        }
                                    }
                                    override fun onCancelled(error: DatabaseError) {
                                        renameError = context.getString(com.example.myapplication.R.string.error_database, error.message)
                                        isRenaming = false
                                    }
                                })
                            }
                        }
                        override fun onCancelled(error: DatabaseError) {
                            renameError = context.getString(com.example.myapplication.R.string.error_database, error.message)
                            isRenaming = false
                        }
                    })
                }) { Text(if (isRenaming) stringResource(com.example.myapplication.R.string.status_saving) else stringResource(com.example.myapplication.R.string.label_save)) }
            },
            dismissButton = {
                GlassOutlinedButton(shape = buttonShape, enabled = !isRenaming, onClick = { showRenameDialog = false }) { Text(stringResource(com.example.myapplication.R.string.label_cancel)) }
            }
        )
    }
}

data class ChatMessage(val text: String, val isFromMe: Boolean, val timestamp: Long = System.currentTimeMillis()) : Serializable

fun formatMessageTime(timestamp: Long): String {
    return SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(timestamp))
}

fun saveChatHistory(context: Context, partner: String, messages: List<ChatMessage>) {
    try {
        val file = File(context.filesDir, "chat_${partner}.dat")
        ObjectOutputStream(file.outputStream()).use { it.writeObject(messages.toList()) }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

@Suppress("UNCHECKED_CAST")
fun loadChatHistory(context: Context, partner: String): List<ChatMessage> {
    return try {
        val file = File(context.filesDir, "chat_${partner}.dat")
        if (file.exists()) {
            ObjectInputStream(file.inputStream()).use { it.readObject() as? List<ChatMessage> } ?: emptyList()
        } else {
            emptyList()
        }
    } catch (e: Exception) {
        e.printStackTrace()
        emptyList()
    }
}

@Composable
fun ChatDetailScreen(
    recipient: String,
    initialAvatar: String? = null,
    onBack: () -> Unit,
    onViewProfile: () -> Unit,
    blocks: MutableList<FlashcardBlock>
) {
    BackHandler(enabled = true) {
        onBack()
    }

    var messageText by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<ChatMessage>() }
    val context = LocalContext.current
    val currentNickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        .getString(NICKNAME_KEY, null)
        
    var recipientAvatar by remember(recipient) { mutableStateOf(initialAvatar) }
    var recipientOnline by remember(recipient) { mutableStateOf(false) }
    var recipientLastSeen by remember(recipient) { mutableStateOf<Long?>(null) }

    DisposableEffect(recipient) {
        val userRef = FirebaseDatabase.getInstance().getReference("users/$recipient")
        val onlineRef = userRef.child("is_online")
        val lastSeenRef = userRef.child("last_seen")
        val onlineListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                recipientOnline = snapshot.getValue(Boolean::class.java) == true
            }
            override fun onCancelled(error: DatabaseError) = Unit
        }
        val lastSeenListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                recipientLastSeen = (snapshot.value as? Number)?.toLong()
            }
            override fun onCancelled(error: DatabaseError) = Unit
        }
        onlineRef.addValueEventListener(onlineListener)
        lastSeenRef.addValueEventListener(lastSeenListener)
        onDispose {
            onlineRef.removeEventListener(onlineListener)
            lastSeenRef.removeEventListener(lastSeenListener)
        }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, recipient, currentNickname) {
        var chatRef: DatabaseReference? = null
        if (!currentNickname.isNullOrBlank()) {
            chatRef = FirebaseDatabase.getInstance().getReference("users/$currentNickname/active_chat_with")
        }

        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME || event == Lifecycle.Event.ON_START) {
                chatRef?.setValue(recipient)
                chatRef?.onDisconnect()?.setValue("")
            } else if (event == Lifecycle.Event.ON_PAUSE || event == Lifecycle.Event.ON_STOP) {
                chatRef?.setValue("")
            }
        }
        
        lifecycleOwner.lifecycle.addObserver(observer)
        
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            chatRef?.setValue("")
        }
    }

    DisposableEffect(recipient) {
        val avatarRef = FirebaseDatabase.getInstance().getReference("users/$recipient/avatar")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                recipientAvatar = snapshot.getValue(String::class.java) ?: MALE_DEFAULT_AVATAR
            }
            override fun onCancelled(error: DatabaseError) = Unit
        }
        avatarRef.addValueEventListener(listener)
        onDispose { avatarRef.removeEventListener(listener) }
    }

    // Загрузка локальной истории и прослушивание новых входящих сообщений
    DisposableEffect(recipient, currentNickname) {
        messages.clear()
        messages.addAll(loadChatHistory(context, recipient))
        
        var listener: ChildEventListener? = null
        var inboxRef: DatabaseReference? = null
        
        if (currentNickname != null) {
            inboxRef = FirebaseDatabase.getInstance().getReference("chat_inbox/$currentNickname/$recipient")
            listener = object : ChildEventListener {
                override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
                    val text = snapshot.child("text").getValue(String::class.java)
                    val ts = snapshot.child("timestamp").getValue(Long::class.java) ?: System.currentTimeMillis()
                    if (text != null) {
                        messages.add(ChatMessage(text, isFromMe = false, timestamp = ts))
                        saveChatHistory(context, recipient, messages)
                        snapshot.ref.removeValue() // Удаляем из облака после получения
                    }
                }
                override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {}
                override fun onChildRemoved(snapshot: DataSnapshot) {}
                override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}
                override fun onCancelled(error: DatabaseError) {}
            }
            inboxRef.addChildEventListener(listener)
        }
        
        onDispose {
            if (inboxRef != null && listener != null) {
                inboxRef.removeEventListener(listener)
            }
        }
    }

    Column(Modifier.fillMaxSize().imePadding()) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            GlassIconButton(onClick = onBack, shape = RoundedCornerShape(17.dp)) {
                GlassIcon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.label_back),
                    tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.width(8.dp))
            Row(
                modifier = Modifier.weight(1f).clickable { onViewProfile() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (recipientAvatar != null) AvatarImage(avatar = recipientAvatar!!, size = 36.dp)
                    else Icon(Icons.Default.Person, null, Modifier.size(22.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(recipient, maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    PresenceText(PresenceInfo(recipientOnline, recipientLastSeen))
                }
            }
        }
        
        val outgoingTint = when (LocalAppTheme.current) {
            AppTheme.BLUE -> Color(0xFF428DFF)
            AppTheme.OBSIDIAN -> Color(0xFFFF509F)
            AppTheme.PINK -> AppTheme.PINK.glow
        }.copy(alpha = .26f)
        LazyColumn(
            Modifier.weight(1f).fillMaxWidth().padding(horizontal = 16.dp),
            reverseLayout = true
        ) {
            items(messages.reversed()) { msg ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    horizontalArrangement = if (msg.isFromMe) Arrangement.End else Arrangement.Start,
                    verticalAlignment = Alignment.Bottom
                ) {
                    val messageShape = RoundedCornerShape(
                        topStart = 20.dp, topEnd = 20.dp,
                        bottomStart = if (msg.isFromMe) 20.dp else 5.dp,
                        bottomEnd = if (msg.isFromMe) 5.dp else 20.dp
                    )
                    if (msg.text.startsWith("DECK:::")) {
                        val parts = msg.text.split(":::")
                        val defaultDeckName = stringResource(R.string.chat_deck)
                        val deckName = parts.getOrNull(1) ?: defaultDeckName
                        val cardCount = parts.getOrNull(2) ?: "0"
                        var isDownloading by remember { mutableStateOf(false) }

                        GlassCard(
                            tint = if (msg.isFromMe) outgoingTint else Color.Transparent,
                            shape = messageShape,
                            modifier = Modifier.widthIn(max = 280.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    GlassIcon(Icons.Default.ViewCarousel, null, Modifier.size(28.dp), MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.width(8.dp))
                                    Column {
                                        Text(text = stringResource(R.string.chat_deck_name_template, deckName), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                        Text(text = stringResource(R.string.chat_card_count_template, cardCount), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                
                                val isAlreadyDownloaded = blocks.any { it.name.equals(deckName, ignoreCase = true) }

                                if (!msg.isFromMe && !isAlreadyDownloaded) {
                                    Spacer(Modifier.height(8.dp))
                                    GlassButton(
                                        onClick = {
                                            isDownloading = true
                                            downloadSpecificSharedDeck(
                                                context = context,
                                                deckName = deckName,
                                                blocks = blocks,
                                                onSuccess = { name ->
                                                    isDownloading = false
                                                    Toast.makeText(context, context.getString(R.string.chat_deck_added_template, name), Toast.LENGTH_SHORT).show()
                                                },
                                                onFailure = { err ->
                                                    isDownloading = false
                                                    Toast.makeText(context, err, Toast.LENGTH_SHORT).show()
                                                }
                                            )
                                        },
                                        enabled = !isDownloading,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        if (isDownloading) {
                                            CircularProgressIndicator(modifier = Modifier.size(16.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
                                        } else {
                                            Text(stringResource(R.string.chat_download), fontSize = 12.sp)
                                        }
                                    }
                                }

                                Text(
                                    text = formatMessageTime(msg.timestamp),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 10.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.align(Alignment.End).padding(top = 4.dp)
                                )
                            }
                        }
                    } else {
                        GlassCard(
                            tint = if (msg.isFromMe) outgoingTint else Color.Transparent,
                            shape = messageShape
                        ) {
                            Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                                Text(msg.text)
                                Text(
                                    text = formatMessageTime(msg.timestamp),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 10.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.align(Alignment.End).padding(top = 2.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
        
        var showSendDeckDialog by remember { mutableStateOf(false) }

        Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp)) {
            BoxWithConstraints(Modifier.fillMaxWidth()) {
                val compact = maxWidth.value / androidx.compose.ui.platform.LocalDensity.current.fontScale < 320f
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(
                        colors = glassFieldColors(),
                        shape = RoundedCornerShape(20.dp),
                        value = messageText,
                        onValueChange = { if (it.length <= 500) messageText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = {
                            Text(stringResource(R.string.chat_message_placeholder), maxLines = 1,
                                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                        },
                        maxLines = 4
                    )
                    if (compact) {
                        GlassIconButton(onClick = { showSendDeckDialog = true }) {
                            GlassIcon(Icons.Default.ViewCarousel, stringResource(R.string.chat_deck), tint = MaterialTheme.colorScheme.primary)
                        }
                    } else {
                        GlassOutlinedButton(onClick = { showSendDeckDialog = true }) {
                            Text(stringResource(R.string.chat_deck), maxLines = 1, fontSize = 12.sp)
                        }
                    }
                    GlassButton(
                        onClick = {
                            if (messageText.isNotBlank() && currentNickname != null) {
                                // 1. Сохраняем локально у себя
                                messages.add(ChatMessage(messageText, isFromMe = true))
                                saveChatHistory(context, recipient, messages)

                                // 2. Отправляем собеседнику в его облачный "почтовый ящик"
                                val newMessage = mapOf(
                                    "text" to messageText,
                                    "timestamp" to System.currentTimeMillis()
                                )
                                FirebaseDatabase.getInstance().getReference("chat_inbox/$recipient/$currentNickname")
                                    .push().setValue(newMessage)

                                // Также отправляем как уведомление (существующая логика),
                                // но добавим имя отправителя, чтобы было понятно от кого
                                val userAvatar = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE).getString("user_avatar", MALE_DEFAULT_AVATAR) ?: MALE_DEFAULT_AVATAR
                                val notificationData = mapOf(
                                    "action" to "CHAT_MESSAGE",
                                    "sender" to currentNickname,
                                    "message" to messageText,
                                    "avatarId" to userAvatar
                                )
                                sendSmartNotification(context, recipient, notificationData)

                                messageText = ""
                            }
                        },
                        enabled = messageText.isNotBlank(),
                        modifier = Modifier.width(56.dp)
                    ) {
                        GlassIcon(Icons.AutoMirrored.Filled.Send, stringResource(R.string.chat_send))
                    }
                }
            }
            Text("${messageText.length}/500", Modifier.padding(start = 16.dp, top = 2.dp),
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        if (showSendDeckDialog) {
            SendDeckDialog(
                targetUserNickname = recipient,
                onDismiss = { showSendDeckDialog = false }
            )
        }
    }
}

@Composable
fun ChatScreen(
    blocks: MutableList<FlashcardBlock>,
    directChatToOpen: String?,
    onDirectChatHandled: () -> Unit,
    onChatDetailOpen: (Boolean) -> Unit = {}
) {
    var users by remember { mutableStateOf<Map<String, UserActivity>>(emptyMap()) }
    var conversationAvatars by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    var showNewChat by remember { mutableStateOf(false) }
    var historyTimes by remember { mutableStateOf<Map<String, Long>>(emptyMap()) }
    var friendsLoading by remember { mutableStateOf(true) }
    var usersError by remember { mutableStateOf<String?>(null) }
    var selectedChatUser by remember { mutableStateOf<String?>(directChatToOpen) }
    var selectedChatAvatar by remember { mutableStateOf<String?>(null) }
    var profileToView by remember { mutableStateOf<String?>(null) }
    var inboxSnapshot by remember { mutableStateOf<DataSnapshot?>(null) }
    
    // Если пришел запрос на прямое открытие, обрабатываем его
    LaunchedEffect(directChatToOpen) {
        if (directChatToOpen != null) {
            selectedChatUser = directChatToOpen
            selectedChatAvatar = users[directChatToOpen]?.avatar
            onDirectChatHandled()
        }
    }
    
    BackHandler(enabled = profileToView != null) {
        profileToView = null
    }

    BackHandler(enabled = profileToView == null && selectedChatUser != null) {
        selectedChatUser = null
        onChatDetailOpen(false)
    }
    
    val context = LocalContext.current
    val currentNickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        .getString(NICKNAME_KEY, null)
        
    DisposableEffect(currentNickname) {
        var inboxRef: DatabaseReference? = null
        var listener: ValueEventListener? = null
        if (!currentNickname.isNullOrBlank()) {
            inboxRef = FirebaseDatabase.getInstance().getReference("chat_inbox/$currentNickname")
            listener = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    inboxSnapshot = snapshot
                }
                override fun onCancelled(error: DatabaseError) { usersError = error.message }
            }
            inboxRef.addValueEventListener(listener!!)
        }
        onDispose {
            if (inboxRef != null && listener != null) {
                inboxRef!!.removeEventListener(listener!!)
            }
        }
    }
        
    DisposableEffect(currentNickname) {
        var active = true
        usersError = null
        val db = FirebaseDatabase.getInstance()
        
        // Сначала получаем список друзей
        val friendsRef = db.getReference("friends/$currentNickname")
        val friendsListener = object : ValueEventListener {
            override fun onDataChange(friendsSnapshot: DataSnapshot) {
                val friendIds = friendsSnapshot.children.mapNotNull { it.key }
                if (friendIds.isEmpty()) {
                    users = emptyMap()
                    friendsLoading = false
                    return
                }
                
                // Затем загружаем информацию только о друзьях
                db.getReference("users").addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(usersSnapshot: DataSnapshot) {
                        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                        val loadedUsers = mutableMapOf<String, UserActivity>()
                        for (friendId in friendIds) {
                            val userSnap = usersSnapshot.child(friendId)
                            if (userSnap.exists()) {
                                val lastActive = userSnap.child("last_active_date").value as? String
                                val isToday = lastActive == today
                                val avatar = userSnap.child("avatar").getValue(String::class.java)
                                    ?: defaultAvatarForGender(userSnap.child("gender").getValue(String::class.java).orEmpty())
                                loadedUsers[friendId] = UserActivity(
                                    if (isToday) (userSnap.child("learned_today").value as? Number)?.toLong().orZero() else 0L,
                                    if (isToday) (userSnap.child("wrong_today").value as? Number)?.toLong().orZero() else 0L,
                                    avatar
                                )
                            }
                        }
                        if (active) {
                            users = loadedUsers
                            friendsLoading = false
                        }
                    }

                    override fun onCancelled(error: DatabaseError) {
                        if (active) {
                            usersError = error.message
                            friendsLoading = false
                        }
                    }
                })
            }
            override fun onCancelled(error: DatabaseError) {
                usersError = error.message
                friendsLoading = false
            }
        }
        if (!currentNickname.isNullOrBlank()) {
            friendsRef.addValueEventListener(friendsListener)
        } else friendsLoading = false
        onDispose {
            active = false
            friendsRef.removeEventListener(friendsListener)
        }
    }

    LaunchedEffect(currentNickname, selectedChatUser, inboxSnapshot) {
        if (selectedChatUser == null) {
            historyTimes = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                context.filesDir.listFiles().orEmpty()
                    .filter { it.name.startsWith("chat_") && it.name.endsWith(".dat") }
                    .mapNotNull { file ->
                        val partner = file.name.removePrefix("chat_").removeSuffix(".dat")
                        loadChatHistory(context, partner).maxOfOrNull { it.timestamp }?.let { partner to it }
                    }.toMap()
            }
        }
    }
    val inboxTimes = inboxSnapshot?.children?.mapNotNull { node ->
        val partner = node.key ?: return@mapNotNull null
        node.children.mapNotNull { it.child("timestamp").getValue(Long::class.java) }
            .maxOrNull()?.let { partner to it }
    }?.toMap().orEmpty()
    val conversations = (historyTimes.keys + inboxTimes.keys).sortedByDescending {
        maxOf(historyTimes[it] ?: 0L, inboxTimes[it] ?: 0L)
    }
    DisposableEffect(conversations) {
        val refs = conversations.map { user ->
            val ref = FirebaseDatabase.getInstance().getReference("users/$user/avatar")
            val listener = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val avatar = snapshot.getValue(String::class.java) ?: MALE_DEFAULT_AVATAR
                    conversationAvatars = conversationAvatars + (user to avatar)
                }
                override fun onCancelled(error: DatabaseError) = Unit
            }
            ref.addValueEventListener(listener)
            ref to listener
        }
        onDispose { refs.forEach { (ref, listener) -> ref.removeEventListener(listener) } }
    }

    if (showNewChat) {
        Dialog(onDismissRequest = { showNewChat = false }) {
            GlassCard(modifier = Modifier.fillMaxWidth(), solid = true) {
                Column(Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        DeckHeading(stringResource(R.string.chat_new_chat), Modifier.weight(1f))
                        GlassIconButton(onClick = { showNewChat = false }, shape = RoundedCornerShape(13.dp)) {
                            GlassIcon(Icons.Default.Close, stringResource(R.string.label_close))
                        }
                    }
                    Text(stringResource(R.string.chat_choose_friend), color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 12.dp))
                    when {
                        friendsLoading -> CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
                        usersError != null -> Text(usersError.orEmpty(), color = MaterialTheme.colorScheme.error)
                        users.isEmpty() -> Text(stringResource(R.string.chat_no_friends_add_profile),
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                        else -> LazyColumn(Modifier.weight(1f, fill = false).heightIn(max = 360.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(users.toList().sortedBy { it.first.lowercase() }, key = { it.first }) { (name, activity) ->
                                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(17.dp))
                                    .clickable {
                                        showNewChat = false
                                        selectedChatUser = name
                                        selectedChatAvatar = activity.avatar
                                        onChatDetailOpen(true)
                                    }.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                    AvatarImage(activity.avatar, size = 40.dp)
                                    Spacer(Modifier.width(12.dp))
                                    Text(name, Modifier.weight(1f), fontWeight = FontWeight.Bold)
                                    GlassIcon(Icons.Default.ChatBubble, null,
                                        tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (profileToView != null) {
        GuestProfileScreen(
            userNickname = profileToView!!,
            onBack = { profileToView = null },
            onMessageClick = { avatar ->
                selectedChatUser = profileToView
                selectedChatAvatar = avatar
                profileToView = null
                onChatDetailOpen(true)
            }
        )
    } else if (selectedChatUser != null) {
        ChatDetailScreen(
            recipient = selectedChatUser!!,
            initialAvatar = selectedChatAvatar ?: users[selectedChatUser!!]?.avatar
                ?: conversationAvatars[selectedChatUser!!],
            onBack = {
                selectedChatUser = null
                onChatDetailOpen(false)
            },
            onViewProfile = { profileToView = selectedChatUser },
            blocks = blocks
        )
    } else {
        Column(Modifier.fillMaxSize().padding(start = 20.dp, end = 20.dp, bottom = 16.dp)) {
            Row(Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 14.dp),
                verticalAlignment = Alignment.CenterVertically) {
                DeckHeading(stringResource(R.string.chat_title), Modifier.weight(1f))
                GlassIconButton(onClick = { showNewChat = true }, shape = RoundedCornerShape(17.dp)) {
                    GlassIcon(Icons.Default.Add, stringResource(R.string.chat_start_chat), tint = MaterialTheme.colorScheme.primary)
                }
            }
            
            usersError?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            
            
            if (conversations.isEmpty()) {
                Text(
                    stringResource(R.string.chat_no_conversations_yet),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(32.dp)
                )
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(conversations, key = { it }) { user ->
                        val activity = users[user]
                        val chatAvatar = activity?.avatar ?: conversationAvatars[user]
                        val friendInbox = inboxSnapshot?.child(user)
                        val unreadCount = friendInbox?.childrenCount?.toInt() ?: 0

                        val unreadLastTs = friendInbox?.children?.mapNotNull { it.child("timestamp").getValue(Long::class.java) }?.maxOrNull()
                        val localLastTs = historyTimes[user]
                        val displayTime = listOfNotNull(unreadLastTs, localLastTs).maxOrNull()

                        GlassCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .clickable {
                                    selectedChatUser = user
                                    selectedChatAvatar = chatAvatar
                                    onChatDetailOpen(true)
                                }
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Box(
                                        modifier = Modifier
                                            .size(44.dp)
                                            .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (chatAvatar != null) AvatarImage(avatar = chatAvatar, size = 40.dp)
                                        else Icon(Icons.Default.Person, null, Modifier.size(24.dp),
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Spacer(Modifier.width(14.dp))
                                    Text(user, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                }
                                
                                Column(horizontalAlignment = Alignment.End) {
                                    if (displayTime != null && displayTime > 0) {
                                        Text(
                                            text = formatMessageTime(displayTime),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(bottom = 4.dp)
                                        )
                                    }
                                    if (unreadCount > 0) {
                                        Box(
                                            modifier = Modifier
                                                .background(MaterialTheme.colorScheme.primary, CircleShape)
                                                .padding(horizontal = 8.dp, vertical = 2.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = unreadCount.toString(),
                                                color = MaterialTheme.colorScheme.onPrimary,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun Long?.orZero(): Long = this ?: 0L

@Composable
fun ComboAnimationOverlay(amount: Int, onDismiss: () -> Unit) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(amount) {
        visible = true
        delay(1500)
        visible = false
        delay(300) // wait for exit animation
        onDismiss()
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(300)) + slideInVertically(initialOffsetY = { -it }),
        exit = fadeOut(tween(300)) + slideOutVertically(targetOffsetY = { -it }),
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            contentAlignment = Alignment.TopCenter,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 24.dp)
        ) {
            Text(
                text = "+$amount XP",
                color = Color(0xFFFFB300),
                style = MaterialTheme.typography.headlineMedium, // Сделали текст поменьше
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
                // Убрали shadowElevation, чтобы точно не было никаких артефактов "фона"
            )
        }
    }
}

@Composable
fun FlashcardApp(
    theme: AppTheme,
    onThemeChange: (AppTheme) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val blocks = remember {
        val savedBlocks = loadBlocksFromStorage(context)
        if (savedBlocks != null) {
            mutableStateListOf(*savedBlocks.toTypedArray())
        } else {
            val initial = emptyList<FlashcardBlock>()
            saveBlocksToStorage(context, initial)
            mutableStateListOf(*initial.toTypedArray())
        }
    }

    var activeSession by rememberSaveable { mutableStateOf<StudySession?>(null) }
    var pausedSession by rememberSaveable { mutableStateOf<StudySession?>(null) }
    var blockForDialog by rememberSaveable { mutableStateOf<FlashcardBlock?>(null) }
    var isReverseMode by rememberSaveable { mutableStateOf(true) }
    var downloadingReceivedDecks by remember { mutableStateOf(false) }
    var currentTab by rememberSaveable { mutableStateOf(MainTab.DECKS) }
    var comboBonusToAnimate by remember { mutableStateOf<Int?>(null) }
    var hasUnreadChatMessages by remember { mutableStateOf(false) }
    var activeInAppBanner by remember { mutableStateOf<InAppBannerData?>(null) }
    var directChatToOpen by remember { mutableStateOf<String?>(null) }
    
    val xpPrefs = context.getSharedPreferences("xp_prefs", Context.MODE_PRIVATE)
    var currentSessionXp by remember { mutableStateOf(xpPrefs.getInt("total_xp", 0)) }

    // После переустановки восстанавливаем колоды из базы по авторизованному аккаунту.
    LaunchedEffect(Unit) {
        XpSystem.syncStreak(context)
        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (!uid.isNullOrBlank()) {
            FirebaseDatabase.getInstance().getReference("users/$uid/flashcards")
                .addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        val cloudBlocks = snapshot.children.mapNotNull { blockSnapshot ->
                            val name = blockSnapshot.child("name").getValue(String::class.java) ?: return@mapNotNull null
                            val cards = blockSnapshot.child("cards").children.mapNotNull { cardSnapshot ->
                                val front = cardSnapshot.child("front").getValue(String::class.java) ?: return@mapNotNull null
                                val back = cardSnapshot.child("back").getValue(String::class.java) ?: return@mapNotNull null
                                Flashcard(front, back, cardSnapshot.child("isKnown").getValue(Boolean::class.java))
                            }
                            FlashcardBlock(name, cards)
                        }
                        if (cloudBlocks.isNotEmpty() || snapshot.exists()) {
                            blocks.clear()
                            blocks.addAll(cloudBlocks)
                            saveBlocksToStorage(context, blocks, syncCloud = false)
                        } else if (blocks.isNotEmpty()) {
                            saveBlocksToStorage(context, blocks)
                        }
                    }
                    override fun onCancelled(error: DatabaseError) = Unit
                })
        }
    }

    DisposableEffect(Unit) {
        val connectionRef = FirebaseDatabase.getInstance().getReference(".info/connected")
        val connectionListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.getValue(Boolean::class.java) == true) {
                    val nickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
                        .getString(NICKNAME_KEY, null)
                    if (!nickname.isNullOrBlank()) StreakPawRewards.sync(context, nickname)
                }
            }
            override fun onCancelled(error: DatabaseError) = Unit
        }
        connectionRef.addValueEventListener(connectionListener)
        onDispose { connectionRef.removeEventListener(connectionListener) }
    }
    
    // Слушатель уведомлений от разработчика
    val nickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE).getString(NICKNAME_KEY, null)
    LaunchedEffect(nickname) {
        if (!nickname.isNullOrBlank()) {
            FirebaseMessaging.getInstance().token
                .addOnSuccessListener { token: String ->
                    FirebaseDatabase.getInstance()
                        .getReference("users/$nickname/fcmToken")
                        .setValue(token)
                        .addOnFailureListener { error ->
                            Log.e("FCM", "Не удалось сохранить FCM-токен", error)
                        }
                }
                .addOnFailureListener { error ->
                    Log.e("FCM", "Не удалось получить FCM-токен", error)
                }
        }
    }
    DisposableEffect(nickname) {
        var decksRef: com.google.firebase.database.DatabaseReference? = null
        var listener: ValueEventListener? = null
        if (!nickname.isNullOrBlank()) {
            decksRef = FirebaseDatabase.getInstance()
                .getReference("users/$nickname/available_decks_count")
            listener = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val availableCloudDecks = snapshot.getValue(Long::class.java)?.toInt()?.coerceAtLeast(0) ?: 0
                    if (availableCloudDecks > 0 && !downloadingReceivedDecks) {
                        downloadingReceivedDecks = true
                        downloadSharedDecks(context, blocks) { downloadingReceivedDecks = false }
                    }
                }

                override fun onCancelled(error: DatabaseError) {}
            }
            decksRef.addValueEventListener(listener!!)
        }
        onDispose {
            if (decksRef != null && listener != null) {
                decksRef!!.removeEventListener(listener!!)
            }
        }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, nickname) {
        val presenceRef = if (!nickname.isNullOrBlank())
            FirebaseDatabase.getInstance().getReference("users/$nickname") else null
        val offlineValues: Map<String, Any> = mapOf(
            "is_online" to false, "last_seen" to ServerValue.TIMESTAMP
        )
        var foreground = false

        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                foreground = true
                presenceRef?.onDisconnect()?.updateChildren(offlineValues)
                    ?.addOnSuccessListener {
                        if (foreground) presenceRef?.child("is_online")?.setValue(true)
                    }
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                foreground = false
                presenceRef?.updateChildren(offlineValues)
            }
        }
        
        lifecycleOwner.lifecycle.addObserver(observer)
        
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            if (foreground) presenceRef?.updateChildren(offlineValues)
        }
    }

    DisposableEffect(nickname) {
        var inboxRef: DatabaseReference? = null
        var listener: ChildEventListener? = null
        val launchTime = System.currentTimeMillis() // Запоминаем время запуска экрана
        val shownBanners = mutableSetOf<String>()

        if (!nickname.isNullOrBlank()) {
            inboxRef = FirebaseDatabase.getInstance().getReference("chat_inbox/$nickname")
            listener = object : ChildEventListener {
                override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
                    // Используем .ref для чтения обновлений внутри узла этого отправителя
                    snapshot.ref.addValueEventListener(object : ValueEventListener {
                        override fun onDataChange(senderSnap: DataSnapshot) {
                            val sender = senderSnap.key ?: return
                            
                            // Перебираем ВСЕ сообщения от этого отправителя
                            for (msgSnap in senderSnap.children) {
                                val msgKey = msgSnap.key ?: continue
                                if (shownBanners.contains(msgKey)) continue

                                val text = msgSnap.child("text").getValue(String::class.java) ?: ""
                                val timestamp = msgSnap.child("timestamp").getValue(Long::class.java) ?: 0L

                                // Если сообщение старое (до запуска приложения), мы его просто ИГНОРИРУЕМ
                                // (его заберет другой слушатель в ChatScreen для отображения кружочка с цифрой)
                                if (timestamp < launchTime) {
                                    shownBanners.add(msgKey)
                                    continue
                                }

                                shownBanners.add(msgKey)

                                // Если дошли сюда, значит сообщение новое.
                                val isDeck = text.startsWith("DECK:::")
                                val displayMsg = if (isDeck) "Отправил вам колоду 🎴" else text

                                FirebaseDatabase.getInstance().getReference("users/$nickname/active_chat_with")
                                    .addListenerForSingleValueEvent(object : ValueEventListener {
                                        override fun onDataChange(activeChatSnap: DataSnapshot) {
                                            val currentActiveChat = activeChatSnap.getValue(String::class.java) ?: ""
                                            if (currentActiveChat == sender) {
                                                // Пользователь прямо сейчас в этом чате! Никаких баннеров не показываем!
                                                // И ничего не удаляем из базы, так как это сделает слушатель внутри чата!
                                                return
                                            }

                                            // Проверяем настройку уведомлений (push_enabled)
                                            // Если пользователь выключил уведомления в настройках, баннеры внутри приложения тоже не показываем
                                            val pushEnabled = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE).getBoolean("push_enabled", true)
                                            if (!pushEnabled) return

                                            // ПОКАЗЫВАЕМ БАННЕР, НО НЕ УДАЛЯЕМ СООБЩЕНИЕ!
                                            FirebaseDatabase.getInstance().getReference("users/$sender/avatar")
                                                .addListenerForSingleValueEvent(object : ValueEventListener {
                                                    override fun onDataChange(avSnap: DataSnapshot) {
                                                        val av = avSnap.getValue(String::class.java) ?: MALE_DEFAULT_AVATAR
                                                        activeInAppBanner = InAppBannerData(
                                                            title = sender,
                                                            message = displayMsg,
                                                            avatarId = av,
                                                            senderNickname = sender
                                                        )
                                                    }
                                                    override fun onCancelled(error: DatabaseError) {}
                                                })
                                        }
                                        override fun onCancelled(error: DatabaseError) {}
                                    })
                                
                                // Выходим из цикла, показав баннер для первого нового сообщения
                                break
                            }
                        }
                        override fun onCancelled(error: DatabaseError) {}
                    })
                }
                override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {}
                override fun onChildRemoved(snapshot: DataSnapshot) {}
                override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}
                override fun onCancelled(error: DatabaseError) {}
            }
            inboxRef.addChildEventListener(listener)
            
            // Добавляем ValueEventListener для подсчета общего количества непрочитанных
            inboxRef.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    var totalUnread = 0L
                    for (senderSnap in snapshot.children) {
                        totalUnread += senderSnap.childrenCount
                    }
                    hasUnreadChatMessages = totalUnread > 0
                }
                override fun onCancelled(error: DatabaseError) {}
            })
        }
        onDispose {
            if (inboxRef != null && listener != null) {
                inboxRef.removeEventListener(listener)
            }
        }
    }
    val closeActiveSession = {
        val session = activeSession
        session?.takeIf { it.isErrorsOnly }?.let { errorSession ->
            errorSession.deferredErrorCards = errorSession.cards.filter { it.isKnown == null }
            errorSession.deferredErrorCards.forEach { it.isKnown = false }
        }
        if (session != null && session.hasUnfinishedContent()) {
            pausedSession = session
        }
        saveBlocksToStorage(context, blocks)
        activeSession = null
    }

    var showExitConfirmationDialog by remember { mutableStateOf(false) }

    // 1. Перехватываем системную кнопку "Назад" на главных вкладках и переходим на вкладку "Колоды"
    BackHandler(enabled = activeSession == null) {
        if (currentTab != MainTab.DECKS) {
            currentTab = MainTab.DECKS
        }
    }

    // 2. В режиме обучения перехватываем системную кнопку "Назад" и вызываем диалог подтверждения
    BackHandler(enabled = activeSession != null) {
        showExitConfirmationDialog = true
    }

    val requestExitSession = {
        showExitConfirmationDialog = true
    }

    if (showExitConfirmationDialog) {
        AlertDialog(
            modifier = Modifier.dialogGlass(),
            shape = RoundedCornerShape(24.dp),
            containerColor = Color.Transparent,
            textContentColor = MaterialTheme.colorScheme.onSurface,            onDismissRequest = { showExitConfirmationDialog = false },
            title = { Text(stringResource(R.string.exit_training_title)) },
            text = { Text(stringResource(R.string.exit_training_text)) },
            confirmButton = {
                TextButton(onClick = {
                    showExitConfirmationDialog = false
                    closeActiveSession()
                }) {
                    Text(stringResource(R.string.label_exit), color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirmationDialog = false }) {
                    Text("Отмена")
                }
            }
        )
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            val name = getFileName(context, uri)
            if (name.endsWith(".csv", ignoreCase = true)) {
                val cards = loadFlashcardsFromUri(context, uri)
                if (cards.isNotEmpty()) {
                    val displayName = name.replace(".csv", "", ignoreCase = true)
                    blocks.add(FlashcardBlock(displayName, cards))
                    saveBlocksToStorage(context, blocks)
                }
            }
        }
    }

    var hideBottomBar by remember { mutableStateOf(false) }

    if (activeSession == null) {
        Scaffold(
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0.dp),
            bottomBar = {
                if (!hideBottomBar) {
                    AppDock(currentTab, hasUnreadChatMessages) { currentTab = it }
                }
            }
        ) { paddingValues ->
            val behindDock = currentTab == MainTab.DECKS && Build.VERSION.SDK_INT >= 31 &&
                LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT
            val dockHeight = if (behindDock) paddingValues.calculateBottomPadding() else 0.dp
            val screen = if (behindDock) modifier.frostDock(dockHeight) else modifier.padding(paddingValues)
            Box(modifier = screen.fillMaxSize()) {
                LaunchedEffect(currentTab) {
                    hideBottomBar = false
                }
                
                when (currentTab) {
                    MainTab.PROFILE -> {
                        ProfileScreen(blocks = blocks, onChatDetailOpen = { hideBottomBar = it })
                    }
                    MainTab.DECKS -> {
                        BlockSelectionScreen(
                            dockHeight = dockHeight,
                            blocks = blocks,
                            isReverseMode = isReverseMode,
                            onModeChange = { isReverseMode = it },
                            onBlockSelected = { block -> blockForDialog = block },
                            onImportClick = { filePickerLauncher.launch("*/*") },
                            onCreateBlock = { block ->
                                blocks.add(block)
                                saveBlocksToStorage(context, blocks)
                            },
                            onDeleteBlock = { block ->
                                val index = blocks.indexOfFirst { it === block }.takeIf { it >= 0 } ?: blocks.indexOf(block)
                                if (index >= 0) blocks.removeAt(index)
                                saveBlocksToStorage(context, blocks)
                            },
                            onRenameBlock = { block, newName ->
                                val index = blocks.indexOf(block)
                                if (index != -1) {
                                    blocks[index] = block.copy(name = newName)
                                    saveBlocksToStorage(context, blocks)
                                }
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    MainTab.SETTINGS -> {
                        SettingsScreen(
                            theme = theme,
                            onThemeChange = onThemeChange
                        )
                    }
                    MainTab.CHAT -> {
                        ChatScreen(
                            blocks = blocks,
                            directChatToOpen = directChatToOpen,
                            onDirectChatHandled = { directChatToOpen = null },
                            onChatDetailOpen = { hideBottomBar = it }
                        )
                    }
                }
            }
        }
    } else {
        if (activeSession!!.mode == StudyMode.SWIPE) {
            FlashcardScreen(
                session = activeSession!!,
                isReverseMode = isReverseMode,
                onBack = requestExitSession,
                onExportErrors = { cards, title, onSent -> uploadErrorReport(context, title, cards, onSent) },
                onProgressChanged = { correct, card ->
                    saveBlocksToStorage(context, blocks)
                    if (correct == true && card != null) incrementLearnedToday(context, card)
                    if (correct == false) incrementWrongToday(context)
                    if (correct != null && card != null) {
                        val (_, comboAwarded) = XpSystem.processCardStudiedForXp(context, card.front, "SWIPE", correct)
                        currentSessionXp = xpPrefs.getInt("total_xp", 0)
                        if (comboAwarded > 0) comboBonusToAnimate = comboAwarded
                    }
                },
                currentXp = currentSessionXp,
                modifier = modifier
            )
        } else if (activeSession!!.mode == StudyMode.TILES) {
            TilesScreen(
                session = activeSession!!,
                isReverseMode = isReverseMode,
                onBack = requestExitSession,
                onExportErrors = { cards, title, onSent -> uploadErrorReport(context, title, cards, onSent) },
                onProgressChanged = { correct, card ->
                    saveBlocksToStorage(context, blocks)
                    if (correct == true && card != null) incrementLearnedToday(context, card)
                    if (correct == false) incrementWrongToday(context)
                    if (correct != null && card != null) {
                        val (_, comboAwarded) = XpSystem.processCardStudiedForXp(context, card.front, "TILES", correct)
                        currentSessionXp = xpPrefs.getInt("total_xp", 0)
                        if (comboAwarded > 0) comboBonusToAnimate = comboAwarded
                    }
                },
                currentXp = currentSessionXp,
                modifier = modifier
            )
        } else {
            TypingScreen(
                session = activeSession!!,
                isReverseMode = isReverseMode,
                onBack = requestExitSession,
                onExportErrors = { cards, title, onSent -> uploadErrorReport(context, title, cards, onSent) },
                onProgressChanged = { correct, card ->
                    saveBlocksToStorage(context, blocks)
                    if (correct == true && card != null) incrementLearnedToday(context, card)
                    if (correct == false) incrementWrongToday(context)
                    if (correct != null && card != null) {
                        val (_, comboAwarded) = XpSystem.processCardStudiedForXp(context, card.front, "INPUT", correct)
                        currentSessionXp = xpPrefs.getInt("total_xp", 0)
                        if (comboAwarded > 0) comboBonusToAnimate = comboAwarded
                    }
                },
                currentXp = currentSessionXp,
                modifier = modifier
            )
        }
    }

    if (blockForDialog != null) {
        val latestBlock = blocks.find { it.cards == blockForDialog!!.cards } ?: blockForDialog!!
        val mistakesCount = latestBlock.cards.count { it.isKnown == false }
        val pausedForBlock = pausedSession?.takeIf {
            it.sourceBlockName == latestBlock.name && it.hasUnfinishedContent()
        }
        var selectedMode by remember { mutableStateOf(StudyMode.SWIPE) }

        Dialog(onDismissRequest = { blockForDialog = null }) {
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                solid = true
            ) {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()).padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(stringResource(R.string.cards_count, latestBlock.cards.size), color = MaterialTheme.colorScheme.primary,
                        fontSize = 12.sp, modifier = Modifier.padding(bottom = 8.dp))
                    Text(
                        text = latestBlock.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    DeckTabs(Modifier.padding(bottom = 16.dp)) {
                        val options = listOf(stringResource(R.string.mode_swipes_label), stringResource(R.string.mode_tiles_label), stringResource(R.string.mode_input_label))
                        options.forEachIndexed { index, label ->
                            val mode = when (index) {
                                0 -> StudyMode.SWIPE
                                1 -> StudyMode.TILES
                                else -> StudyMode.INPUT
                            }
                            DeckTab(
                                selected = selectedMode == mode,
                                onClick = { selectedMode = mode },
                            ) { Text(text = label, textAlign = TextAlign.Center, fontSize = 12.sp) }
                        }
                    }

                    Text(
                        when (selectedMode) {
                            StudyMode.SWIPE -> stringResource(R.string.desc_swipes)
                            StudyMode.TILES -> stringResource(R.string.desc_tiles)
                            StudyMode.INPUT -> stringResource(R.string.desc_input)
                        },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 18.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (pausedForBlock != null) {
                        GlassButton(
                            onClick = {
                                pausedForBlock.deferredErrorCards.forEach { it.isKnown = null }
                                pausedForBlock.deferredErrorCards = emptyList()
                                
                                // Конвертируем прогресс, если поменялся режим игры (Свайпы <-> Плиточки)
                                val newPosition = if (pausedForBlock.mode == selectedMode) {
                                    pausedForBlock.currentPosition
                                } else if (selectedMode == StudyMode.TILES) {
                                    pausedForBlock.currentPosition / 4 // 4 карточки = 1 группа плиточек
                                } else if (pausedForBlock.mode == StudyMode.TILES) {
                                    pausedForBlock.currentPosition * 4
                                } else {
                                    pausedForBlock.currentPosition
                                }
                                
                                activeSession = pausedForBlock.copy(
                                    mode = selectedMode,
                                    currentPosition = newPosition
                                )
                                pausedSession = null
                                blockForDialog = null
                            },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                        ) { Text(stringResource(R.string.continue_with_progress, pausedForBlock.progressLabel())) }
                    }

                    GlassButton(
                        onClick = {
                            latestBlock.cards.forEach { it.isKnown = null }
                            saveBlocksToStorage(context, blocks)
                            pausedSession = null
                            activeSession = StudySession(latestBlock.name, latestBlock.cards.shuffled(), selectedMode)
                            blockForDialog = null
                        },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                    ) { Text(stringResource(R.string.entire_deck_from_start)) }

                    if (mistakesCount > 0) {
                        GlassOutlinedButton(
                            onClick = {
                                val mistakes = latestBlock.cards.filter { it.isKnown == false }.shuffled()
                                mistakes.forEach { it.isKnown = null }
                                saveBlocksToStorage(context, blocks)
                                pausedSession = null
                                activeSession = StudySession(
                                    title = "${latestBlock.name} (${context.getString(R.string.label_error)})",
                                    cards = mistakes,
                                    mode = selectedMode,
                                    isErrorsOnly = true,
                                    sourceBlockName = latestBlock.name
                                )
                                blockForDialog = null
                            },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                        ) { Text(stringResource(R.string.only_mistakes, mistakesCount)) }
                    }

                    TextButton(
                        onClick = { blockForDialog = null },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Отмена", color = MaterialTheme.colorScheme.onSurfaceVariant) }
                }
            }
        }
    }
    
    comboBonusToAnimate?.let { amount ->
        ComboAnimationOverlay(
            amount = amount,
            onDismiss = { comboBonusToAnimate = null }
        )
    }

    activeInAppBanner?.let { banner ->
        InAppNotificationBanner(
            banner = banner,
            onClick = {
                activeSession = null
                currentTab = MainTab.CHAT
                directChatToOpen = banner.senderNickname
            },
            onSendReply = { replyText ->
                val senderNickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE).getString(NICKNAME_KEY, "") ?: ""
                val userAvatar = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE).getString("user_avatar", MALE_DEFAULT_AVATAR) ?: MALE_DEFAULT_AVATAR
                
                if (senderNickname.isNotBlank()) {
                    // 1. Сохраняем в базу данных
                    val newMessage = mapOf(
                        "text" to replyText,
                        "timestamp" to System.currentTimeMillis()
                    )
                    FirebaseDatabase.getInstance().getReference("chat_inbox/${banner.senderNickname}/$senderNickname")
                        .push().setValue(newMessage)
                        
                    // 2. Отправляем пуш-уведомление собеседнику
                    val notificationData = mapOf(
                        "action" to "CHAT_MESSAGE",
                        "sender" to senderNickname,
                        "message" to replyText,
                        "avatarId" to userAvatar
                    )
                    sendSmartNotification(context, banner.senderNickname, notificationData)
                    
                    // 3. Сохраняем локально
                    val history = loadChatHistory(context, banner.senderNickname).toMutableList()
                    history.add(ChatMessage(replyText, isFromMe = true))
                    saveChatHistory(context, banner.senderNickname, history)
                }
            },
            onDismiss = { activeInAppBanner = null }
        )
    }

    DailyRewardsHost(onXpChanged = { currentSessionXp = it })
}

@Composable
fun BlockSelectionScreen(
    dockHeight: Dp = 0.dp,
    blocks: List<FlashcardBlock>,
    isReverseMode: Boolean,
    onModeChange: (Boolean) -> Unit,
    onBlockSelected: (FlashcardBlock) -> Unit,
    onImportClick: () -> Unit,
    onCreateBlock: (FlashcardBlock) -> Unit,
    onDeleteBlock: (FlashcardBlock) -> Unit,
    onRenameBlock: (FlashcardBlock, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val learnedToday = getLearnedToday(context)
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    var showAddDeck by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    var showCatalog by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    if (showAddDeck) {
        AddDeckDialog(
            onDismiss = { showAddDeck = false },
            onImport = { showAddDeck = false; onImportClick() },
            onCreate = { block -> onCreateBlock(block); showAddDeck = false }
        )
    }

    var blockForAction by remember { mutableStateOf<FlashcardBlock?>(null) }
    var blockToDelete by remember { mutableStateOf<FlashcardBlock?>(null) }
    var blockToRename by remember { mutableStateOf<FlashcardBlock?>(null) }
    var newBlockName by remember { mutableStateOf("") }

    val profilePrefs = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
    val nickname = profilePrefs.getString(NICKNAME_KEY, null)
    val avatar = profilePrefs.getString("user_avatar", null)
        ?: defaultAvatarForGender(profilePrefs.getString("gender", "unspecified").orEmpty())
    val currencyBalance = rememberCurrencyBalance(nickname)
    val c = MaterialTheme.colorScheme
    if (showCatalog) {
        FeaturedDeckCatalog(
            existingNames = blocks.map { it.name },
            onBack = { showCatalog = false },
            onAdd = { block ->
                if (blocks.none { it.name.equals(block.name, ignoreCase = true) }) {
                    onCreateBlock(block)
                }
            }
        )
        return
    }
    val headerControls = @Composable {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AvatarImage(avatar = avatar, size = 46.dp, square = true)
                Column(Modifier.weight(1f)) {
                    Text("CatCards", style = MaterialTheme.typography.titleLarge)
                    Text(nickname?.let { "@$it" } ?: stringResource(R.string.block_selection_guest), maxLines = 1,
                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                        fontSize = 12.sp, color = c.onSurfaceVariant)
                }
                CurrencyBadge(currencyBalance)
                CloudDeckButton { showCatalog = true }
            }
            Counters(listOf(stringResource(R.string.block_selection_today), stringResource(R.string.block_selection_cards), stringResource(R.string.block_selection_decks)),
                listOf(learnedToday, blocks.sumOf { it.cards.size }, blocks.size))
            DirectionSwitch(originalSelected = isReverseMode) { onModeChange(!isReverseMode) }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.block_selection_your_decks), Modifier.weight(1f), style = MaterialTheme.typography.titleLarge)
                Text(stringResource(R.string.block_selection_total_format, blocks.size), color = c.onSurfaceVariant, fontSize = 12.sp)
            }
        }
    }

    val listContent = @Composable { listModifier: Modifier ->
        LazyColumn(
            modifier = listModifier,
            contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = dockHeight),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!isLandscape) item { headerControls() }
            item { AddDeckButton { showAddDeck = true } }
            if (blocks.isEmpty()) item {
                Text(stringResource(R.string.block_selection_import_or_download), Modifier.fillMaxWidth().deckPanel().padding(20.dp),
                    textAlign = TextAlign.Center, color = c.onSurfaceVariant)
            }
            itemsIndexed(
                items = blocks,
                key = { _, block -> System.identityHashCode(block) }
            ) { index, block ->
                DeckSummary(
                    block = block,
                    index = index,
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).combinedClickable(
                        onClick = { onBlockSelected(block) },
                        onLongClick = { blockForAction = block }
                    )
                )
            }
        }
    }

    if (isLandscape) {
        Row(
            modifier = modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(0.45f).fillMaxHeight().verticalScroll(rememberScrollState()).padding(end = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                headerControls()
                Spacer(modifier = Modifier.weight(1f))

            }
            listContent(Modifier.weight(0.55f).fillMaxHeight())
        }
    } else {
        Column(
            modifier = modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            listContent(Modifier.weight(1f))
        }
    }
        
        if (blockForAction != null) {
            Dialog(onDismissRequest = { blockForAction = null }) {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    solid = true
                ) {
                    Column(
                        modifier = Modifier.verticalScroll(rememberScrollState()).padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = blockForAction!!.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp),
                            textAlign = TextAlign.Center
                        )
                        GlassButton(
                            onClick = {
                                blockToRename = blockForAction
                                newBlockName = blockForAction!!.name
                                blockForAction = null
                            },
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                        ) { Text(stringResource(R.string.block_selection_rename)) }
                        GlassButton(
                            onClick = {
                                blockToDelete = blockForAction
                                blockForAction = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                        ) { Text(stringResource(R.string.block_selection_delete)) }
                        TextButton(
                            onClick = { blockForAction = null },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text(stringResource(R.string.label_cancel), color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    }
                }
            }
        }

        if (blockToRename != null) {
            AlertDialog(
                modifier = Modifier.dialogGlass(),
                shape = RoundedCornerShape(24.dp),
                containerColor = Color.Transparent,
                textContentColor = MaterialTheme.colorScheme.onSurface,                onDismissRequest = { blockToRename = null },
                title = { Text(stringResource(R.string.block_selection_rename_dialog_title)) },
                text = {
                    OutlinedTextField(
                        colors = glassFieldColors(),
                        shape = RoundedCornerShape(20.dp),
                        value = newBlockName,
                        onValueChange = { newBlockName = it },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        if (newBlockName.isNotBlank()) onRenameBlock(blockToRename!!, newBlockName)
                        blockToRename = null
                    }) { Text(stringResource(R.string.label_save)) }
                },
                dismissButton = {
                    TextButton(onClick = { blockToRename = null }) { Text(stringResource(R.string.label_cancel)) }
                }
            )
        }

        if (blockToDelete != null) {
            AlertDialog(
                modifier = Modifier.dialogGlass(),
                shape = RoundedCornerShape(24.dp),
                containerColor = Color.Transparent,
                textContentColor = MaterialTheme.colorScheme.onSurface,                onDismissRequest = { blockToDelete = null },
                title = { Text(stringResource(R.string.block_selection_delete_dialog_title)) },
                text = { Text(stringResource(R.string.block_selection_delete_dialog_message_format, blockToDelete!!.name)) },
                confirmButton = {
                    TextButton(onClick = {
                        onDeleteBlock(blockToDelete!!)
                        blockToDelete = null
                    }) { Text(stringResource(R.string.block_selection_delete), color = MaterialTheme.colorScheme.error) }
                },
                dismissButton = {
                    TextButton(onClick = { blockToDelete = null }) { Text(stringResource(R.string.label_cancel)) }
                }
            )
        }
    }

@Composable
private fun MistakesButton(
    onClick: ((() -> Unit) -> Unit),
    modifier: Modifier = Modifier
) {
    var sent by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = when {
            isPressed -> 0.96f
            sent -> 1.04f
            else -> 1f
        },
        label = "mistakes_button_scale"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        GlassButton(
            onClick = {
                sent = false
                onClick { sent = true }
            },
            interactionSource = interactionSource,
            modifier = modifier.graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
        ) {
            Text(stringResource(R.string.send_errors))
        }
        AnimatedVisibility(visible = sent) {
            Text(
                text = stringResource(R.string.answers_sent),
                color = MaterialTheme.colorScheme.tertiary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}

@Composable
fun FlashcardScreen(
    session: StudySession,
    isReverseMode: Boolean,
    onBack: () -> Unit,
    onExportErrors: (List<Flashcard>, String, () -> Unit) -> Unit,
    onProgressChanged: (Boolean?, Flashcard?) -> Unit,
    currentXp: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var currentCards by remember(session) { mutableStateOf(session.cards) }
    var currentIndex by remember(session) { mutableStateOf(session.currentPosition) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        StudyHeader(stringResource(R.string.mode_swipes), remember(currentCards, currentIndex) { studyScores(currentCards) }, currentXp, onBack)

        Column(
            modifier = Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (currentIndex < currentCards.size) {
                val currentCard = currentCards[currentIndex]
                Text(
                    text = "${session.title}: ${currentIndex + 1} / ${currentCards.size}",
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                FlashcardUI(
                    flashcard = currentCard,
                    isReverseMode = isReverseMode,
                    onSwipeRight = {
                        currentCard.isKnown = true
                        onProgressChanged(true, currentCard)
                        currentIndex++
                        session.currentPosition = currentIndex
                    },
                    onSwipeLeft = {
                        currentCard.isKnown = false
                        onProgressChanged(false, currentCard)
                        currentIndex++
                        session.currentPosition = currentIndex
                    }
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = stringResource(R.string.dont_know_arrow), color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    Text(text = stringResource(R.string.know_arrow), color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                }
            } else {
                val correctCount = currentCards.count { it.isKnown == true }
                val wrongCount = currentCards.count { it.isKnown == false }

                DeckHeading(stringResource(R.string.training_finished))
                Text(text = stringResource(R.string.know_count_unknown_count, correctCount, wrongCount), style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(vertical = 16.dp))

                if (wrongCount > 0) {
                    MistakesButton(
                        onClick = { onExportErrors(currentCards.filter { it.isKnown == false }, session.title, it) },
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    GlassButton(
                        onClick = {
                            currentCards = currentCards.filter { it.isKnown == false }.onEach { it.isKnown = null }.shuffled()
                            session.cards = currentCards
                            session.currentPosition = 0
                            onProgressChanged(null, null)
                            currentIndex = 0
                        },
                        modifier = Modifier.padding(top = 16.dp)
                    ) { Text(stringResource(R.string.study_more_unknown)) }
                }

                GlassButton(onClick = onBack, modifier = Modifier.padding(top = 16.dp)) { Text(stringResource(R.string.back_to_menu)) }
            }
        }
    }
}

@Composable
fun FlashcardUI(
    flashcard: Flashcard,
    isReverseMode: Boolean,
    onSwipeRight: () -> Unit,
    onSwipeLeft: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val cardHeight = if (isLandscape) 180.dp else 300.dp
    val cardPadding = if (isLandscape) 6.dp else 18.dp

    var isFlipped by remember { mutableStateOf(false) }
    var offsetX by remember { mutableStateOf(0f) }
    var cardWidthPx by remember { mutableStateOf(0) }
    val coroutineScope = rememberCoroutineScope()
    val swipeThreshold = (cardWidthPx * 0.25f).coerceAtLeast(140f)
    val swipeExitDistance = (cardWidthPx * 1.35f).coerceAtLeast(1000f)

    val actualFront = if (isReverseMode) flashcard.back else flashcard.front
    val actualBack = if (isReverseMode) flashcard.front else flashcard.back
    val textToShow = if (isFlipped) actualBack else actualFront

    val scrollState = rememberScrollState()
    LaunchedEffect(textToShow) {
        scrollState.scrollTo(0)
    }

    val defaultColor = if (isFlipped) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.primaryContainer
    val targetColor = when {
        offsetX > 0 -> MaterialTheme.colorScheme.tertiary.copy(alpha = .24f)
        offsetX < 0 -> MaterialTheme.colorScheme.error.copy(alpha = .25f)
        else -> defaultColor
    }

    val dragFraction = min(abs(offsetX) / 300f, 0.8f)
    val backgroundColor = lerp(defaultColor, targetColor, dragFraction)

    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(cardPadding)
            .height(cardHeight)
            .onSizeChanged { cardWidthPx = it.width }
            .graphicsLayer {
                translationX = offsetX
                rotationZ = offsetX / 45f
            }
            .clip(RoundedCornerShape(24.dp))
            .clickable { isFlipped = !isFlipped }
            .pointerInput(isFlipped) {
                if (isFlipped) {
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            coroutineScope.launch {
                                if (offsetX > swipeThreshold) {
                                    animateSwipeOffset(offsetX, swipeExitDistance, 180) { offsetX = it }
                                    onSwipeRight()
                                    isFlipped = false
                                    offsetX = 0f
                                } else if (offsetX < -swipeThreshold) {
                                    animateSwipeOffset(offsetX, -swipeExitDistance, 180) { offsetX = it }
                                    onSwipeLeft()
                                    isFlipped = false
                                    offsetX = 0f
                                } else {
                                    animateSwipeOffset(offsetX, 0f, 160) { offsetX = it }
                                }
                            }
                        },
                        onHorizontalDrag = { change, dragAmount ->
                            change.consume()
                            offsetX += dragAmount
                        }
                    )
                }
            },
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(.36f)),
        solid = true
    ) {
        Box(
            modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(
                listOf(backgroundColor.copy(alpha = .55f), MaterialTheme.colorScheme.surface.copy(.14f))
            )).drawVerticalScrollbar(scrollState),
            contentAlignment = Alignment.Center
        ) {
            Text(if (isFlipped) "ПЕРЕВОД" else "КАРТОЧКА", Modifier.align(Alignment.TopCenter).padding(14.dp),
                fontSize = 11.sp, letterSpacing = 2.sp, color = MaterialTheme.colorScheme.primary)
            Text(if (isFlipped) "Смахните влево или вправо" else "Нажмите, чтобы перевернуть",
                Modifier.align(Alignment.BottomCenter).padding(12.dp), fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                text = textToShow,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 48.dp)
                    .verticalScroll(scrollState)
            )
        }
    }
}

@Composable
fun TilesScreen(
    session: StudySession,
    isReverseMode: Boolean,
    onBack: () -> Unit,
    onExportErrors: (List<Flashcard>, String, () -> Unit) -> Unit,
    onProgressChanged: (Boolean?, Flashcard?) -> Unit,
    currentXp: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    var currentCards by remember(session) { mutableStateOf(session.cards) }
    var currentChunkIndex by remember(session) { mutableStateOf(session.currentPosition) }
    var roundId by remember(session) { mutableStateOf(0) }
    val chunks = remember(currentCards) { currentCards.chunked(4) }

    Column(modifier = modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        var scores by remember(currentCards, roundId) { mutableStateOf(studyScores(currentCards)) }
        StudyHeader(stringResource(R.string.mode_tiles), scores, currentXp, onBack)

        if (currentChunkIndex < chunks.size) {
            val currentChunk = chunks[currentChunkIndex]
            val tileItems = remember(roundId, currentChunkIndex) { currentChunk.mapIndexed { index, card -> TileItem(index, card) } }
            val leftItems = remember(roundId, currentChunkIndex) { tileItems.shuffled() }
            val rightItems = remember(roundId, currentChunkIndex) { tileItems.shuffled() }

            var selectedLeftId by remember(roundId, currentChunkIndex) { mutableStateOf<Int?>(null) }
            var selectedRightId by remember(roundId, currentChunkIndex) { mutableStateOf<Int?>(null) }
            var matchedIds by remember(roundId, currentChunkIndex) { mutableStateOf(emptySet<Int>()) }
            var errorLeftIds by remember(roundId, currentChunkIndex) { mutableStateOf(emptySet<Int>()) }
            var errorRightIds by remember(roundId, currentChunkIndex) { mutableStateOf(emptySet<Int>()) }
            val coroutineScope = rememberCoroutineScope()

            val checkMatch = {
                if (selectedLeftId != null && selectedRightId != null) {
                    val leftId = selectedLeftId!!
                    val rightId = selectedRightId!!
                    val leftCard = currentChunk[leftId]
                    val rightCard = currentChunk[rightId]

                    if (leftId == rightId) {
                        matchedIds = matchedIds + leftId
                        if (leftCard.isKnown != false) leftCard.isKnown = true
                        onProgressChanged(true, leftCard)
                    } else {
                        leftCard.isKnown = false
                        rightCard.isKnown = false
                        onProgressChanged(false, leftCard)
                        errorLeftIds = errorLeftIds + leftId
                        errorRightIds = errorRightIds + rightId
                    }
                    
                    scores = studyScores(currentCards)
                    selectedLeftId = null
                    selectedRightId = null
                    
                    if (matchedIds.size + errorLeftIds.size == currentChunk.size) {
                        coroutineScope.launch {
                            delay(600)
                            currentChunkIndex++
                            session.currentPosition = currentChunkIndex
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = if (isLandscape) Arrangement.Center else Arrangement.Top
            ) {
                if (!isLandscape) {
                    Text(
                        text = stringResource(R.string.find_pairs, currentChunkIndex + 1, chunks.size),
                        modifier = Modifier.padding(bottom = 24.dp),
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                if (isLandscape) {
                    // В альбомном режиме раскладываем 2х2 слева и 2х2 справа с центральной разделительной полосой
                    Row(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Левая колонка (Слова): 2 строки по 2 плитки
                        Column(
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            leftItems.chunked(2).forEach { rowItems ->
                                Row(
                                    modifier = Modifier.weight(1f).fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    rowItems.forEach { item ->
                                        val text = if (isReverseMode) item.card.back else item.card.front
                                        val isMatched = matchedIds.contains(item.id)
                                        val isError = errorLeftIds.contains(item.id)
                                        val isSelected = selectedLeftId == item.id
                                        val isDisabled = isMatched || isError

                                        TileButton(
                                            text = text,
                                            isMatched = isMatched,
                                            isSelected = isSelected,
                                            isError = isError,
                                            isDisabled = isDisabled,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            if (!isDisabled) {
                                                if (selectedLeftId != null && selectedRightId != null) return@TileButton
                                                selectedLeftId = if (selectedLeftId == item.id) null else item.id
                                                if (selectedLeftId != null) checkMatch()
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Вертикальная разделительная черта по центру экрана
                        Box(
                            modifier = Modifier
                                .fillMaxHeight(0.9f)
                                .width(2.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
                                    shape = RoundedCornerShape(1.dp)
                                )
                        )

                        // Правая колонка (Переводы): 2 строки по 2 плитки
                        Column(
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            rightItems.chunked(2).forEach { rowItems ->
                                Row(
                                    modifier = Modifier.weight(1f).fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    rowItems.forEach { item ->
                                        val text = if (isReverseMode) item.card.front else item.card.back
                                        val isMatched = matchedIds.contains(item.id)
                                        val isError = errorRightIds.contains(item.id)
                                        val isSelected = selectedRightId == item.id
                                        val isDisabled = isMatched

                                        TileButton(
                                            text = text,
                                            isMatched = isMatched,
                                            isSelected = isSelected,
                                            isError = isError,
                                            isDisabled = isDisabled,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            if (!isDisabled) {
                                                if (selectedLeftId != null && selectedRightId != null) return@TileButton
                                                selectedRightId = if (selectedRightId == item.id) null else item.id
                                                if (selectedRightId != null) checkMatch()
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Row(modifier = Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            leftItems.forEach { item ->
                                val text = if (isReverseMode) item.card.back else item.card.front
                                val isMatched = matchedIds.contains(item.id)
                                val isError = errorLeftIds.contains(item.id)
                                val isSelected = selectedLeftId == item.id
                                val isDisabled = isMatched || isError

                                TileButton(text = text, isMatched = isMatched, isSelected = isSelected, isError = isError, isDisabled = isDisabled) {
                                    if (!isDisabled) {
                                        if (selectedLeftId != null && selectedRightId != null) return@TileButton
                                        selectedLeftId = if (selectedLeftId == item.id) null else item.id
                                        if (selectedLeftId != null) checkMatch()
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            rightItems.forEach { item ->
                                val text = if (isReverseMode) item.card.front else item.card.back
                                val isMatched = matchedIds.contains(item.id)
                                val isError = errorRightIds.contains(item.id)
                                val isSelected = selectedRightId == item.id
                                val isDisabled = isMatched

                                TileButton(text = text, isMatched = isMatched, isSelected = isSelected, isError = isError, isDisabled = isDisabled) {
                                    if (!isDisabled) {
                                        if (selectedLeftId != null && selectedRightId != null) return@TileButton
                                        selectedRightId = if (selectedRightId == item.id) null else item.id
                                        if (selectedRightId != null) checkMatch()
                                    }
                                }
                            }
                        }
                    }
                    
                }
            }
        } else {
            val correctCount = currentCards.count { it.isKnown == true }
            val wrongCount = currentCards.count { it.isKnown == false }

            Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                DeckHeading(stringResource(R.string.training_finished))
                Text(text = stringResource(R.string.know_count_unknown_count, correctCount, wrongCount), style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(vertical = 16.dp))
                if (wrongCount > 0) {
                    MistakesButton(
                        onClick = { onExportErrors(currentCards.filter { it.isKnown == false }, session.title, it) },
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    GlassButton(
                        onClick = {
                            currentCards = currentCards.filter { it.isKnown == false }.onEach { it.isKnown = null }.shuffled()
                            session.cards = currentCards
                            session.currentPosition = 0
                            onProgressChanged(null, null)
                            currentChunkIndex = 0
                            roundId++
                        },
                        modifier = Modifier.padding(top = 16.dp)
                    ) { Text(stringResource(R.string.study_more_unknown)) }
                }
                GlassButton(onClick = onBack, modifier = Modifier.padding(top = 16.dp)) { Text(stringResource(R.string.back_to_menu)) }
            }
        }
    }
}

@Composable
fun TypingScreen(
    session: StudySession,
    isReverseMode: Boolean,
    onBack: () -> Unit,
    onExportErrors: (List<Flashcard>, String, () -> Unit) -> Unit,
    onProgressChanged: (Boolean?, Flashcard?) -> Unit,
    currentXp: Int,
    modifier: Modifier = Modifier
) {
    var currentIndex by remember(session) { mutableStateOf(session.currentPosition) }
    val card = session.cards.getOrNull(currentIndex)
    var answer by remember(currentIndex) { mutableStateOf("") }
    
    // Если мы загрузили карточку, которая УЖЕ была отгадана (или провалена) ранее,
    // сразу помечаем её как submitted, чтобы не давать вводить заново
    var submitted by remember(currentIndex) { mutableStateOf(card?.isKnown != null) }

    Column(modifier.fillMaxSize().imePadding(), horizontalAlignment = Alignment.CenterHorizontally) {
        StudyHeader(stringResource(R.string.mode_input), remember(currentIndex, submitted) { studyScores(session.cards) }, currentXp, onBack)
        if (card != null) {
            val prompt = if (isReverseMode) card.back else card.front
            val expected = if (isReverseMode) card.front else card.back
            Text("${session.title}  ·  ${currentIndex + 1} / ${session.cards.size}", maxLines = 1, modifier = Modifier.padding(horizontal = 16.dp))
            Column(
                modifier = Modifier.weight(1f).fillMaxWidth().padding(16.dp).verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                
                Text(
                    text = prompt,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().deckPanel().padding(20.dp)
                )
                Spacer(Modifier.height(20.dp))
                OutlinedTextField(
                    colors = glassFieldColors(),
                    shape = RoundedCornerShape(20.dp),
                    value = answer,
                    onValueChange = { if (!submitted) answer = it },
                    label = { Text(stringResource(R.string.enter_translation)) },
                    singleLine = true,
                    enabled = !submitted,
                    modifier = Modifier.fillMaxWidth()
                )
                if (submitted) {
                    val resultColor by animateColorAsState(
                        if (card.isKnown == true) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error,
                        label = "answer_result_color"
                    )
                    Text(
                        text = if (card.isKnown == true) stringResource(R.string.correct) else stringResource(R.string.correct_answer, expected),
                        color = resultColor,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp)
                    )
                }
                
            }
            
            if (!submitted) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    GlassOutlinedButton(
                        onClick = {
                            card.isKnown = false
                            submitted = true
                            onProgressChanged(false, card)
                            
                            // Сохраняем, что мы ПРОШЛИ это слово, чтобы при возврате
                            // из меню нас кинуло на следующее слово
                            session.currentPosition = currentIndex + 1
                        },
                        modifier = Modifier.weight(1f)
                    ) { Text(stringResource(R.string.dont_know)) }
                    
                    GlassButton(
                        onClick = {
                            val correct = answer.trim().equals(expected.trim(), ignoreCase = true)
                            card.isKnown = correct
                            submitted = true
                            onProgressChanged(correct, card)
                            
                            // Сохраняем позицию следующего слова
                            session.currentPosition = currentIndex + 1
                        },
                        enabled = answer.isNotBlank(),
                        modifier = Modifier.weight(1f)
                    ) { Text(stringResource(R.string.check)) }
                }
            } else {
                GlassButton(
                    onClick = {
                        currentIndex++
                        // session.currentPosition = currentIndex // Убрал отсюда, так как мы уже сохранили это при ответе
                    },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp)
                ) { Text(stringResource(R.string.next_word)) }
            }
        } else {
            DeckHeading(stringResource(R.string.training_finished))
            val wrongCards = session.cards.filter { it.isKnown == false }
            if (wrongCards.isNotEmpty()) {
                MistakesButton(
                    onClick = { onExportErrors(wrongCards, session.title, it) },
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
            GlassButton(onClick = onBack, modifier = Modifier.padding(top = 16.dp)) { Text(stringResource(R.string.back_to_menu)) }
        }
    }
}

private data class TileItem(val id: Int, val card: Flashcard)

fun Modifier.drawVerticalScrollbar(
    scrollState: ScrollState,
    color: Color = Color.Gray.copy(alpha = 0.45f)
): Modifier = drawWithContent {
    drawContent()
    val maxValue = scrollState.maxValue
    if (maxValue > 0) {
        val elementHeight = size.height
        val topPadding = 10.dp.toPx()
        val bottomPadding = 10.dp.toPx()
        val rightPadding = 6.dp.toPx()
        val barWidth = 3.dp.toPx()

        val usableHeight = elementHeight - topPadding - bottomPadding
        if (usableHeight > 0) {
            val totalContentHeight = elementHeight + maxValue
            val visibleRatio = elementHeight / totalContentHeight
            val barHeight = (usableHeight * visibleRatio).coerceAtLeast(12.dp.toPx())
            val scrollValue = scrollState.value.toFloat()
            val barTop = topPadding + (scrollValue / maxValue) * (usableHeight - barHeight)
            val barLeft = size.width - barWidth - rightPadding

            drawRoundRect(
                color = color,
                topLeft = Offset(barLeft, barTop),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(barWidth / 2, barWidth / 2)
            )
        }
    }
}

@Composable
fun TileButton(
    text: String,
    isMatched: Boolean,
    isSelected: Boolean,
    isError: Boolean,
    isDisabled: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isSplit = isMatched && isError
    
    val backgroundColor = when {
        isSplit -> Color.Transparent // Цвет зададим через градиент внутри
        isMatched -> MaterialTheme.colorScheme.tertiary.copy(alpha = .24f)
        isSelected -> MaterialTheme.colorScheme.primaryContainer
        isError -> MaterialTheme.colorScheme.error.copy(alpha = .25f)
        else -> Color.Transparent
    }

    // Состояние скролла для длинного текста
    val scrollState = rememberScrollState()
    
    // При смене текста (новая карточка) сбрасываем скролл на самый верх
    LaunchedEffect(text) {
        scrollState.scrollTo(0)
    }

    val baseCardModifier = if (isLandscape) {
        Modifier.fillMaxWidth().fillMaxHeight().padding(vertical = 3.dp)
    } else {
        Modifier.fillMaxWidth().height(112.dp).padding(vertical = 6.dp)
    }

    GlassCard(
        modifier = modifier.then(baseCardModifier)
            .clip(RoundedCornerShape(24.dp))
            .clickable(
                enabled = !isDisabled,
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onClick
            ),
        border = BorderStroke(1.dp, when {
            isMatched -> MaterialTheme.colorScheme.tertiary
            isSelected -> MaterialTheme.colorScheme.primary
            isError -> MaterialTheme.colorScheme.error
            else -> MaterialTheme.colorScheme.onSurface.copy(.15f)
        }),
        tint = backgroundColor
    ) {
        val baseModifier = Modifier.fillMaxSize()
        // Жесткий градиент без плавного перехода (50% красного, 50% зеленого)
        val finalModifier = if (isSplit) {
            baseModifier.then(
                Modifier.background(
                    Brush.horizontalGradient(
                        0.0f to MaterialTheme.colorScheme.error.copy(alpha = .25f),
                        0.5f to MaterialTheme.colorScheme.error.copy(alpha = .25f),
                        0.5f to MaterialTheme.colorScheme.tertiary.copy(alpha = .24f),
                        1.0f to MaterialTheme.colorScheme.tertiary.copy(alpha = .24f)
                    )
                )
            )
        } else {
            baseModifier
        }

        Box(
            modifier = finalModifier
                .clip(RoundedCornerShape(24.dp))
                .drawVerticalScrollbar(scrollState),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(8.dp)
                    .background(Color.Transparent)
                    .clip(RoundedCornerShape(16.dp))
                    .verticalScroll(scrollState),
                style = if (isLandscape) MaterialTheme.typography.titleLarge else MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

fun loadFlashcardsFromCsv(context: Context, filename: String): List<Flashcard> {
    val flashcards = mutableListOf<Flashcard>()
    try {
        val inputStream = context.assets.open(filename)
        val reader = BufferedReader(InputStreamReader(inputStream))
        reader.readLine()
        var line: String? = reader.readLine()
        while (line != null) {
            val parts = line.split(",")
            if (parts.size >= 2) {
                flashcards.add(Flashcard(front = parts[0].trim(), back = parts[1].trim()))
            }
            line = reader.readLine()
        }
        reader.close()
    } catch (e: Exception) {
        e.printStackTrace()
        flashcards.add(Flashcard("Error", "Ошибка чтения файла $filename"))
    }
    return flashcards
}

fun loadFlashcardsFromUri(context: Context, uri: Uri): List<Flashcard> {
    val flashcards = mutableListOf<Flashcard>()
    try {
        val inputStream = context.contentResolver.openInputStream(uri)
        if (inputStream != null) {
            val reader = BufferedReader(InputStreamReader(inputStream))
            reader.readLine()
            var line: String? = reader.readLine()
            while (line != null) {
                val parts = line.split(",")
                if (parts.size >= 2) {
                    flashcards.add(Flashcard(front = parts[0].trim(), back = parts[1].trim()))
                }
                line = reader.readLine()
            }
            reader.close()
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
    return flashcards
}

fun parseFlashcardsFromCsv(bytes: ByteArray): List<Flashcard> {
    return bytes.toString(Charsets.UTF_8).lineSequence().drop(1).mapNotNull { line ->
        val parts = line.split(",")
        if (parts.size >= 2) Flashcard(parts[0].trim(), parts[1].trim()) else null
    }.toList()
}

private fun csvCell(value: String): String =
    "\"" + value.replace("\"", "\"\"") + "\""

fun uploadErrorReport(
    context: Context,
    deckName: String,
    cards: List<Flashcard>,
    onSuccess: () -> Unit = {}
) {
    val nickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        .getString(NICKNAME_KEY, null)
        ?: return
    if (cards.isEmpty()) return

    val csv = buildString {
        appendLine()
        cards.forEach { card ->
            append(card.front.replace("\r", " ").replace("\n", " "))
            append(',')
            appendLine(card.back.replace("\r", " ").replace("\n", " "))
        }
    }
    val safeDeckName = deckName.replace(Regex("[^A-Za-z0-9А-Яа-яёЁ._-]"), "_")
    val fileName = "${safeDeckName}_mistakes.csv"
    FirebaseStorage.getInstance(FIREBASE_STORAGE_BUCKET)
        .reference.child("error_reports/$nickname/$fileName")
        .putBytes(csv.toByteArray(StandardCharsets.UTF_8))
        .addOnSuccessListener { onSuccess() }
}

fun sendDeckToUser(
    context: Context,
    targetUserNickname: String,
    deckName: String,
    cards: List<Flashcard>,
    onSuccess: () -> Unit,
    onFailure: (String) -> Unit
) {
    val myNickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        .getString(NICKNAME_KEY, "Друг") ?: "Друг"
        
    val csv = buildString {
        appendLine("front,back")
        cards.forEach { card ->
            append(card.front.replace("\r", " ").replace("\n", " "))
            append(',')
            appendLine(card.back.replace("\r", " ").replace("\n", " "))
        }
    }
    
    val safeDeckName = deckName.replace(Regex("[^A-Za-z0-9А-Яа-яёЁ._-]"), "_")
    val fileName = "${safeDeckName}.csv"
    val bytes = csv.toByteArray(StandardCharsets.UTF_8)
    
    FirebaseStorage.getInstance(FIREBASE_STORAGE_BUCKET)
        .reference
        .child("decks/$targetUserNickname/$fileName")
        .putBytes(bytes)
        .addOnSuccessListener {
            FirebaseDatabase.getInstance()
                .getReference("users/$targetUserNickname/available_decks_count")
                .runTransaction(object : Transaction.Handler {
                    override fun doTransaction(currentData: MutableData): Transaction.Result {
                        val count = currentData.getValue(Long::class.java) ?: 0L
                        currentData.value = count + 1L
                        return Transaction.success(currentData)
                    }

                    override fun onComplete(
                        error: DatabaseError?,
                        committed: Boolean,
                        currentData: DataSnapshot?
                    ) = Unit
                })
                
            val userAvatar = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE).getString("user_avatar", MALE_DEFAULT_AVATAR) ?: MALE_DEFAULT_AVATAR
            val notificationData = mapOf(
                "action" to "NEW_DECK",
                "sender" to myNickname,
                "message" to "Отправил вам колоду «$deckName». Откройте чат, чтобы скачать её.",
                "avatarId" to userAvatar
            )
            sendSmartNotification(context, targetUserNickname, notificationData)

            // 1. Отправляем карточку колоды в chat_inbox получателя
            val deckMessageText = "DECK:::$deckName:::${cards.size}"
            val newMessage = mapOf(
                "text" to deckMessageText,
                "timestamp" to System.currentTimeMillis()
            )
            FirebaseDatabase.getInstance().getReference("chat_inbox/$targetUserNickname/$myNickname")
                .push().setValue(newMessage)

            // 2. Сохраняем карточку колоды в историю своего чата
            val myHistory = loadChatHistory(context, targetUserNickname).toMutableList()
            myHistory.add(ChatMessage(deckMessageText, isFromMe = true))
            saveChatHistory(context, targetUserNickname, myHistory)
                
            onSuccess()
        }
        .addOnFailureListener { error ->
            onFailure(error.message ?: "Не удалось отправить колоду")
        }
}

fun downloadSpecificSharedDeck(
    context: Context,
    deckName: String,
    blocks: MutableList<FlashcardBlock>,
    onSuccess: (String) -> Unit,
    onFailure: (String) -> Unit
) {
    val nickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        .getString(NICKNAME_KEY, null) ?: return
        
    val safeDeckName = deckName.replace(Regex("[^A-Za-z0-9А-Яа-яёЁ._-]"), "_")
    val fileName = "$safeDeckName.csv"
    val storageRef = FirebaseStorage.getInstance().reference.child("decks/$nickname/$fileName")
    
    storageRef.getBytes(10L * 1024L * 1024L)
        .addOnSuccessListener { bytes ->
            val cards = parseFlashcardsFromCsv(bytes)
            storageRef.delete().addOnCompleteListener {
                decrementAvailableDeckCount(nickname)
                if (cards.isNotEmpty()) {
                    val existingIndex = blocks.indexOfFirst { it.name.equals(deckName, ignoreCase = true) }
                    if (existingIndex >= 0) {
                        blocks[existingIndex] = FlashcardBlock(deckName, cards)
                    } else {
                        blocks.add(FlashcardBlock(deckName, cards))
                    }
                    saveBlocksToStorage(context, blocks)
                    onSuccess(deckName)
                } else {
                    onFailure("Файл колоды пуст")
                }
            }
        }
        .addOnFailureListener {
            if (blocks.any { it.name.equals(deckName, ignoreCase = true) }) {
                onSuccess("$deckName (уже на экране колод)")
            } else {
                onFailure("Колода недоступна для скачивания")
            }
        }
}

fun downloadSharedDecks(
    context: Context,
    blocks: MutableList<FlashcardBlock>,
    onComplete: () -> Unit = {}
) {
    val nickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        .getString(NICKNAME_KEY, null) ?: return
    FirebaseStorage.getInstance().reference.child("decks/$nickname").listAll()
        .addOnSuccessListener { result ->
            fun finish() {
                saveBlocksToStorage(context, blocks)
                onComplete()
            }

            fun processNext(index: Int) {
                if (index >= result.items.size) {
                    finish()
                    return
                }

                val file = result.items[index]
                val deckName = file.name.removeSuffix(".csv")
                val alreadyExists = blocks.any { it.name.equals(deckName, ignoreCase = true) }

                file.getBytes(10L * 1024L * 1024L)
                    .addOnSuccessListener { bytes ->
                        val cards = parseFlashcardsFromCsv(bytes)
                        file.delete().addOnCompleteListener {
                            decrementAvailableDeckCount(nickname)
                            if (!alreadyExists && cards.isNotEmpty()) {
                                blocks.add(FlashcardBlock(deckName, cards))
                            }
                            processNext(index + 1)
                        }
                    }
                    .addOnFailureListener {
                        file.delete().addOnCompleteListener {
                            decrementAvailableDeckCount(nickname)
                            processNext(index + 1)
                        }
                    }
            }

            processNext(0)
        }
        .addOnFailureListener {
            onComplete()
        }
}

private fun decrementAvailableDeckCount(nickname: String) {
    FirebaseDatabase.getInstance()
        .getReference("users/$nickname/available_decks_count")
        .runTransaction(object : Transaction.Handler {
            override fun doTransaction(currentData: MutableData): Transaction.Result {
                val count = currentData.getValue(Long::class.java) ?: 0L
                currentData.value = (count - 1L).coerceAtLeast(0L)
                return Transaction.success(currentData)
            }

            override fun onComplete(
                error: DatabaseError?,
                committed: Boolean,
                currentData: DataSnapshot?
            ) = Unit
        })
}

private suspend fun animateSwipeOffset(
    start: Float,
    target: Float,
    durationMillis: Int,
    onFrame: (Float) -> Unit
) {
    if (start == target) return

    val startTime = withFrameNanos { it }
    val durationNanos = durationMillis * 1_000_000L

    while (true) {
        val frameTime = withFrameNanos { it }
        val progress = ((frameTime - startTime).toFloat() / durationNanos)
            .coerceIn(0f, 1f)
        val easedProgress = 1f - (1f - progress) * (1f - progress)
        onFrame(start + (target - start) * easedProgress)
        if (progress >= 1f) break
    }
}

fun getFileName(context: Context, uri: Uri): String {
    var result: String? = null
    if (uri.scheme == "content") {
        val cursor = context.contentResolver.query(uri, null, null, null, null)
        try {
            if (cursor != null && cursor.moveToFirst()) {
                val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (index != -1) result = cursor.getString(index)
            }
        } finally {
            cursor?.close()
        }
    }
    if (result == null) {
        result = uri.path
        val cut = result?.lastIndexOf('/') ?: -1
        if (cut != -1) result = result?.substring(cut + 1)
    }
    return result ?: "unknown_file"
}

enum class StudyMode { SWIPE, TILES, INPUT }

data class StudySession(
    val title: String,
    var cards: List<Flashcard>,
    val mode: StudyMode = StudyMode.SWIPE,
    val isErrorsOnly: Boolean = false,
    val sourceBlockName: String = title,
    var currentPosition: Int = 0,
    var deferredErrorCards: List<Flashcard> = emptyList()
) : Serializable {
    fun hasUnfinishedContent(): Boolean = when (mode) {
        StudyMode.SWIPE -> currentPosition < cards.size
        StudyMode.TILES -> currentPosition < cards.chunked(4).size
        StudyMode.INPUT -> currentPosition < cards.size
    }

    fun progressLabel(): String = when (mode) {
        StudyMode.SWIPE -> "карточка ${currentPosition + 1} из ${cards.size}"
        StudyMode.TILES -> "группа ${currentPosition + 1} из ${cards.chunked(4).size}"
        StudyMode.INPUT -> "карточка ${currentPosition + 1} из ${cards.size}"
    }
}

fun saveBlocksToStorage(context: Context, blocks: List<FlashcardBlock>, syncCloud: Boolean = true) {
    try {
        val file = File(context.filesDir, "flashcards_data.dat")
        ObjectOutputStream(file.outputStream()).use { it.writeObject(blocks.toList()) }
        if (syncCloud) {
            val uid = FirebaseAuth.getInstance().currentUser?.uid
            if (!uid.isNullOrBlank()) {
                FirebaseDatabase.getInstance().getReference("users/$uid/flashcards").setValue(blocks)
            }
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

fun createBackup(context: Context, outputStream: OutputStream) {
    try {
        ZipOutputStream(outputStream).use { zos ->
            val filesToBackup = context.filesDir.listFiles { _, name ->
                name == "flashcards_data.dat" || (name.startsWith("chat_") && name.endsWith(".dat"))
            }
            filesToBackup?.forEach { file ->
                zos.putNextEntry(ZipEntry(file.name))
                file.inputStream().use { it.copyTo(zos) }
                zos.closeEntry()
            }
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

fun restoreBackup(context: Context, inputStream: InputStream) {
    try {
        ZipInputStream(inputStream).use { zis ->
            var entry = zis.nextEntry
            while (entry != null) {
                if (entry.name == "flashcards_data.dat" || (entry.name.startsWith("chat_") && entry.name.endsWith(".dat"))) {
                    val file = File(context.filesDir, entry.name)
                    file.outputStream().use { fos ->
                        zis.copyTo(fos)
                    }
                }
                entry = zis.nextEntry
            }
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

@Suppress("UNCHECKED_CAST")
fun loadBlocksFromStorage(context: Context): List<FlashcardBlock>? {
    return try {
        val file = File(context.filesDir, "flashcards_data.dat")
        if (file.exists()) {
            ObjectInputStream(file.inputStream()).use { it.readObject() as? List<FlashcardBlock> }
        } else null
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

fun executeFullUserDeletion(context: Context, currentNickname: String, user: FirebaseUser?) {
    val db = FirebaseDatabase.getInstance()
    if (currentNickname.isNotBlank()) {
        db.getReference("friends/$currentNickname").addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val friendNicks = snapshot.children.mapNotNull { it.key }
                for (fNick in friendNicks) {
                    db.getReference("friends/$fNick/$currentNickname").removeValue()
                    db.getReference("friend_requests/$fNick/$currentNickname").removeValue()
                }

                db.getReference("users/$currentNickname").removeValue()
                db.getReference("friends/$currentNickname").removeValue()
                db.getReference("friend_requests/$currentNickname").removeValue()
                db.getReference("chat_inbox/$currentNickname").removeValue()
                db.getReference("notificationRequests/$currentNickname").removeValue()

                val storage = FirebaseStorage.getInstance(FIREBASE_STORAGE_BUCKET)
                deleteFirebaseStorageFolder(storage.reference.child("decks/$currentNickname")) {
                    deleteFirebaseStorageFolder(storage.reference.child("error_reports/$currentNickname")) {
                        if (user != null) {
                            user.delete().addOnCompleteListener {
                                performFullLocalCleanupAndRedirect(context)
                            }
                        } else {
                            performFullLocalCleanupAndRedirect(context)
                        }
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                user?.delete()
                performFullLocalCleanupAndRedirect(context)
            }
        })
    } else {
        user?.delete()
        performFullLocalCleanupAndRedirect(context)
    }
}

fun performFullLocalCleanupAndRedirect(context: Context) {
    val driveBackupManager = GoogleDriveBackupManager(context)
    val googleAuthManager = GoogleAuthManager(context)

    CoroutineScope(Dispatchers.Main).launch {
        // 1. Пытаемся удалить бэкап из Google Диска (appDataFolder)
        try {
            driveBackupManager.deleteCloudBackupIfExists()
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // 2. Очищаем все локальные SharedPreferences
        context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE).edit().clear().apply()
        context.getSharedPreferences(STUDY_PREFS, Context.MODE_PRIVATE).edit().clear().apply()
        context.getSharedPreferences("xp_prefs", Context.MODE_PRIVATE).edit().clear().apply()
        context.getSharedPreferences("xp_today_prefs", Context.MODE_PRIVATE).edit().clear().apply()
        context.getSharedPreferences("user_preferences", Context.MODE_PRIVATE).edit().clear().apply()

        // 3. Удаляем все локальные файлы из внутренней памяти (файлы колод, истории чатов)
        context.filesDir.listFiles()?.forEach { file ->
            try {
                file.delete()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        // 4. Сбрасываем сессию Credential Manager и Firebase, перенаправляем на AuthScreen
        try {
            googleAuthManager.signOut(context)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        Toast.makeText(context, "Аккаунт успешно удален", Toast.LENGTH_SHORT).show()

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        context.startActivity(intent)
    }
}

fun deleteFirebaseStorageFolder(storageRef: StorageReference, onComplete: () -> Unit) {
    storageRef.listAll().addOnSuccessListener { listResult ->
        val pending = listResult.items.size + listResult.prefixes.size
        if (pending == 0) {
            onComplete()
            return@addOnSuccessListener
        }
        var finished = 0
        val checkDone = {
            finished++
            if (finished >= pending) {
                onComplete()
            }
        }
        listResult.items.forEach { item ->
            item.delete().addOnCompleteListener { checkDone() }
        }
        listResult.prefixes.forEach { prefix ->
            deleteFirebaseStorageFolder(prefix) { checkDone() }
        }
    }.addOnFailureListener {
        onComplete()
    }
}
