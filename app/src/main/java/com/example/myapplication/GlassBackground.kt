package com.example.myapplication

import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.LocalAppTheme

@Composable
internal fun Modifier.ambient(): Modifier {
    val c = MaterialTheme.colorScheme
    val glow = LocalAppTheme.current.glow
    if (Build.VERSION.SDK_INT >= 33 && LocalView.current.isHardwareAccelerated) {
        return background(c.background).opticalSurface(0.dp)
    }
    return background(c.background).drawWithCache {
        val width = size.width.coerceAtLeast(1f)
        val height = size.height.coerceAtLeast(1f)
        val top = Brush.radialGradient(listOf(glow.copy(.56f), glow.copy(0f)),
            Offset(width / 2, 0f), width * .92f)
        val bottom = Brush.radialGradient(listOf(glow.copy(.48f), glow.copy(0f)),
            Offset(width / 2, 0f), width * .92f)
        onDrawBehind {
            scale(1f, height / width * .46f, pivot = Offset.Zero) {
                drawRect(top, size = androidx.compose.ui.geometry.Size(width, width))
            }
            translate(top = height) {
                scale(1f, -height / width * .46f, pivot = Offset.Zero) {
                    drawRect(bottom, size = androidx.compose.ui.geometry.Size(width, width))
                }
            }
        }
    }
}

@Composable
internal fun Modifier.refractedBackground(radius: Dp): Modifier =
    if (Build.VERSION.SDK_INT >= 33 && LocalView.current.isHardwareAccelerated) opticalSurface(radius)
    else this

// The screen and panels evaluate the same continuous background in root coordinates.
// Only the background sample moves at the curved edge. Text and vectors stay sharp.
@RequiresApi(33)
@Composable
private fun Modifier.opticalSurface(radius: Dp): Modifier {
    val c = MaterialTheme.colorScheme
    val glow = LocalAppTheme.current.glow
    val view = LocalView.current
    val origin = remember { mutableStateOf(Offset.Zero) }
    val shader = remember(c, glow) {
        RuntimeShader(OPTICS).apply {
            setFloatUniform("baseColor", c.background.red, c.background.green, c.background.blue)
            setFloatUniform("glowColor", glow.red, glow.green, glow.blue)
        }
    }
    return onGloballyPositioned { origin.value = it.positionInRoot() }.drawWithCache {
        val brush = ShaderBrush(shader)
        val r = radius.toPx()
        onDrawBehind {
            if (drawContext.canvas.nativeCanvas.isHardwareAccelerated) {
                val pos = origin.value
                shader.setFloatUniform("originPx", pos.x, pos.y)
                shader.setFloatUniform("screenPx", view.width.coerceAtLeast(1).toFloat(), view.height.coerceAtLeast(1).toFloat())
                shader.setFloatUniform("panelPx", size.width, size.height)
                shader.setFloatUniform("radiusPx", r)
                drawRect(brush)
            }
        }
    }
}

private const val OPTICS = """
uniform float3 baseColor;
uniform float3 glowColor;
uniform float2 screenPx;
uniform float2 originPx;
uniform float2 panelPx;
uniform float radiusPx;

half4 main(float2 p) {
    float2 samplePx = originPx + p;
    if (radiusPx > 0.0) {
        float2 center = panelPx * 0.5;
        float r = min(radiusPx, min(center.x, center.y));
        float2 delta = p - center;
        float2 corner = max(abs(delta) - center + r, float2(0.0));
        float edge = 1.0 - smoothstep(0.0, max(1.0, r), r - length(corner));
        float2 normal = sign(delta) * corner / max(length(corner), 1.0);
        samplePx -= delta * 0.045 + normal * (edge * edge * r * 0.74);
    }
    float2 uv = samplePx / screenPx;
    float x = (uv.x - 0.5) / 0.92;
    float upper = 1.0 - smoothstep(0.0, 1.0, length(float2(x, uv.y / 0.4232)));
    float lower = 1.0 - smoothstep(0.0, 1.0, length(float2(x, (1.0 - uv.y) / 0.4232)));
    float3 col = mix(baseColor, glowColor, 0.56 * upper + 0.48 * lower);
    return half4(col, 1.0);
}
"""
