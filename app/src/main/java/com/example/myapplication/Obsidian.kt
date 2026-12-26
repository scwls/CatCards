package com.example.myapplication

import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.stateDescription
import com.example.myapplication.ui.theme.AppTheme
import com.example.myapplication.ui.theme.LocalAppTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudQueue
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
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

internal class AppAccents(
    val decks: Color, val profile: Color, val chat: Color, val reward: Color, val settings: Color
) {
    private val deckColors = listOf(decks, reward, profile, settings)
    fun deck(index: Int) = deckColors[index % deckColors.size]
}

private val obsidianAccents = AppAccents(
    Color(0xFFFF91BD), Color(0xFFC0A1FF), Color(0xFF69DFCE), Color(0xFFFFB876), Color(0xFF91BEFF)
)
private val blueAccents = AppAccents(
    Color(0xFF80CAFF), Color(0xFFABA8FF), Color(0xFF64E2CC), Color(0xFFFFCD81), Color(0xFFFFA99B)
)

private val pinkAccents = AppAccents(
    Color(0xFFA71757), Color(0xFF73399F), Color(0xFF006E69), Color(0xFF974308), Color(0xFF3659A6)
)

@Composable
internal fun appAccents() = when (LocalAppTheme.current) {
    AppTheme.OBSIDIAN -> obsidianAccents
    AppTheme.BLUE -> blueAccents
    AppTheme.PINK -> pinkAccents
}

@Composable
internal fun Modifier.glass(radius: Int = 24, accent: Color = Color.Transparent): Modifier =
    crystal(RoundedCornerShape(radius.dp), accent)

// Use on top-level panels only. Nested controls must leave the parent visible.
@Composable
internal fun Modifier.lens(radius: Int = 24, accent: Color = Color.Transparent): Modifier =
    clip(RoundedCornerShape(radius.dp)).refractedBackground(radius.dp).glass(radius, accent)

@Composable
internal fun Modifier.dialogGlass(): Modifier =
    deckPanel(solid = true)

@Composable
internal fun Modifier.deckPanel(
    shape: Shape = RoundedCornerShape(24.dp),
    tint: Color = Color.Transparent,
    solid: Boolean = false,
    outline: BorderStroke? = null
): Modifier {
    val c = MaterialTheme.colorScheme
    val edge = Brush.verticalGradient(listOf(
        c.onSurface.copy(.18f), c.onSurface.copy(.08f), c.onSurface.copy(.13f)
    ))
    val body = Brush.verticalGradient(listOf(
        if (LocalAppTheme.current == AppTheme.PINK) Color.White.copy(.94f)
        else lerp(c.background, c.onSurface, .075f).copy(.80f),
        c.background.copy(.76f), c.surface.copy(.92f)
    ))
    val panel = clip(shape)
    return (if (solid) panel.background(c.background) else panel)
        .background(body).background(tint)
        .border(outline ?: BorderStroke(1.dp, edge), shape)
}

@Composable
private fun DeckDot(accent: Color) {
    Box(Modifier.size(10.dp).drawWithCache {
        val glow = Brush.radialGradient(listOf(accent.copy(.48f), accent.copy(0f)), Offset(size.width / 2, size.height / 2), 18.dp.toPx())
        onDrawBehind {
            drawCircle(glow, 18.dp.toPx())
            drawCircle(accent)
        }
    })
}

