package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign

@Composable
private fun DeckChoiceButton(
    onClick: () -> Unit, modifier: Modifier, content: @Composable RowScope.() -> Unit
) {
    val c = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(17.dp)
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = shape,
        colors = ButtonDefaults.buttonColors(containerColor = c.primary, contentColor = c.onPrimary),
        elevation = null,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 11.dp),
        content = content
    )
}

@Composable
internal fun AddDeckDialog(
    onDismiss: () -> Unit,
    onImport: () -> Unit,
    onCreate: (FlashcardBlock) -> Unit
) {
    var manual by rememberSaveable { mutableStateOf(false) }
    var name by rememberSaveable { mutableStateOf("") }
    var fronts by rememberSaveable { mutableStateOf(listOf("")) }
    var backs by rememberSaveable { mutableStateOf(listOf("")) }
    var confirmDiscard by remember { mutableStateOf(false) }
    val dirty = name.isNotBlank() || fronts.any { it.isNotBlank() } || backs.any { it.isNotBlank() }
    val close = { if (dirty) confirmDiscard = true else onDismiss() }
    val valid = name.isNotBlank() && fronts.isNotEmpty() &&
        fronts.indices.all { fronts[it].isNotBlank() && backs[it].isNotBlank() }
    val shape = RoundedCornerShape(17.dp)
    Dialog(onDismissRequest = close, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(Modifier.imePadding().padding(16.dp).widthIn(max = 480.dp).fillMaxWidth()) {
            GlassCard(solid = true) {
                Column(Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        DeckHeading(if (manual) stringResource(R.string.new_deck) else stringResource(R.string.add_deck), Modifier.weight(1f))
                        IconButton(onClick = close, modifier = Modifier.size(48.dp)) {
                            val accent = MaterialTheme.colorScheme.primary
                            val closeShape = RoundedCornerShape(11.dp)
                            Box(
                                Modifier.size(32.dp)
                                    .background(accent.copy(.09f), closeShape)
                                    .border(1.dp, accent.copy(.18f), closeShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Close, stringResource(R.string.label_close), Modifier.size(18.dp), tint = accent)
                            }
                        }
                    }
                    Column(Modifier.weight(1f, fill = false).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        if (!manual) {
                            Text(stringResource(R.string.choose_adding_method), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                DeckChoiceButton(onClick = onImport,
                                    modifier = Modifier.weight(1f).fillMaxHeight()) {
                                    Text(stringResource(R.string.import_csv), textAlign = TextAlign.Center)
                                }
                                DeckChoiceButton(onClick = { manual = true },
                                    modifier = Modifier.weight(1f).fillMaxHeight()) {
                                    Text(stringResource(R.string.create), textAlign = TextAlign.Center)
                                }
                            }
                        } else {
                            OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(),
                                label = { Text(stringResource(R.string.deck_name)) }, singleLine = true,
                                shape = shape, colors = glassFieldColors())
                            fronts.indices.forEach { index ->
                                Column(Modifier.fillMaxWidth().deckPanel().padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(stringResource(R.string.card_number, index + 1), Modifier.weight(1f))
                                        IconButton(onClick = {
                                            fronts = fronts.filterIndexed { i, _ -> i != index }
                                            backs = backs.filterIndexed { i, _ -> i != index }
                                        }, enabled = fronts.size > 1) {
                                            Icon(Icons.Default.DeleteOutline, stringResource(R.string.delete_card_number, index + 1))
                                        }
                                    }
                                    OutlinedTextField(fronts[index], { text ->
                                        fronts = fronts.toMutableList().also { it[index] = text }
                                    }, Modifier.fillMaxWidth(), label = { Text(stringResource(R.string.front_side)) },
                                        shape = shape, colors = glassFieldColors(), maxLines = 4)
                                    OutlinedTextField(backs[index], { text ->
                                        backs = backs.toMutableList().also { it[index] = text }
                                    }, Modifier.fillMaxWidth(), label = { Text(stringResource(R.string.back_side)) },
                                        shape = shape, colors = glassFieldColors(), maxLines = 4)
                                }
                            }
                            GlassOutlinedButton(onClick = {
                                fronts = fronts + ""
                                backs = backs + ""
                            }, modifier = Modifier.fillMaxWidth(), shape = shape) {
                                Text(stringResource(R.string.add_card_button))
                            }
                            if (!valid) Text(stringResource(R.string.deck_validation_error),
                                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    if (manual) {
                        Spacer(Modifier.height(12.dp))
                        GlassButton(onClick = {
                            onCreate(FlashcardBlock(name.trim(), fronts.indices.map {
                                Flashcard(fronts[it].trim(), backs[it].trim())
                            }))
                        }, enabled = valid, modifier = Modifier.fillMaxWidth(), shape = shape) {
                            Text(stringResource(R.string.create_deck))
                        }
                    }
                }
            }
        }
    }
    if (confirmDiscard) {
        AlertDialog(onDismissRequest = { confirmDiscard = false },
            modifier = Modifier.dialogGlass(), containerColor = androidx.compose.ui.graphics.Color.Transparent,
            shape = RoundedCornerShape(24.dp),
            title = { Text(stringResource(R.string.close_without_saving)) },
            text = { Text(stringResource(R.string.entered_cards_will_be_lost)) },
            confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.label_close)) } },
            dismissButton = { TextButton(onClick = { confirmDiscard = false }) { Text(stringResource(R.string.continue_action)) } })
    }
}
