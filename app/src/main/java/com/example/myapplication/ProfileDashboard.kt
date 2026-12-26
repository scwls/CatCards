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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.google.firebase.database.*
import com.example.myapplication.ui.theme.AppTheme
import com.example.myapplication.ui.theme.LocalAppTheme

@Composable
private fun Modifier.profilePanel(tint: Color, strength: Float = .06f): Modifier =
    deckPanel(tint = tint.copy(alpha = strength))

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
    val friendRequestsAvailableDesc = stringResource(R.string.friend_requests_available)
    val accent = MaterialTheme.colorScheme.primary
    Box {
        Row(Modifier.glass(17, accent).clickable(onClick = onClick)
            .heightIn(min = 48.dp).padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Group, null, Modifier.size(21.dp), tint = accent)
            Spacer(Modifier.width(6.dp))
            Text(stringResource(R.string.friends), color = accent, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            if (compact && count > 0) {
                Text("  $count", color = accent, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            } else if (names.isNotEmpty()) {
                Spacer(Modifier.width(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy((-7).dp)) {
                    names.forEach { name ->
                        key(name) {
                            var photo by remember { mutableStateOf<String?>(null) }
                            DisposableEffect(name) {
                                val ref = db.getReference("users/$name/avatar")
                                val listener = ref.observeProfile {
                                    photo = (it.value as? String)?.takeIf(String::isNotBlank) ?: "avatar_2"
                                }
                                onDispose { ref.removeEventListener(listener) }
                            }
                            Box(Modifier.size(26.dp)
                                .background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = .45f), CircleShape),
                                contentAlignment = Alignment.Center) {
                                photo?.let { AvatarImage(it, size = 24.dp) }
                            }
                        }
                    }
                    if (count > names.size) {
                        Text("+${count - names.size}", Modifier.background(MaterialTheme.colorScheme.secondaryContainer, CircleShape)
                            .heightIn(min = 26.dp).padding(horizontal = 5.dp, vertical = 5.dp),
                            color = MaterialTheme.colorScheme.onSecondaryContainer, fontSize = 11.sp, lineHeight = 16.sp)
                    }
                }
            }
        }
        if (requests) Box(Modifier.align(Alignment.TopEnd).size(12.dp)
            .background(Color.Red, CircleShape).border(1.dp, Color.White, CircleShape)
            .semantics { contentDescription = friendRequestsAvailableDesc })
    }
}

private fun DatabaseReference.observeProfile(update: (DataSnapshot) -> Unit) =
    addValueEventListener(object : ValueEventListener {
        override fun onDataChange(snapshot: DataSnapshot) = update(snapshot)
        override fun onCancelled(error: DatabaseError) = Unit
    })

