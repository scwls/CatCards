package com.example.myapplication

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private val avatars = linkedMapOf(
    "avatar_1" to R.drawable.avatar_1,
    "avatar_2" to R.drawable.avatar_2,
    "avatar_1797761917729" to R.drawable.avatar_1797761917729,
    "avatar_1797761923382" to R.drawable.avatar_1797761923382,
    "avatar_1797761924924" to R.drawable.avatar_1797761924924,
    "avatar_1797761929473" to R.drawable.avatar_1797761929473,
    "avatar_1797761932093" to R.drawable.avatar_1797761932093,
    "avatar_1797762000985" to R.drawable.avatar_1797762000985,
    "avatar_1797762039191" to R.drawable.avatar_1797762039191,
    "avatar_1797762078530" to R.drawable.avatar_1797762078530,
    "avatar_1797762106876" to R.drawable.avatar_1797762106876,
    "avatar_1797762173081" to R.drawable.avatar_1797762173081,
    "avatar_1797762226774" to R.drawable.avatar_1797762226774,
    "avatar_1797762286072" to R.drawable.avatar_1797762286072,
    "avatar_1797762347261" to R.drawable.avatar_1797762347261,
    "avatar_1797762397083" to R.drawable.avatar_1797762397083,
    "avatar_1797762478371" to R.drawable.avatar_1797762478371,
    "avatar_1797762512728" to R.drawable.avatar_1797762512728,
    "avatar_1797762582295" to R.drawable.avatar_1797762582295,
    "avatar_1797762967583" to R.drawable.avatar_1797762967583,
)
private val avatarNames = avatars.keys.toList()

// Each 2048px source is sampled to 256px, independent of screen density.
private val avatarCache = object : LruCache<Int, Bitmap>(6 * 1024 * 1024) {
    override fun sizeOf(key: Int, value: Bitmap) = value.allocationByteCount
}
private val avatarDispatcher = Dispatchers.IO.limitedParallelism(2)

@Composable
private fun AvatarPhoto(id: Int, modifier: Modifier) {
    val resources = LocalContext.current.resources
    val bitmap by key(id) {
        produceState(avatarCache.get(id)) {
            if (value == null) {
                value = withContext(avatarDispatcher) {
                    avatarCache.get(id) ?: BitmapFactory.decodeResource(resources, id,
                        BitmapFactory.Options().apply {
                            inScaled = false
                            inSampleSize = 8
                        }
                    )?.also {
                        it.prepareToDraw()
                        avatarCache.put(id, it)
                    }
                }
            }
        }
    }
    val photo = bitmap
    if (photo != null) {
        Image(photo.asImageBitmap(), null, modifier, contentScale = ContentScale.Crop)
    } else {
        Box(modifier.background(MaterialTheme.colorScheme.surfaceVariant), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Person, null, Modifier.fillMaxSize(.5f), tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun AvatarImage(avatar: String, modifier: Modifier = Modifier, size: Dp = 24.dp, square: Boolean = false) {
    val frame = if (square) {
        modifier.size(size).glass(16, MaterialTheme.colorScheme.primary)
            .padding(3.dp).clip(RoundedCornerShape(13.dp))
    } else {
        modifier.size(size).glass(100, MaterialTheme.colorScheme.primary)
            .padding(if (size > 48.dp) 4.dp else 2.dp).clip(CircleShape)
    }
    val id = avatars[avatar]
    if (id == null) {
        if (square) {
            Box(frame, contentAlignment = Alignment.Center) {
                Text(avatar.ifBlank { "🐱" }, fontSize = (size.value * .6f).sp)
            }
        } else {
            Text(avatar.ifBlank { "🐱" }, modifier, fontSize = (size.value * .7f).sp)
        }
        return
    }
    val avatarDesc = stringResource(R.string.avatar_desc)
    AvatarPhoto(id, frame.semantics { contentDescription = avatarDesc })
}

@Composable
internal fun AvatarPicker(current: String, onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var choice by androidx.compose.runtime.saveable.rememberSaveable(current) { mutableStateOf(current) }
    val c = MaterialTheme.colorScheme
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        BoxWithConstraints(Modifier.padding(16.dp).widthIn(max = 420.dp).fillMaxWidth()) {
            val compact = maxHeight < 540.dp
            GlassCard(modifier = Modifier.fillMaxWidth(), solid = true) {
                Column(Modifier.padding(horizontal = 16.dp, vertical = if (compact) 8.dp else 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        DeckHeading(stringResource(R.string.avatar_title), Modifier.weight(1f))
                        val closeShape = RoundedCornerShape(11.dp)
                        Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) {
                            Box(
                                Modifier.size(32.dp).clip(closeShape)
                                    .background(c.primary.copy(.09f))
                                    .border(1.dp, c.primary.copy(.18f), closeShape)
                                    .clickable(role = Role.Button, onClick = onDismiss),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Close, stringResource(R.string.label_close), Modifier.size(18.dp), tint = c.primary)
                            }
                        }
                    }
                    if (!compact) {
                        Box(Modifier.padding(vertical = 12.dp).size(104.dp)
                            .border(2.dp, c.primary, CircleShape).padding(5.dp).clip(CircleShape),
                            contentAlignment = Alignment.Center) {
                            val id = avatars[choice]
                            if (id != null) AvatarPhoto(id, Modifier.fillMaxSize())
                            else AvatarImage(choice, size = 88.dp)
                        }
                    }
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(60.dp),
                        modifier = Modifier.weight(1f, fill = false).fillMaxWidth().selectableGroup(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        contentPadding = PaddingValues(vertical = 6.dp)
                    ) {
                        itemsIndexed(avatarNames, key = { _, name -> name }) { index, name ->
                            val active = choice == name
                            val avatarDescNumber = stringResource(R.string.avatar_number, index + 1)
                            Box(Modifier.aspectRatio(1f).clip(RoundedCornerShape(18.dp))
                                .selectable(active, role = Role.RadioButton) { choice = name }
                                .semantics { contentDescription = avatarDescNumber }
                                .border(if (active) 2.dp else 1.dp,
                                    if (active) c.primary else c.onSurface.copy(.12f), RoundedCornerShape(18.dp))
                                .padding(4.dp)) {
                                AvatarPhoto(avatars.getValue(name), Modifier.fillMaxSize().clip(RoundedCornerShape(14.dp)))
                                if (active) Icon(Icons.Default.Check, null,
                                    Modifier.align(Alignment.BottomEnd).size(21.dp)
                                        .background(c.primary, CircleShape).padding(3.dp), tint = c.onPrimary)
                            }
                        }
                    }
                    Spacer(Modifier.height(if (compact) 6.dp else 12.dp))
                    GlassButton(onClick = { onSave(choice) }, enabled = choice != current,
                        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(17.dp)) {
                        Text(stringResource(R.string.label_save_avatar))
                    }
                }
            }
        }
    }
}
