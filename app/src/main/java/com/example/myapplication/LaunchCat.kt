package com.example.myapplication

import android.graphics.drawable.AnimatedVectorDrawable
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import android.widget.ImageView
import kotlinx.coroutines.delay

@Composable
internal fun LaunchCat(onFinished: () -> Unit) {
    val context = LocalContext.current
    val cat = remember(context) {
        context.getDrawable(R.drawable.launch_cat_waving) as AnimatedVectorDrawable
    }
    val opacity = remember { Animatable(1f) }
    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center) {
        AndroidView(
            factory = { ImageView(it).apply { setImageDrawable(cat) } },
            modifier = Modifier.size(288.dp).alpha(opacity.value)
        )
    }
    DisposableEffect(cat) {
        cat.start()
        onDispose { cat.stop() }
    }
    LaunchedEffect(cat) {
        delay(1000)
        opacity.animateTo(0f, tween(160))
        onFinished()
    }
}