@Composable
private fun StreakHelpPopup(streak: Int, onRestored: (() -> Unit)?, onDismiss: () -> Unit) {
    val gap = with(LocalDensity.current) { 8.dp.roundToPx() }
    val positionProvider = remember(gap) {
        object : PopupPositionProvider {
            override fun calculatePosition(
                anchorBounds: IntRect, windowSize: IntSize,
                layoutDirection: LayoutDirection, popupContentSize: IntSize
            ): IntOffset {
                val x = anchorBounds.left.coerceIn(gap,
                    (windowSize.width - popupContentSize.width - gap).coerceAtLeast(gap))
                val below = anchorBounds.bottom + gap
                val y = if (below + popupContentSize.height <= windowSize.height - gap) below
                    else (anchorBounds.top - popupContentSize.height - gap).coerceAtLeast(gap)
                return IntOffset(x, y)
            }
        }
    }
    Popup(popupPositionProvider = positionProvider, onDismissRequest = onDismiss,
        properties = PopupProperties(focusable = true)) {
        Column(Modifier.widthIn(min = 220.dp, max = 280.dp)
            .glass(17, MaterialTheme.colorScheme.primary)
            .background(Color.Black.copy(alpha = .12f), RoundedCornerShape(17.dp))
            .heightIn(max = 350.dp).verticalScroll(rememberScrollState())
            .padding(16.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(stringResource(R.string.streak_help_title), fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary)
            if (onRestored != null) StreakRestoreButton {
                onRestored()
                onDismiss()
            }
            Text(stringResource(R.string.streak_help_body, XpSystem.DAILY_STUDY_TARGET),
                style = MaterialTheme.typography.bodySmall)
            if (onRestored != null) {
                Text(stringResource(R.string.streak_paw_schedule),
                    style = MaterialTheme.typography.bodySmall)
                val (nextDay, nextPaws) = remember(streak) { StreakPawRewards.nextAfter(streak) }
                Text(stringResource(R.string.streak_paw_next, nextDay, nextPaws),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun LevelRing(level: Int, xp: Int, next: Int, progress: Float) {
    val levelColor = MaterialTheme.colorScheme.primary
    Box(Modifier.widthIn(max = 144.dp).fillMaxWidth().aspectRatio(1f), contentAlignment = Alignment.Center) {
        val track = MaterialTheme.colorScheme.onSurface.copy(.10f)
        Canvas(Modifier.fillMaxSize().padding(6.dp)) {
            val width = 8.dp.toPx()
            drawCircle(track, style = Stroke(width))
            if (progress > 0) {
                val sweep = 360f * progress
                drawArc(levelColor.copy(.12f), -90f, sweep, false, style = Stroke(width * 2f, cap = StrokeCap.Round))
                drawArc(levelColor, -90f, sweep, false, style = Stroke(width, cap = StrokeCap.Round))
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.level), color = levelColor, fontSize = 12.sp, lineHeight = 15.sp, fontWeight = FontWeight.Bold)
            Text("$level", color = levelColor, fontWeight = FontWeight.ExtraBold, fontSize = 30.sp, lineHeight = 36.sp)
            Text("$xp / $next XP", Modifier.fillMaxWidth(.83f), textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp, lineHeight = 13.sp)
        }
    }
}

@Composable
private fun DailyStat(value: Int, total: Int, correct: Boolean, modifier: Modifier) {
    val c = MaterialTheme.colorScheme
    val theme = LocalAppTheme.current
    val tint = when (theme) {
        AppTheme.BLUE -> if (correct) Color(0xFF8EBCEB) else Color(0xFFD997AE)
        AppTheme.OBSIDIAN -> if (correct) Color(0xFFC2ACED) else Color(0xFFF19BB0)
        AppTheme.PINK -> if (correct) Color(0xFF7651A7) else Color(0xFFB64168)
    }
    val fraction = (value.toFloat() / if (correct) 20 else total.coerceAtLeast(1)).coerceIn(0f, 1f)
    Column(modifier.profilePanel(tint, .075f).padding(15.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("$value", Modifier.weight(1f), fontSize = 30.sp, lineHeight = 36.sp, color = tint,
                fontWeight = FontWeight.ExtraBold)
            Icon(if (correct) Icons.Default.LibraryAddCheck else Icons.Default.Error, null, tint = tint)
        }
        Text(if (correct) stringResource(R.string.studied_today) else stringResource(R.string.mistakes_today),
            color = c.onSurfaceVariant, fontSize = 12.sp, lineHeight = 16.sp)
        Spacer(Modifier.weight(1f))
        Canvas(Modifier.fillMaxWidth().padding(top = 10.dp).height(28.dp)) {
            val w = size.width
            val h = size.height
            val track = c.onSurface.copy(.12f)
            fun curveY(fraction: Float) = h * if (correct) fraction else 1f - fraction
            val curve = Path().apply {
                moveTo(0f, curveY(.9f))
                cubicTo(w * .18f, curveY(.20f), w * .17f, curveY(1.4f), w * .35f, curveY(.24f))
            }
            drawPath(curve, tint, style = Stroke(2.dp.toPx(), cap = StrokeCap.Round))
            drawCircle(tint, 3.dp.toPx(), Offset(w * .35f, curveY(.24f)))
            if (correct) {
                val r = h * .42f
                val at = Offset(w - h / 2, h / 2)
                drawCircle(track, r, at, style = Stroke(3.dp.toPx()))
                if (fraction >= 1f) {
                    drawCircle(tint, r, at, style = Stroke(3.dp.toPx()))
                } else if (fraction > 0f) {
                    drawArc(tint, -90f, 360f * fraction, false, at - Offset(r,r),
                        androidx.compose.ui.geometry.Size(2*r, 2*r), style = Stroke(3.dp.toPx(), cap = StrokeCap.Butt))
                }
            }
        }
    }
}

@Composable
private fun StreakRewardProgress(streak: Int, accent: Color) {
    val (target, paws) = StreakPawRewards.nextAfter(streak)
    val remaining = target - streak
    Column(Modifier.fillMaxWidth().profilePanel(accent, .025f).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(Icons.Default.LocalFireDepartment, null, Modifier.size(20.dp), tint = accent)
            Text(pluralStringResource(R.plurals.streak_reward_remaining, remaining, remaining),
                Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
            Text("+$paws", fontWeight = FontWeight.Bold)
            CurrencyIcon(Modifier.size(22.dp), stringResource(R.string.currency_balance, paws))
        }
        Box(Modifier.fillMaxWidth().height(6.dp).clip(CircleShape)
            .background(MaterialTheme.colorScheme.onSurface.copy(.16f))) {
            Box(Modifier.fillMaxWidth((streak.toFloat() / target).coerceIn(0f, 1f))
                .fillMaxHeight().background(accent, CircleShape))
        }
    }
}

@Composable
internal fun ProfileDashboard(
    nickname: String, shortId: String, avatar: String, xp: Int, streak: Int,
    learned: Int, wrong: Int, description: String, editing: Boolean,
    onFriends: () -> Unit, onAvatar: () -> Unit, onDescription: (String) -> Unit, onEdit: () -> Unit,
    onBack: (() -> Unit)? = null, onMessage: (() -> Unit)? = null, onSendDeck: (() -> Unit)? = null,
    presence: PresenceInfo? = null, currencyBalance: Int = 0,
    onStreakRestored: (() -> Unit)? = null, streakBroken: Boolean = false
) {
    val c = MaterialTheme.colorScheme
    val accent = appAccents().profile
    val level = XpSystem.getLevel(xp)
    val base = XpSystem.getXpForLevel(level)
    val next = XpSystem.getXpForLevel(level + 1)
    val progress = ((xp - base).toFloat() / (next - base).coerceAtLeast(1)).coerceIn(0f, 1f)
    val fontScale = androidx.compose.ui.platform.LocalDensity.current.fontScale
    val compact = androidx.compose.ui.platform.LocalConfiguration.current.screenWidthDp / fontScale < 360f
    var showStreakHelp by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().imePadding().verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
            verticalArrangement = Arrangement.spacedBy(6.dp), itemVerticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (onBack != null) {
                    GlassIconButton(onClick = onBack, shape = RoundedCornerShape(17.dp)) {
                        GlassIcon(Icons.Default.Close, stringResource(R.string.close_profile),
                            tint = c.primary)
                    }
                    Spacer(Modifier.width(8.dp))
                }
                DeckHeading(stringResource(R.string.profile))
            }
            Row(verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (onBack == null) CurrencyBadge(currencyBalance)
                if (onBack == null) FriendsPill(nickname, compact, onFriends)
            }
        }
        FlowRow(Modifier.fillMaxWidth().profilePanel(accent, .04f).padding(if (compact) 12.dp else 16.dp),
            maxItemsInEachRow = if (compact) 1 else 2,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp), itemVerticalAlignment = Alignment.CenterVertically) {
            Column(if (compact) Modifier.fillMaxWidth() else Modifier.weight(1.25f), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                val diameter = if (compact) 86.dp else 104.dp
                Box(Modifier.size(diameter).then(if (onBack == null) Modifier.clickable(onClick = onAvatar) else Modifier), contentAlignment = Alignment.Center) {
                    Box(Modifier.fillMaxSize().border(2.dp, c.primary.copy(.48f), CircleShape).padding(6.dp)
                        .border(2.dp, c.primary, CircleShape), contentAlignment = Alignment.Center) {
                        AvatarImage(avatar, size = diameter - 16.dp)
                    }
                    if (onBack == null) Box(Modifier.align(Alignment.BottomEnd).offset(1.dp, 1.dp)
                        .size(32.dp).background(c.surface, CircleShape).glass(20, accent),
                        contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Edit, stringResource(R.string.change_avatar), Modifier.size(17.dp))
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(nickname + if (shortId.isBlank()) "" else " #$shortId", Modifier.weight(1f, fill = false),
                        fontWeight = FontWeight.Bold, fontSize = 17.sp, lineHeight = 21.sp)
                    Box {
                        val fireColor = if (streakBroken) c.onSurfaceVariant else c.error
                        Row(Modifier.glass(22, fireColor)
                            .clickable(role = Role.Button) { showStreakHelp = true }
                            .padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocalFireDepartment, stringResource(R.string.day_streak), Modifier.size(16.dp), tint = fireColor)
                            Text("$streak", color = fireColor, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        if (showStreakHelp) StreakHelpPopup(streak, onStreakRestored) { showStreakHelp = false }
                    }
                }
                if (onBack != null && presence != null) PresenceText(presence)
            }
            Column(if (compact) Modifier.fillMaxWidth() else Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                LevelRing(level, xp, next, progress)
                if (onBack == null) {
                    Spacer(Modifier.height(6.dp))
                    Text(stringResource(R.string.xp_to_next_level, next - xp, level + 1), color = c.onSurfaceVariant,
                        fontSize = 12.sp, lineHeight = 16.sp, textAlign = TextAlign.Center)
                }
            }
        }
        Row(Modifier.padding(top = 6.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.WorkspacePremium, null, Modifier.size(21.dp), tint = accent)
            Text(stringResource(R.string.daily_statistics), fontWeight = FontWeight.Bold, fontSize = 17.sp)
        }
        if (compact) {
            DailyStat(learned, learned + wrong, true, Modifier.fillMaxWidth())
            DailyStat(wrong, learned + wrong, false, Modifier.fillMaxWidth())
        } else {
            Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                DailyStat(learned, learned + wrong, true, Modifier.weight(1f).fillMaxHeight())
                DailyStat(wrong, learned + wrong, false, Modifier.weight(1f).fillMaxHeight())
            }
        }
        if (onBack == null) StreakRewardProgress(streak, appAccents().reward)
        Box(Modifier.fillMaxWidth().profilePanel(appAccents().decks).padding(horizontal = 16.dp, vertical = 12.dp)) {
            Icon(Icons.Default.Pets, null, Modifier.align(Alignment.TopEnd).offset((-42).dp, 10.dp)
                .rotate(18f).size(22.dp), tint = accent.copy(.15f))
            Icon(Icons.Default.Pets, null, Modifier.align(Alignment.BottomEnd).rotate(-24f).size(26.dp),
                tint = accent.copy(.16f))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.about_me), Modifier.weight(1f), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    if (onBack == null) GlassIconButton(onClick = onEdit) {
                        Icon(if (editing) Icons.Default.Check else Icons.Default.Edit,
                            if (editing) stringResource(R.string.label_save) else stringResource(R.string.edit), Modifier.size(18.dp))
                    }
                }
                if (editing && onBack == null) {
                    OutlinedTextField(value = description, onValueChange = onDescription,
                        modifier = Modifier.fillMaxWidth(), colors = glassFieldColors(),
                        shape = RoundedCornerShape(20.dp), maxLines = 5,
                        placeholder = { Text(stringResource(R.string.write_about_yourself)) })
                } else {
                    Text(description.ifBlank { if (onBack == null) stringResource(R.string.nothing_here_tell_about_yourself) else stringResource(R.string.user_has_not_told_about_themselves) },
                        color = if (description.isBlank()) c.onSurfaceVariant else c.onSurface)
                    if (description.isBlank() && onBack == null) {
                        TextButton(onClick = onEdit, modifier = Modifier.glass(28),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)) {
                            Text(stringResource(R.string.add_information), color = c.onSurface, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
        if (onMessage != null && onSendDeck != null) {
            FlowRow(Modifier.fillMaxWidth(), maxItemsInEachRow = if (compact) 1 else 2,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                GlassButton(onClick = onMessage, shape = RoundedCornerShape(17.dp),
                    modifier = if (compact) Modifier.fillMaxWidth() else Modifier.weight(1f)) {
                    Text(stringResource(R.string.write_message), textAlign = TextAlign.Center)
                }
                GlassOutlinedButton(onClick = onSendDeck, shape = RoundedCornerShape(17.dp),
                    modifier = if (compact) Modifier.fillMaxWidth() else Modifier.weight(1f)) {
                    Text(stringResource(R.string.send_deck), textAlign = TextAlign.Center)
                }
            }
        }
    }
}
