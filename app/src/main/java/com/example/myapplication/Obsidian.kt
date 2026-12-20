package com.example.myapplication

import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.stateDescription
import com.example.myapplication.ui.theme.AppTheme
import com.example.myapplication.ui.theme.LocalAppTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun Modifier.glass(radius: Int = 24, accent: Color = Color.Transparent): Modifier =
    crystal(RoundedCornerShape(radius.dp), accent)

// Use on top-level panels only. Nested controls must leave the parent visible.
@Composable
internal fun Modifier.lens(radius: Int = 24, accent: Color = Color.Transparent): Modifier =
    clip(RoundedCornerShape(radius.dp)).refractedBackground(radius.dp).glass(radius, accent)

@Composable
internal fun Modifier.dialogGlass(): Modifier =
    clip(RoundedCornerShape(28.dp)).background(MaterialTheme.colorScheme.surface.copy(.94f)).glass(28)

@Composable
private fun Modifier.crystal(shape: Shape, accent: Color, fill: Color? = null): Modifier {
    val c = MaterialTheme.colorScheme
    val light = c.background.luminance() > .5f
    val tint = if (accent == Color.Transparent) c.primary else accent
    val rim = Brush.linearGradient(
        0f to c.onSurface.copy(.32f), .38f to tint.copy(.14f),
        .7f to c.onSurface.copy(.08f), 1f to tint.copy(.30f)
    )
    val body = fill ?: if (light) c.surface.copy(.31f) else c.surfaceVariant.copy(.29f)
    return clip(shape).background(body)
        .background(if (accent == Color.Transparent || fill != null) Color.Transparent else tint.copy(.055f))
        .border(.8.dp, rim, shape)
}

@Composable
internal fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    colors: CardColors = CardDefaults.cardColors(),
    elevation: CardElevation = CardDefaults.cardElevation(),
    border: BorderStroke? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val c = MaterialTheme.colorScheme
    val base = colors.containerColor
    val fill = when (base) {
        c.surface -> base.copy(.89f)
        c.surfaceVariant, c.surfaceVariant.copy(.72f) -> c.surfaceVariant.copy(.30f)
        else -> base.copy(alpha = base.alpha * .83f)
    }
    val panel = if (base == c.surfaceVariant.copy(.72f)) {
        modifier.clip(shape).refractedBackground(22.dp)
    } else modifier
    Card(panel.crystal(shape, c.primary, fill), shape = shape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent, contentColor = c.onSurface),
        elevation = elevation, border = border, content = content)
}

@Composable
internal fun GlassIcon(
    imageVector: ImageVector, contentDescription: String?,
    modifier: Modifier = Modifier, tint: Color = LocalContentColor.current
) {
    Icon(imageVector, contentDescription, modifier, tint)
}

@Composable
internal fun GlassIconButton(
    onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true,
    content: @Composable () -> Unit
) {
    IconButton(onClick, modifier, enabled = enabled) {
        Box(Modifier.size(38.dp).glass(22), contentAlignment = Alignment.Center) { content() }
    }
}

@Composable
internal fun GlassButton(
    onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit
) {
    val fill = if (enabled) colors.containerColor.copy(.91f) else colors.disabledContainerColor
    Button(onClick, modifier.crystal(CircleShape, colors.containerColor, fill), enabled = enabled,
        colors = colors.copy(containerColor = Color.Transparent, disabledContainerColor = Color.Transparent),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 11.dp),
        interactionSource = interactionSource, content = content)
}

@Composable
internal fun GlassOutlinedButton(
    onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    OutlinedButton(onClick, modifier.glass(40), enabled = enabled, border = null,
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 11.dp), content = content)
}