@Composable
internal fun DeckHeading(
    title: String, modifier: Modifier = Modifier,
    accent: Color = MaterialTheme.colorScheme.primary
) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        DeckDot(accent)
        Text(title, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
internal fun DeckTabs(modifier: Modifier = Modifier, shape: Shape = CircleShape, content: @Composable RowScope.() -> Unit) {
    Row(modifier.fillMaxWidth().selectableGroup().deckPanel(shape).padding(4.dp),
        verticalAlignment = Alignment.CenterVertically, content = content)
}

@Composable
internal fun RowScope.DeckTab(
    selected: Boolean, onClick: () -> Unit, enabled: Boolean = true,
    shape: Shape = CircleShape,
    content: @Composable RowScope.() -> Unit
) {
    val c = MaterialTheme.colorScheme
    val highlight = if (selected) Modifier.crystal(shape, c.primary, c.primary.copy(.13f)) else Modifier
    Row(Modifier.weight(1f).clip(shape).then(highlight)
        .selectable(selected, enabled = enabled, role = Role.Tab, onClick = onClick)
        .heightIn(min = 40.dp).padding(horizontal = 3.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
        CompositionLocalProvider(
            LocalContentColor provides if (selected) c.primary else c.onSurfaceVariant
        ) { content() }
    }
}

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
    shape: Shape = RoundedCornerShape(24.dp),
    tint: Color = Color.Transparent,
    solid: Boolean = false,
    border: BorderStroke? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val c = MaterialTheme.colorScheme
    Column(modifier.deckPanel(shape, tint, solid, outline = border)) {
        CompositionLocalProvider(LocalContentColor provides c.onSurface) {
            content()
        }
    }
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
    shape: Shape = CircleShape,
    content: @Composable () -> Unit
) {
    IconButton(onClick, modifier, enabled = enabled) {
        Box(Modifier.size(38.dp).crystal(shape, Color.Transparent), contentAlignment = Alignment.Center) { content() }
    }
}

@Composable
internal fun GlassButton(
    onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    interactionSource: MutableInteractionSource? = null,
    shape: Shape = CircleShape,
    content: @Composable RowScope.() -> Unit
) {
    val fill = if (enabled) colors.containerColor.copy(.91f) else colors.disabledContainerColor
    Button(onClick, modifier.crystal(shape, colors.containerColor, fill), shape = shape, enabled = enabled,
        colors = colors.copy(containerColor = Color.Transparent, disabledContainerColor = Color.Transparent),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 11.dp),
        interactionSource = interactionSource, content = content)
}

@Composable
internal fun GlassOutlinedButton(
    onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true,
    shape: Shape = CircleShape,
    content: @Composable RowScope.() -> Unit
) {
    OutlinedButton(onClick, modifier.crystal(shape, Color.Transparent), shape = shape, enabled = enabled, border = null,
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 11.dp), content = content)
}

@Composable
internal fun ThemePicker(theme: AppTheme, select: (AppTheme) -> Unit) {
    val c = MaterialTheme.colorScheme
    Column(Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        AppTheme.entries.forEach { option ->
            val selected = option == theme
            val preview = if (option == AppTheme.PINK) {
                Brush.verticalGradient(listOf(Color(0xFFFF90C1), Color(0xFFFFF2F8), Color(0xFFFF9DC8)))
            } else Brush.linearGradient(listOf(option.glow, Color(0xFF080B19)))
            Row(Modifier.fillMaxWidth().glass(21, option.glow)
                .then(if (selected) Modifier.border(1.5.dp, c.primary, RoundedCornerShape(21.dp)) else Modifier)
                .selectable(selected, role = Role.RadioButton) { select(option) }.padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(50.dp).clip(RoundedCornerShape(16.dp)).background(preview).padding(7.dp)) {
                    Box(Modifier.fillMaxWidth().height(15.dp).glass(6, option.glow))
                    Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(12.dp).glass(8, option.glow))
                }
                Text(stringResource(option.titleRes), Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
                if (selected) GlassIcon(Icons.Default.CheckCircle, null, tint = c.primary)
                else Box(Modifier.size(21.dp).border(1.dp, c.outline, CircleShape))
            }
        }
    }
}

@Composable
internal fun AppDock(tab: MainTab, unread: Boolean, select: (MainTab) -> Unit) {
    val c = MaterialTheme.colorScheme
    val selectedFill = c.primary.copy(.15f)
    val chatActive = tab == MainTab.CHAT
    val dockShape = RoundedCornerShape(21.dp)
    val tabShape = RoundedCornerShape(16.dp)
    Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(Modifier.weight(1f).crystal(dockShape, c.primary, c.surface.copy(.64f)).padding(5.dp)) {
            listOf(
                Triple(MainTab.PROFILE, stringResource(R.string.dock_profile), Icons.Default.Person),
                Triple(MainTab.DECKS, stringResource(R.string.dock_decks), Icons.Default.ViewCarousel),
                Triple(MainTab.SETTINGS, stringResource(R.string.dock_settings), Icons.Default.Settings)
            ).forEach { (page, label, icon) ->
                val active = tab == page
                val tint = if (active) c.primary else c.onSurfaceVariant
                Column(Modifier.weight(1f).clip(tabShape)
                    .then(when {
                        active -> Modifier.crystal(tabShape, c.primary, selectedFill)
                        else -> Modifier
                    })
                    .clickable { select(page) }.padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    GlassIcon(icon, null, Modifier.size(23.dp), tint)
                    Text(label, color = tint, fontSize = 10.sp, lineHeight = 16.sp, maxLines = 1)
                }
            }
        }
        Box(Modifier.size(56.dp).crystal(dockShape, c.primary,
            if (chatActive) selectedFill else c.surface.copy(.64f)).clickable { select(MainTab.CHAT) },
            contentAlignment = Alignment.Center) {
            GlassIcon(Icons.Default.ChatBubble, stringResource(R.string.dock_chat), tint = if (chatActive) c.primary else c.onSurfaceVariant)
            if (unread) Box(Modifier.offset(11.dp, (-11).dp).size(9.dp).background(c.error, CircleShape))
        }
    }
}

