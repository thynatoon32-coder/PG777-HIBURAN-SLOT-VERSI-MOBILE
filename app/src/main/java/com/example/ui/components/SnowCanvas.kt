package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

data class Snowflake(
    var x: Float,
    var y: Float,
    val radius: Float,
    val speedY: Float,
    val driftAmp: Float,
    val driftSpeed: Float,
    var phase: Float,
    var rotation: Float,
    val spinSpeed: Float,
    val alpha: Float,
    val isCrystal: Boolean
)

@Composable
fun SnowCanvas(modifier: Modifier = Modifier) {
    var ticks by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(16L) // ~60 FPS
            ticks++
        }
    }

    val flakes = remember {
        List(70) {
            val isCrystal = Random.nextFloat() < 0.25f
            Snowflake(
                x = Random.nextFloat() * 1000f,
                y = Random.nextFloat() * 2000f,
                radius = if (isCrystal) Random.nextFloat() * 6f + 6f else Random.nextFloat() * 2.5f + 1.5f,
                speedY = Random.nextFloat() * 1.5f + 0.8f,
                driftAmp = Random.nextFloat() * 1.5f + 0.5f,
                driftSpeed = Random.nextFloat() * 0.02f + 0.01f,
                phase = Random.nextFloat() * 6.28f,
                rotation = Random.nextFloat() * 6.28f,
                spinSpeed = (Random.nextFloat() - 0.5f) * 0.03f,
                alpha = Random.nextFloat() * 0.4f + 0.4f,
                isCrystal = isCrystal
            )
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height
        if (width <= 0f || height <= 0f) return@Canvas

        for (flake in flakes) {
            flake.y += flake.speedY
            flake.phase += flake.driftSpeed
            flake.x += sin(flake.phase) * flake.driftAmp
            flake.rotation += flake.spinSpeed

            if (flake.x > width + 20f) flake.x = -20f
            if (flake.x < -20f) flake.x = width + 20f
            if (flake.y > height + 20f) {
                flake.y = -20f
                flake.x = Random.nextFloat() * width
            }

            val color = Color(0xFFE0F2FE).copy(alpha = flake.alpha)
            if (flake.isCrystal) {
                rotate(degrees = Math.toDegrees(flake.rotation.toDouble()).toFloat(), pivot = Offset(flake.x, flake.y)) {
                    drawCircle(color = color.copy(alpha = flake.alpha * 0.5f), radius = flake.radius, center = Offset(flake.x, flake.y))
                    // Draw mini crystal cross
                    drawLine(color = color, start = Offset(flake.x - flake.radius, flake.y), end = Offset(flake.x + flake.radius, flake.y), strokeWidth = 1.5f)
                    drawLine(color = color, start = Offset(flake.x, flake.y - flake.radius), end = Offset(flake.x, flake.y + flake.radius), strokeWidth = 1.5f)
                }
            } else {
                drawCircle(color = color, radius = flake.radius, center = Offset(flake.x, flake.y))
            }
        }
    }
}