@Composable
internal fun ThemePicker(theme: AppTheme, select: (AppTheme) -> Unit) {
    val c = MaterialTheme.colorScheme
    Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        AppTheme.entries.forEach { option ->
            val selected = option == theme
            val preview = Brush.linearGradient(listOf(option.glow,
                if (option == AppTheme.PINK) Color(0xFFFFEDF8) else Color(0xFF080B19)))
            Row(Modifier.fillMaxWidth().glass(22, option.glow)
                .then(if (selected) Modifier.border(1.5.dp, c.primary, RoundedCornerShape(22.dp)) else Modifier)
                .selectable(selected, role = Role.RadioButton) { select(option) }.padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(50.dp).clip(RoundedCornerShape(16.dp)).background(preview).padding(7.dp)) {
                    Box(Modifier.fillMaxWidth().height(15.dp).glass(6, option.glow))
                    Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(12.dp).glass(8, option.glow))
                }
                Text(option.title, Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                if (selected) GlassIcon(Icons.Default.CheckCircle, null, tint = c.primary)
                else Box(Modifier.size(21.dp).border(1.dp, c.outline, CircleShape))
            }
        }
    }
}

@Composable
internal fun AppDock(tab: MainTab, unread: Boolean, select: (MainTab) -> Unit) {
    val c = MaterialTheme.colorScheme
    Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(Modifier.weight(1f).crystal(CircleShape, c.primary, c.surface.copy(.64f)).padding(5.dp)) {
            listOf(
                Triple(MainTab.PROFILE, "Профиль", Icons.Default.Person),
                Triple(MainTab.DECKS, "Колоды", Icons.Default.ViewCarousel),
                Triple(MainTab.SETTINGS, "Настройки", Icons.Default.Settings)
            ).forEach { (page, label, icon) ->
                val active = tab == page
                val tint = if (active) c.primary else c.onSurfaceVariant
                Column(Modifier.weight(1f).clip(CircleShape)
                    .then(when {
                        active && page == MainTab.PROFILE -> Modifier.profileSelection()
                        active -> Modifier.crystal(CircleShape, c.primary, c.primary.copy(.13f))
                        else -> Modifier
                    })
                    .clickable { select(page) }.padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    GlassIcon(icon, null, Modifier.size(23.dp), tint)
                    Text(label, color = tint, fontSize = 10.sp, lineHeight = 16.sp, maxLines = 1)
                }
            }
        }
        Box(Modifier.size(56.dp).crystal(CircleShape, c.primary, c.surface.copy(.64f)).clickable { select(MainTab.CHAT) },
            contentAlignment = Alignment.Center) {
            GlassIcon(Icons.Default.ChatBubble, "Чат", tint = if (tab == MainTab.CHAT) c.primary else c.onSurfaceVariant)
            if (unread) Box(Modifier.offset(11.dp, (-11).dp).size(9.dp).background(c.error, CircleShape))
        }
    }
}

@Composable
internal fun Brand() {
    Image(painterResource(R.drawable.catcards), null, Modifier.size(46.dp).glass(16).padding(3.dp).clip(RoundedCornerShape(13.dp)))
}

@Composable
internal fun DirectionSwitch(originalSelected: Boolean, onSwitch: () -> Unit) {
    val c = MaterialTheme.colorScheme
    val dot = when (LocalAppTheme.current) {
        AppTheme.OBSIDIAN -> Color(0xFFFFB4A2)
        else -> c.primary
    }
    val ink = c.onSurface
    val rim = Brush.verticalGradient(listOf(ink.copy(.20f), ink.copy(.07f), ink.copy(.12f)))
    Row(
        Modifier.minimumInteractiveComponentSize().clip(CircleShape)
            .background(Brush.verticalGradient(0f to ink.copy(.13f), .13f to ink.copy(.055f), 1f to ink.copy(.045f)))
            .border(1.dp, rim, CircleShape)
            .semantics { stateDescription = if (originalSelected) "Оригинал" else "Перевод" }
            .clickable(role = Role.Button, onClickLabel = "Сменить направление", onClick = onSwitch)
            .padding(horizontal = 12.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            Box(Modifier.size(5.dp).background(if (originalSelected) dot else Color.Transparent, CircleShape))
            Text("Оригинал", color = ink.copy(if (originalSelected) 1f else .55f),
                fontSize = 11.sp, lineHeight = 14.sp, fontWeight = FontWeight.Bold)
        }
        Box(Modifier.size(22.dp).background(ink.copy(.075f), CircleShape)
            .border(1.dp, ink.copy(.12f), CircleShape), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.SwapHoriz, null, Modifier.size(16.dp), tint = ink)
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("Перевод", color = ink.copy(if (originalSelected) .55f else 1f),
                fontSize = 11.sp, lineHeight = 14.sp, fontWeight = FontWeight.Bold)
            Box(Modifier.size(5.dp).background(if (originalSelected) Color.Transparent else dot, CircleShape))
        }
    }
}

