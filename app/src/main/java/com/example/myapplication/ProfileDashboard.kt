package com.example.myapplication

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.AppTheme
import com.example.myapplication.ui.theme.LocalAppTheme
import com.google.firebase.database.*

@Composable
private fun profileAccent() = when (LocalAppTheme.current) {
    AppTheme.OBSIDIAN -> Color(0xFFFF639C)
    AppTheme.BLUE -> Color(0xFF80ADDA)
    AppTheme.PINK -> Color(0xFFB41159)
}

@Composable
internal fun Modifier.profileSelection(): Modifier {
    val accent = profileAccent()
    return background(Brush.linearGradient(listOf(accent.copy(.55f), accent.copy(.12f), accent.copy(.45f))))
        .border(1.dp, accent.copy(.58f), CircleShape)
}

@Composable
private fun Modifier.profilePanel(tint: Color, strength: Float = .24f): Modifier {
    val c = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(20.dp)
    val faint = c.onSurface.copy(.12f)
    return clip(shape).background(c.surface.copy(.68f))
        .drawWithCache {
            val radius = size.minDimension.coerceAtLeast(1f)
            val top = Brush.radialGradient(listOf(tint.copy(strength), tint.copy(0f)), Offset.Zero, radius * .95f)
            val bottom = Brush.radialGradient(listOf(tint.copy(strength), tint.copy(0f)),
                Offset(size.width, size.height), radius * .78f)
            onDrawBehind {
                drawRect(top)
                drawRect(bottom)
            }
        }.border(1.dp, Brush.linearGradient(listOf(tint.copy(.55f), faint, faint, tint.copy(.65f))), shape)
}