@Composable
internal fun Brand() {
    Image(painterResource(R.drawable.catcards), null, Modifier.size(46.dp).glass(16).padding(3.dp).clip(RoundedCornerShape(13.dp)))
}

@Composable
internal fun AddDeckButton(onClick: () -> Unit) {
    val accent = MaterialTheme.colorScheme.primary
    Row(
        Modifier.fillMaxWidth().deckPanel(shape = RoundedCornerShape(14.dp), tint = accent.copy(.045f))
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 9.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Add, null, Modifier.size(17.dp), tint = accent)
        Text(stringResource(R.string.add_deck), color = accent, fontSize = 13.sp, lineHeight = 18.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
internal fun CloudDeckButton(count: Int, onCloud: () -> Unit) {
    val c = MaterialTheme.colorScheme
    val glass = Modifier.clip(CircleShape).background(c.onSurface.copy(.065f))
        .border(1.dp, c.onSurface.copy(.13f), CircleShape)
    Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) {
        IconButton(onClick = onCloud) {
            Box(glass.size(36.dp), contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.CloudQueue, stringResource(R.string.load_from_cloud), Modifier.size(19.dp), tint = c.primary)
            }
        }
        if (count > 0) {
            Text("$count", Modifier.align(Alignment.TopEnd).background(c.error, CircleShape)
                .padding(horizontal = 5.dp), color = c.onError, fontSize = 11.sp, lineHeight = 16.sp)
        }
    }
}

@Composable
internal fun DirectionSwitch(originalSelected: Boolean, onSwitch: () -> Unit) {
    val c = MaterialTheme.colorScheme
    val dot = when (LocalAppTheme.current) {
        AppTheme.OBSIDIAN -> Color(0xFFFFB4A2)
        else -> c.primary
    }
    val originalLabel = stringResource(R.string.label_original)
    val translationLabel = stringResource(R.string.label_translation)
    val switchLabel = stringResource(R.string.switch_direction)
    val ink = c.onSurface
    val rim = Brush.verticalGradient(listOf(ink.copy(.20f), ink.copy(.07f), ink.copy(.12f)))
    Row(
        Modifier.minimumInteractiveComponentSize().clip(CircleShape)
            .background(Brush.verticalGradient(0f to ink.copy(.13f), .13f to ink.copy(.055f), 1f to ink.copy(.045f)))
            .border(1.dp, rim, CircleShape)
            .semantics { stateDescription = if (originalSelected) originalLabel else translationLabel }
            .clickable(role = Role.Button, onClickLabel = switchLabel, onClick = onSwitch)
            .padding(horizontal = 12.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            Box(Modifier.size(5.dp).background(if (originalSelected) dot else Color.Transparent, CircleShape))
            Text(originalLabel, color = ink.copy(if (originalSelected) 1f else .55f),
                fontSize = 11.sp, lineHeight = 14.sp, fontWeight = FontWeight.Bold)
        }
        Box(Modifier.size(22.dp).background(ink.copy(.075f), CircleShape)
            .border(1.dp, ink.copy(.12f), CircleShape), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.SwapHoriz, null, Modifier.size(16.dp), tint = ink)
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(translationLabel, color = ink.copy(if (originalSelected) .55f else 1f),
                fontSize = 11.sp, lineHeight = 14.sp, fontWeight = FontWeight.Bold)
            Box(Modifier.size(5.dp).background(if (originalSelected) Color.Transparent else dot, CircleShape))
        }
    }
}