@Composable
internal fun Counters(labels: List<String>, values: List<Int>, study: Boolean = false) {
    val c = MaterialTheme.colorScheme
    Row(Modifier.fillMaxWidth().lens().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        labels.forEachIndexed { index, label ->
            if (index > 0) Box(Modifier.width(1.dp).height(32.dp).background(c.onSurface.copy(.12f)))
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                val color = when {
                    study && index == 0 -> c.error
                    study && index == 2 -> c.tertiary
                    else -> c.onSurface
                }
                Text(values[index].toString().padStart(2, '0'), color = color, fontSize = 23.sp,
                    fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                Text(label, fontSize = 11.sp, lineHeight = 17.sp, color = c.onSurfaceVariant)
            }
        }
    }
}

internal fun studyScores(cards: List<Flashcard>) =
    listOf(cards.count { it.isKnown == false }, cards.size, cards.count { it.isKnown == true })

@Composable
internal fun StudyHeader(mode: String, scores: List<Int>, xp: Int, back: () -> Unit) {
    val c = MaterialTheme.colorScheme
    BoxWithConstraints(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)) {
        val compact = maxHeight < 540.dp
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = back, modifier = Modifier.glass(30)) { Text("← Назад") }
                Spacer(Modifier.weight(1f))
                Text(mode, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp, fontSize = 14.sp)
                Spacer(Modifier.weight(1f))
                Text("$xp XP", Modifier.glass(24).padding(horizontal = 12.dp, vertical = 7.dp), fontSize = 12.sp, color = c.primary, fontFamily = FontFamily.Monospace)
            }
            if (!compact) {
                Spacer(Modifier.height(12.dp))
                Counters(listOf("Неверно", "Всего", "Верно"),
                    scores, true)
            }
        }
    }
}

private fun deckCount(n: Int, one: String, few: String, many: String): String = when {
    n % 100 in 11..14 -> many
    n % 10 == 1 -> one
    n % 10 in 2..4 -> few
    else -> many
}