@Composable
private fun FriendsPill(nickname: String, compact: Boolean, onClick: () -> Unit) {
    val db = remember { FirebaseDatabase.getInstance() }
    var requests by remember(nickname) { mutableStateOf(false) }
    var count by remember(nickname) { mutableIntStateOf(0) }
    var names by remember(nickname) { mutableStateOf(emptyList<String>()) }
    DisposableEffect(nickname) {
        val friends = db.getReference("friends/$nickname")
        val pending = db.getReference("friend_requests/$nickname")
        val listListener = friends.observeProfile { snap ->
            count = snap.childrenCount.toInt()
            names = snap.children.take(3).mapNotNull { it.key }
        }
        val requestListener = pending.observeProfile { requests = it.exists() }
        onDispose {
            friends.removeEventListener(listListener)
            pending.removeEventListener(requestListener)
        }
    }
    val blue = LocalAppTheme.current == AppTheme.BLUE
    val gradient = if (blue) listOf(Color(0xFF3F709D), Color(0xFF264768))
        else listOf(Color(0xFFED3981), Color(0xFFCB095C), Color(0xFFE82678))
    Box {
        Row(Modifier.clip(CircleShape).background(Brush.linearGradient(gradient))
            .border(1.dp, Color.White.copy(.24f), CircleShape).clickable(onClick = onClick)
            .heightIn(min = 48.dp).padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Group, null, Modifier.size(21.dp), tint = Color.White)
            Spacer(Modifier.width(6.dp))
            Text("Друзья", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            if (compact && count > 0) {
                Text("  $count", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            } else if (names.isNotEmpty()) {
                Spacer(Modifier.width(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy((-7).dp)) {
                    names.forEach { name ->
                        key(name) {
                            var photo by remember { mutableStateOf("🐱") }
                            DisposableEffect(name) {
                                val ref = db.getReference("users/$name/avatar")
                                val listener = ref.observeProfile { photo = it.value as? String ?: "🐱" }
                                onDispose { ref.removeEventListener(listener) }
                            }
                            Box(Modifier.size(26.dp).background(Color(0xFF261733), CircleShape),
                                contentAlignment = Alignment.Center) { AvatarImage(photo, size = 24.dp) }
                        }
                    }
                    if (count > names.size) {
                        Text("+${count - names.size}", Modifier.background(Color(0xFF321A40), CircleShape)
                            .heightIn(min = 26.dp).padding(horizontal = 5.dp, vertical = 5.dp),
                            color = Color.White, fontSize = 11.sp, lineHeight = 16.sp)
                    }
                }
            }
        }
        if (requests) Box(Modifier.align(Alignment.TopEnd).size(12.dp)
            .background(Color.Red, CircleShape).border(1.dp, Color.White, CircleShape)
            .semantics { contentDescription = "Есть заявки в друзья" })
    }
}

private fun DatabaseReference.observeProfile(update: (DataSnapshot) -> Unit) =
    addValueEventListener(object : ValueEventListener {
        override fun onDataChange(snapshot: DataSnapshot) = update(snapshot)
        override fun onCancelled(error: DatabaseError) = Unit
    })

@Composable
private fun LevelRing(level: Int, xp: Int, next: Int, progress: Float, accent: Color) {
    Box(Modifier.widthIn(max = 144.dp).fillMaxWidth().aspectRatio(1f), contentAlignment = Alignment.Center) {
        val track = MaterialTheme.colorScheme.onSurface.copy(.10f)
        Canvas(Modifier.fillMaxSize().padding(6.dp)) {
            val width = 8.dp.toPx()
            drawCircle(track, style = Stroke(width))
            if (progress > 0) {
                val sweep = 360f * progress
                drawArc(accent.copy(.12f), -90f, sweep, false, style = Stroke(width * 2f, cap = StrokeCap.Round))
                drawArc(Brush.verticalGradient(listOf(lerp(accent, Color.White, .23f), accent,
                    lerp(accent, Color.Black, .12f))), -90f, sweep, false, style = Stroke(width, cap = StrokeCap.Round))
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Уровень", color = accent, fontSize = 12.sp, lineHeight = 15.sp, fontWeight = FontWeight.Bold)
            Text("$level", color = accent, fontWeight = FontWeight.ExtraBold, fontSize = 30.sp, lineHeight = 36.sp)
            Text("$xp / $next XP", Modifier.fillMaxWidth(.83f), textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp, lineHeight = 13.sp)
        }
    }
}

@Composable
private fun DailyStat(value: Int, total: Int, correct: Boolean, modifier: Modifier) {
    val c = MaterialTheme.colorScheme
    val tint = if (correct) c.tertiary else c.error
    val fraction = value.toFloat() / total.coerceAtLeast(1)
    Column(modifier.profilePanel(tint, .30f).padding(15.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("$value", Modifier.weight(1f), fontSize = 30.sp, lineHeight = 36.sp, color = tint,
                fontWeight = FontWeight.ExtraBold)
            Icon(if (correct) Icons.Default.LibraryAddCheck else Icons.Default.Error, null, tint = tint)
        }
        Text(if (correct) "Изучено за сутки" else "Ошибок за сутки",
            color = c.onSurfaceVariant, fontSize = 12.sp, lineHeight = 16.sp)
        Spacer(Modifier.weight(1f))
        Canvas(Modifier.fillMaxWidth().padding(top = 10.dp).height(28.dp)) {
            val w = size.width
            val h = size.height
            val track = c.onSurface.copy(.12f)
            if (correct) {
                val curve = Path().apply {
                    moveTo(0f, h * .9f)
                    cubicTo(w * .18f, h * .20f, w * .17f, h * 1.4f, w * .35f, h * .24f)
                }
                drawPath(curve, tint, style = Stroke(2.dp.toPx(), cap = StrokeCap.Round))
                drawCircle(tint, 3.dp.toPx(), Offset(w * .35f, h * .24f))
                val r = h * .42f
                val at = Offset(w - h / 2, h / 2)
                drawCircle(track, r, at, style = Stroke(3.dp.toPx()))
                drawArc(tint, -90f, 360f * fraction, false, at - Offset(r,r),
                    androidx.compose.ui.geometry.Size(2*r, 2*r), style = Stroke(3.dp.toPx(), cap = StrokeCap.Round))
            } else {
                val stroke = 7.dp.toPx()
                val start = Offset(stroke / 2, h - stroke / 2)
                val end = Offset(w - stroke / 2, start.y)
                drawLine(track, start, end, stroke, StrokeCap.Round)
                if (fraction > 0) drawLine(tint, start, start + (end - start) * fraction, stroke, StrokeCap.Round)
                listOf(.24f, .34f, .48f, .17f).forEachIndexed { index, bar ->
                    val x = w - (4 - index) * 6.dp.toPx()
                    drawLine(tint.copy(if (index in 1..2) .9f else .3f), Offset(x, h * .49f),
                        Offset(x, h * (.49f - bar)), 3.dp.toPx(), StrokeCap.Round)
                }
            }
        }
    }
}

@Composable
private fun Milestones(progress: Float, accent: Color) {
    val muted = MaterialTheme.colorScheme.onSurface.copy(.16f)
    Row(Modifier.fillMaxWidth().profilePanel(accent, .10f).padding(horizontal = 12.dp, vertical = 9.dp)
        .semantics { contentDescription = "Прогресс уровня ${(progress * 100).toInt()}%" },
        horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.WorkspacePremium, null, Modifier.size(21.dp), tint = accent)
        repeat(3) { index ->
            val fill = (progress * 3 - index).coerceIn(0f, 1f)
            Box(Modifier.weight(1f).height(7.dp).clip(CircleShape).background(muted)) {
                Box(Modifier.fillMaxWidth(fill).fillMaxHeight().background(accent, CircleShape))
            }
            Icon(Icons.Default.Stars, null, Modifier.size(20.dp),
                tint = if (fill >= 1f) Color(0xFFFFC45B) else muted)
        }
    }
}

@Composable
internal fun ProfileDashboard(
    nickname: String, shortId: String, avatar: String, xp: Int, streak: Int,
    learned: Int, wrong: Int, description: String, editing: Boolean,
    onFriends: () -> Unit, onAvatar: () -> Unit, onDescription: (String) -> Unit, onEdit: () -> Unit
) {
    val c = MaterialTheme.colorScheme
    val accent = profileAccent()
    val level = XpSystem.getLevel(xp)
    val base = XpSystem.getXpForLevel(level)
    val next = XpSystem.getXpForLevel(level + 1)
    val progress = ((xp - base).toFloat() / (next - base).coerceAtLeast(1)).coerceIn(0f, 1f)
    val fontScale = androidx.compose.ui.platform.LocalDensity.current.fontScale
    val compact = androidx.compose.ui.platform.LocalConfiguration.current.screenWidthDp / fontScale < 360f
    Column(Modifier.fillMaxSize().imePadding().verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalArrangement = Arrangement.spacedBy(6.dp), itemVerticalAlignment = Alignment.CenterVertically) {
            Text("Профиль", style = if (compact) MaterialTheme.typography.titleLarge
                else MaterialTheme.typography.headlineMedium)
            FriendsPill(nickname, compact, onFriends)
        }
        Row(Modifier.fillMaxWidth().profilePanel(accent, .16f).padding(if (compact) 12.dp else 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1.25f), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                val diameter = if (compact) 86.dp else 104.dp
                Box(Modifier.size(diameter).clickable(onClick = onAvatar), contentAlignment = Alignment.Center) {
                    Box(Modifier.fillMaxSize().border(2.dp, accent.copy(.48f), CircleShape).padding(6.dp)
                        .border(2.dp, accent, CircleShape), contentAlignment = Alignment.Center) {
                        AvatarImage(avatar, size = diameter - 16.dp)
                    }
                    Box(Modifier.align(Alignment.BottomEnd).offset(1.dp, 1.dp)
                        .size(32.dp).background(c.surface, CircleShape).glass(20, accent),
                        contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Edit, "Изменить аватар", Modifier.size(17.dp))
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(nickname + if (shortId.isBlank()) "" else " #$shortId", Modifier.weight(1f, fill = false),
                        fontWeight = FontWeight.Bold, fontSize = 17.sp, lineHeight = 21.sp)
                    Row(Modifier.glass(22, c.error).padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocalFireDepartment, "Серия дней", Modifier.size(16.dp), tint = c.error)
                        Text("$streak", color = c.error, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                LevelRing(level, xp, next, progress, accent)
                Spacer(Modifier.height(6.dp))
                Text("+${next - xp} XP до Ур. ${level + 1}", color = c.onSurfaceVariant,
                    fontSize = 12.sp, lineHeight = 16.sp, textAlign = TextAlign.Center)
            }
        }
        Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.WorkspacePremium, null, Modifier.size(21.dp), tint = accent)
            Text("Статистика за сутки", fontWeight = FontWeight.Bold, fontSize = 17.sp)
        }
        Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            DailyStat(learned, learned + wrong, true, Modifier.weight(1f).fillMaxHeight())
            DailyStat(wrong, learned + wrong, false, Modifier.weight(1f).fillMaxHeight())
        }
        Milestones(progress, accent)
        Box(Modifier.fillMaxWidth().profilePanel(accent).padding(horizontal = 16.dp, vertical = 12.dp)) {
            Icon(Icons.Default.Pets, null, Modifier.align(Alignment.TopEnd).offset((-42).dp, 10.dp)
                .rotate(18f).size(22.dp), tint = accent.copy(.15f))
            Icon(Icons.Default.Pets, null, Modifier.align(Alignment.BottomEnd).rotate(-24f).size(26.dp),
                tint = accent.copy(.16f))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("О себе", Modifier.weight(1f), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    GlassIconButton(onClick = onEdit) {
                        Icon(if (editing) Icons.Default.Check else Icons.Default.Edit,
                            if (editing) "Сохранить" else "Редактировать", Modifier.size(18.dp))
                    }
                }
                if (editing) {
                    OutlinedTextField(value = description, onValueChange = onDescription,
                        modifier = Modifier.fillMaxWidth(), colors = glassFieldColors(),
                        shape = RoundedCornerShape(16.dp), maxLines = 5,
                        placeholder = { Text("Напишите что-нибудь о себе...") })
                } else {
                    Text(description.ifBlank { "Здесь пока ничего нет. Расскажите о себе!" },
                        color = if (description.isBlank()) c.onSurfaceVariant else c.onSurface)
                    if (description.isBlank()) {
                        TextButton(onClick = onEdit, modifier = Modifier.glass(28),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)) {
                            Text("Добавить информацию", color = c.onSurface, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}
