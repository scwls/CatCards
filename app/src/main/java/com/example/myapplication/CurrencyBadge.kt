package com.example.myapplication

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import com.example.myapplication.ui.theme.AppTheme
import com.example.myapplication.ui.theme.LocalAppTheme
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

@Composable
internal fun rememberCurrencyBalance(nickname: String?): Int {
    val context = LocalContext.current
    val prefs = remember(context) { context.getSharedPreferences("currency_balances", Context.MODE_PRIVATE) }
    var balance by remember(nickname) {
        mutableIntStateOf(if (nickname.isNullOrBlank()) 0 else prefs.getInt(nickname, 0))
    }
    DisposableEffect(nickname) {
        if (nickname.isNullOrBlank()) {
            onDispose { }
        } else {
            val ref = FirebaseDatabase.getInstance().getReference("users/$nickname/currency_balance")
            val listener = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    balance = ((snapshot.value as? Number)?.toInt() ?: 0).coerceAtLeast(0)
                    prefs.edit().putInt(nickname, balance).apply()
                }
                override fun onCancelled(error: DatabaseError) = Unit
            }
            ref.addValueEventListener(listener)
            onDispose { ref.removeEventListener(listener) }
        }
    }
    return balance
}

@Composable
internal fun CurrencyIcon(modifier: Modifier = Modifier, contentDescription: String? = null) {
    val theme = LocalAppTheme.current
    val primary = MaterialTheme.colorScheme.primary
    val filter = remember(theme, primary) {
        if (theme == AppTheme.BLUE) null else {
            // Color the shadows while keeping bright reflections and the coin's relief.
            val red = primary.red * .55f
            val green = primary.green * .55f
            val blue = primary.blue * .55f
            ColorFilter.colorMatrix(ColorMatrix(floatArrayOf(
                .213f * (1 - red), .715f * (1 - red), .072f * (1 - red), 0f, red * 255,
                .213f * (1 - green), .715f * (1 - green), .072f * (1 - green), 0f, green * 255,
                .213f * (1 - blue), .715f * (1 - blue), .072f * (1 - blue), 0f, blue * 255,
                0f, 0f, 0f, 1f, 0f
            )))
        }
    }
    Image(painterResource(R.drawable.paw_currency), contentDescription, modifier, colorFilter = filter)
}

@Composable
internal fun CurrencyBadge(balance: Int, modifier: Modifier = Modifier) {
    val description = stringResource(R.string.currency_balance, balance)
    Row(modifier.glass(17, MaterialTheme.colorScheme.primary)
        .heightIn(min = 40.dp).padding(horizontal = 10.dp, vertical = 5.dp)
        .semantics(mergeDescendants = true) { contentDescription = description },
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically) {
        CurrencyIcon(Modifier.size(27.dp))
        Spacer(Modifier.width(5.dp))
        Text(balance.toString(), color = MaterialTheme.colorScheme.onSurface,
            fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}