@Composable
internal fun DeckSummary(block: FlashcardBlock, index: Int, modifier: Modifier = Modifier) {
    val c = MaterialTheme.colorScheme
    val light = LocalAppTheme.current == AppTheme.PINK
    val accent = when (index % 3) {
        0 -> if (LocalAppTheme.current == AppTheme.BLUE) c.primary else Color(0xFFEB8ABA)
        1 -> Color(0xFF99D683)
        else -> Color(0xFFEBB8CE)
    }
    val shape = RoundedCornerShape(24.dp)
    val wordCount = block.cards.size
    var correct = 0
    var wrong = 0
    for (card in block.cards) {
        when (card.isKnown) {
            true -> correct++
            false -> wrong++
            null -> Unit
        }
    }
    val progress = correct.toFloat() / wordCount.coerceAtLeast(1)
    val edge = Brush.verticalGradient(listOf(c.onSurface.copy(.18f), c.onSurface.copy(.08f), c.onSurface.copy(.13f)))
    Column(
        modifier.background(Brush.verticalGradient(listOf(
            lerp(c.background, c.onSurface, if (light) .03f else .075f).copy(.80f),
            c.background.copy(.76f), c.surface.copy(.92f)
        )), shape).border(1.dp, edge, shape).padding(horizontal = 20.dp, vertical = 18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(Modifier.size(10.dp).drawWithCache {
                val glow = Brush.radialGradient(listOf(accent.copy(.48f), accent.copy(0f)), Offset(size.width / 2, size.height / 2), 18.dp.toPx())
                onDrawBehind {
                    drawCircle(glow, 18.dp.toPx())
                    drawCircle(accent)
                }
            })
            Text(block.name, Modifier.weight(1f), fontSize = 16.sp, lineHeight = 21.sp,
                fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Row(Modifier.background(c.onSurface.copy(.09f), CircleShape)
                .border(1.dp, c.onSurface.copy(.10f), CircleShape)
                .padding(horizontal = 10.dp, vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("$wordCount", fontFamily = FontFamily.Monospace, fontSize = 12.sp,
                    fontWeight = FontWeight.Bold, lineHeight = 17.sp)
                Text(" " + deckCount(wordCount, "слово", "слова", "слов"), fontSize = 11.sp,
                    lineHeight = 17.sp, color = c.onSurface.copy(.8f))
            }
        }
        Spacer(Modifier.height(14.dp))
        Box(Modifier.fillMaxWidth().height(6.dp).clip(CircleShape)
            .background(Color.Black.copy(if (light) .09f else .46f))
            .border(.5.dp, c.onSurface.copy(.05f), CircleShape).padding(2.dp)
            .semantics { progressBarRangeInfo = ProgressBarRangeInfo(progress, 0f..1f) }) {
            if (correct > 0) {
                Box(Modifier.fillMaxWidth(progress).fillMaxHeight().background(
                    Brush.horizontalGradient(listOf(accent, lerp(accent, c.onSurface, .42f))), CircleShape))
            }
        }
        Spacer(Modifier.height(12.dp))
        if (correct + wrong == 0) {
            Text("Новая колода", color = if (light) c.primary else accent, fontSize = 12.sp,
                lineHeight = 17.sp, fontWeight = FontWeight.Bold)
        } else {
            val errors = deckCount(wrong, "ошибка", "ошибки", "ошибок")
            Text("✓ $correct верно • ${wrong.toString().padStart(2, '0')} $errors",
                color = c.onSurface.copy(.76f), fontSize = 12.sp, lineHeight = 17.sp)
        }
    }
}

// Keep the list sharp above the dock. Only the strip under the dock needs a blur pass.
@Composable
internal fun Modifier.frostDock(height: Dp): Modifier {
    if (height <= 0.dp || android.os.Build.VERSION.SDK_INT < 31) return this
    val scene = rememberGraphicsLayer()
    val strip = rememberGraphicsLayer()
    val density = androidx.compose.ui.platform.LocalDensity.current
    val effect = androidx.compose.runtime.remember(density) {
        val radius = with(density) { 9.dp.toPx() }
        BlurEffect(radius, radius, TileMode.Clamp)
    }
    return drawWithContent {
        val h = height.roundToPx().coerceIn(1, size.height.toInt().coerceAtLeast(1))
        val top = size.height - h
        scene.record { this@drawWithContent.drawContent() }
        drawLayer(scene)
        strip.renderEffect = effect
        strip.record(size = IntSize(size.width.toInt(), h)) {
            translate(top = -top) { drawLayer(scene) }
        }
        translate(top = top) {
            // Match the two independent dock surfaces, leaving the gap and margins clear.
            val inset = 12.dp.toPx()
            val chatRadius = 28.dp.toPx()
            val mid = h / 2f
            val chatX = if (layoutDirection == androidx.compose.ui.unit.LayoutDirection.Ltr)
                size.width - inset - chatRadius else inset + chatRadius
            val left = if (chatX > size.width / 2) inset else inset + 64.dp.toPx()
            val right = if (chatX > size.width / 2) size.width - inset - 64.dp.toPx() else size.width - inset
            val mask = Path().apply {
                addRoundRect(RoundRect(left, inset, right, h - inset, CornerRadius(mid - inset)))
                addOval(androidx.compose.ui.geometry.Rect(Offset(chatX, mid), chatRadius))
            }
            clipPath(mask) { drawLayer(strip) }
        }
    }
}

@Composable
internal fun glassFieldColors(): TextFieldColors {
    val c = MaterialTheme.colorScheme
    return OutlinedTextFieldDefaults.colors(
        focusedContainerColor = c.primaryContainer.copy(.36f),
        unfocusedContainerColor = c.surface.copy(.48f),
        focusedBorderColor = c.primary,
        unfocusedBorderColor = c.onSurface.copy(.36f),
        unfocusedLabelColor = c.onSurfaceVariant
    )
}

@Composable
internal fun StreakBadge(count: Int) {
    val c = MaterialTheme.colorScheme
    Row(Modifier.glass(24, c.primary).padding(horizontal = 10.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
        GlassIcon(Icons.Default.LocalFireDepartment, null, Modifier.size(19.dp), c.primary)
        Text(count.toString(), color = c.primary, fontWeight = FontWeight.Bold)
    }
}
