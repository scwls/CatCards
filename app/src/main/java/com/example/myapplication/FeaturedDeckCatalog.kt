package com.example.myapplication

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

data class FeaturedDeck(
    val id: String, val name: String, val description: String,
    val asset: String? = null, val cardCount: Int? = null
)

@Composable
internal fun FeaturedDeckCatalog(
    existingNames: List<String>, onBack: () -> Unit, onAdd: (FlashcardBlock) -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var online by remember { mutableStateOf<List<FeaturedDeck>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var cloudUnavailable by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var pending by remember { mutableStateOf<String?>(null) }
    var added by remember { mutableStateOf(emptySet<String>()) }
    var localCounts by remember { mutableStateOf<Map<String, Int>>(emptyMap()) }
    var remoteCounts by remember { mutableStateOf<Map<String, Int>>(emptyMap()) }
    val animals = stringResource(R.string.featured_animals)
    val food = stringResource(R.string.featured_food)
    val starter = listOf(
        FeaturedDeck("starter_animals", animals, "", "animals.csv"),
        FeaturedDeck("starter_food", food, "", "food.csv")
    )
    LaunchedEffect(Unit) {
        localCounts = withContext(Dispatchers.IO) {
            starter.associate { deck ->
                deck.id to context.assets.open(requireNotNull(deck.asset)).use {
                    parseFlashcardsFromCsv(it.readBytes()).size
                }
            }
        }
    }
    DisposableEffect(Unit) {
        val ref = FirebaseDatabase.getInstance().getReference("featured_decks")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                online = snapshot.children.mapNotNull { item ->
                    val name = item.child("name").getValue(String::class.java)?.trim().orEmpty()
                    if (name.isBlank() || item.key.isNullOrBlank()) null
                    else FeaturedDeck(
                        item.key!!, name,
                        item.child("description").getValue(String::class.java).orEmpty(),
                        cardCount = item.child("card_count").getValue(Long::class.java)
                            ?.toInt()?.takeIf { it >= 0 }
                    )
                }
                cloudUnavailable = false
                loading = false
            }
            override fun onCancelled(databaseError: DatabaseError) {
                cloudUnavailable = true
                loading = false
            }
        }
        ref.addValueEventListener(listener)
        onDispose { ref.removeEventListener(listener) }
    }
    LaunchedEffect(online) {
        online.filter { it.cardCount == null }.forEach { deck ->
            launch {
                try {
                    val bytes = FirebaseStorage.getInstance().reference
                        .child("featured_decks/${deck.id}.csv")
                        .getBytes(10L * 1024L * 1024L).await()
                    val count = withContext(Dispatchers.Default) { parseFlashcardsFromCsv(bytes).size }
                    remoteCounts = remoteCounts + (deck.id to count)
                } catch (_: Exception) { /* Count can be added to catalog metadata later. */ }
            }
        }
    }
    val decks = starter + online.filter { remote -> starter.none { it.id == remote.id } }
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            GlassIconButton(onClick = onBack, shape = RoundedCornerShape(17.dp)) {
                GlassIcon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.label_back),
                    tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.width(10.dp))
            DeckHeading(stringResource(R.string.featured_decks_title))
        }
        Text(stringResource(R.string.featured_decks_hint),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(vertical = 12.dp))
        if (cloudUnavailable) Text(stringResource(R.string.featured_offline),
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)) {
            items(decks, key = { it.id }) { deck ->
                val exists = existingNames.any { it.equals(deck.name, ignoreCase = true) } || deck.id in added
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Column(Modifier.weight(1f)) {
                            Text(deck.name, fontWeight = FontWeight.Bold)
                            val count = deck.cardCount ?: localCounts[deck.id] ?: remoteCounts[deck.id]
                            if (count != null) Text(stringResource(R.string.cards_count, count),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                            if (deck.description.isNotBlank()) Text(deck.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        GlassButton(onClick = {
                            pending = deck.id
                            error = null
                            if (deck.asset != null) {
                                scope.launch {
                                    try {
                                        val bytes = withContext(Dispatchers.IO) {
                                            context.assets.open(deck.asset).use { it.readBytes() }
                                        }
                                        val cards = parseFlashcardsFromCsv(bytes)
                                        if (cards.isEmpty()) error = context.getString(R.string.featured_invalid)
                                        else { onAdd(FlashcardBlock(deck.name, cards)); added = added + deck.id }
                                    } catch (_: Exception) { error = context.getString(R.string.featured_download_error) }
                                    pending = null
                                }
                            } else {
                                FirebaseStorage.getInstance().reference.child("featured_decks/${deck.id}.csv")
                                    .getBytes(10L * 1024L * 1024L)
                                    .addOnSuccessListener { bytes ->
                                        val cards = parseFlashcardsFromCsv(bytes)
                                        if (cards.isEmpty()) error = context.getString(R.string.featured_invalid)
                                        else { onAdd(FlashcardBlock(deck.name, cards)); added = added + deck.id }
                                        pending = null
                                    }.addOnFailureListener {
                                        error = context.getString(R.string.featured_download_error)
                                        pending = null
                                    }
                            }
                        }, enabled = !exists && pending == null,
                            shape = RoundedCornerShape(14.dp)) {
                            Text(stringResource(if (exists) R.string.featured_added else R.string.featured_add))
                        }
                    }
                }
            }
            if (loading) item { CircularProgressIndicator() }
        }
        if (error != null && pending == null) Text(error.orEmpty(), color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(bottom = 8.dp))
    }
}