@Composable
internal fun Counters(labels: List<String>, values: List<Int>, study: Boolean = false) {
    val c = MaterialTheme.colorScheme
    val accents = appAccents()
    Row(Modifier.fillMaxWidth().lens().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        labels.forEachIndexed { index, label ->
            if (index > 0) Box(Modifier.width(1.dp).height(32.dp).background(c.onSurface.copy(.12f)))
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                val color = when {
                    !study && index == 0 -> accents.reward
                    !study && index == 1 -> accents.profile
                    !study -> accents.decks
                    index == 0 -> c.error
                    index == 2 -> c.tertiary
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
                TextButton(onClick = back, modifier = Modifier.glass(30)) { Text("← " + stringResource(R.string.label_back)) }
                Text(mode, modifier = Modifier.weight(1f), textAlign = androidx.compose.ui.text.style.TextAlign.Center, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp, fontSize = 14.sp)
                Text("$xp XP", Modifier.glass(24).padding(horizontal = 12.dp, vertical = 7.dp), fontSize = 12.sp, color = c.primary, fontFamily = FontFamily.Monospace)
            }
            if (!compact) {
                Spacer(Modifier.height(12.dp))
                Counters(listOf(stringResource(R.string.study_wrong), stringResource(R.string.study_total), stringResource(R.string.study_correct)),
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
    val accent = appAccents().deck(index)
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
    Column(modifier.deckPanel(tint = accent.copy(.045f)).padding(horizontal = 20.dp, vertical = 18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            DeckDot(accent)
            Text(block.name, Modifier.weight(1f), fontSize = 16.sp, lineHeight = 21.sp,
                fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Row(Modifier.background(accent.copy(.11f), CircleShape)
                .border(1.dp, c.onSurface.copy(.10f), CircleShape)
                .padding(horizontal = 10.dp, vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("$wordCount", color = accent, fontFamily = FontFamily.Monospace, fontSize = 12.sp,
                    fontWeight = FontWeight.Bold, lineHeight = 17.sp)
                Text(" " + deckCount(wordCount, stringResource(R.string.word_one), stringResource(R.string.word_few), stringResource(R.string.word_many)), fontSize = 11.sp,
                    lineHeight = 17.sp, color = c.onSurface.copy(.8f))
            }
        }
        Spacer(Modifier.height(14.dp))
        Box(Modifier.fillMaxWidth().height(6.dp).clip(CircleShape)
            .background(if (LocalAppTheme.current == AppTheme.PINK) c.primary.copy(.12f) else Color.Black.copy(.46f))
            .border(.5.dp, c.onSurface.copy(.05f), CircleShape).padding(2.dp)
            .semantics { progressBarRangeInfo = ProgressBarRangeInfo(progress, 0f..1f) }) {
            if (correct > 0) {
                Box(Modifier.fillMaxWidth(progress).fillMaxHeight().background(
                    Brush.horizontalGradient(listOf(accent, lerp(accent, c.onSurface, .42f))), CircleShape))
            }
        }
        Spacer(Modifier.height(12.dp))
        if (correct + wrong == 0) {
            Text(stringResource(R.string.new_deck), color = accent, fontSize = 12.sp,
                lineHeight = 17.sp, fontWeight = FontWeight.Bold)
        } else {
            val errors = deckCount(wrong, stringResource(R.string.error_one), stringResource(R.string.error_few), stringResource(R.string.error_many))
            Text(stringResource(R.string.deck_progress, correct, wrong.toString().padStart(2, '0'), errors),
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
        focusedContainerColor = c.primary.copy(.09f),
        unfocusedContainerColor = c.surface.copy(.48f),
        focusedBorderColor = c.primary,
        unfocusedBorderColor = c.onSurface.copy(.18f),
        unfocusedLabelColor = c.onSurfaceVariant
    )
}

@Composable
internal fun StreakBadge(count: Int) {
    val flame = appAccents().reward
    Row(Modifier.glass(24, flame).padding(horizontal = 10.dp, vertical = 5.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
        GlassIcon(Icons.Default.LocalFireDepartment, null, Modifier.size(19.dp), flame)
        Text(count.toString(), color = flame, fontWeight = FontWeight.Bold)
    }
}
