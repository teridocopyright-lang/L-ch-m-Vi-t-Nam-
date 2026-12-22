package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.widget.AppVisualStyle
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Custom poetic vector Canvas hero illustrations for Vietnam's 3 regions:
 * - Miền Bắc: Misty jade limestone peaks, calm lake ripples, and hoa đào peach blossoms
 * - Miền Trung: Imperial Huế twilight sky, curved pagoda roof silhouette, and glowing Hội An lanterns
 * - Miền Nam: Sunlit Mekong horizon waves, graceful palm fronds, and golden hoa mai blossoms
 */
@Composable
fun RegionalHeroArtwork(
  style: AppVisualStyle,
  isDark: Boolean,
  modifier: Modifier = Modifier,
) {
  Canvas(modifier = modifier.fillMaxSize()) {
    when (style) {
      AppVisualStyle.MIEN_BAC -> drawMienBacArt(isDark)
      AppVisualStyle.MIEN_TRUNG -> drawMienTrungArt(isDark)
      AppVisualStyle.MIEN_NAM -> drawMienNamArt(isDark)
      else -> Unit
    }
  }
}

private fun DrawScope.drawMienBacArt(isDark: Boolean) {
  val w = size.width
  val h = size.height

  // Misty jade-ivory sky gradient
  drawRect(
    brush = Brush.verticalGradient(
      colors = if (isDark) {
        listOf(Color(0xFF172724), Color(0xFF111D1A))
      } else {
        listOf(Color(0xFFEAF4F1), Color(0xFFF6F8F4))
      }
    )
  )

  // Soft misty limestone peaks on right side
  val farPeak = Path().apply {
    moveTo(w * 0.34f, h * 0.85f)
    quadraticTo(w * 0.46f, h * 0.48f, w * 0.56f, h * 0.62f)
    quadraticTo(w * 0.68f, h * 0.36f, w * 0.80f, h * 0.56f)
    quadraticTo(w * 0.90f, h * 0.40f, w, h * 0.58f)
    lineTo(w, h)
    lineTo(w * 0.34f, h)
    close()
  }
  drawPath(
    path = farPeak,
    color = if (isDark) Color(0xFF234039) else Color(0xFFC2DBD4),
  )

  val nearPeak = Path().apply {
    moveTo(w * 0.50f, h)
    quadraticTo(w * 0.66f, h * 0.54f, w * 0.78f, h * 0.72f)
    quadraticTo(w * 0.90f, h * 0.46f, w, h * 0.66f)
    lineTo(w, h)
    close()
  }
  drawPath(
    path = nearPeak,
    color = if (isDark) Color(0xFF1B332D) else Color(0xFF9AC0B5),
  )

  // Calm lake ripples at bottom
  val rippleColor = if (isDark) Color(0xFF5CC8B4).copy(alpha = 0.16f) else Color(0xFF1E6A5F).copy(alpha = 0.12f)
  for (i in 0..2) {
    val y = h * (0.83f + i * 0.055f)
    drawLine(
      color = rippleColor,
      start = Offset(w * (0.38f + i * 0.08f), y),
      end = Offset(w * (0.88f - i * 0.05f), y),
      strokeWidth = 2f,
      cap = StrokeCap.Round,
    )
  }

  // Graceful peach blossom branch curving from top-right
  val branchColor = if (isDark) Color(0xFF6B534B) else Color(0xFF6E5047)
  val branch = Path().apply {
    moveTo(w * 1.02f, h * 0.12f)
    cubicTo(w * 0.88f, h * 0.20f, w * 0.79f, h * 0.16f, w * 0.66f, h * 0.30f)
  }
  drawPath(branch, color = branchColor, style = Stroke(width = 3.2f, cap = StrokeCap.Round))

  val twig = Path().apply {
    moveTo(w * 0.84f, h * 0.18f)
    quadraticTo(w * 0.80f, h * 0.28f, w * 0.75f, h * 0.34f)
  }
  drawPath(twig, color = branchColor, style = Stroke(width = 2f, cap = StrokeCap.Round))

  // Hoa đào (5-petal peach blossoms)
  val petalMain = if (isDark) Color(0xFFF18BA1) else Color(0xFFD8607C)
  val petalLight = if (isDark) Color(0xFFFFBCCB) else Color(0xFFF5B7C5)
  val blossoms = listOf(
    Triple(0.71f, 0.25f, 11f),
    Triple(0.80f, 0.19f, 13f),
    Triple(0.88f, 0.16f, 10f),
    Triple(0.76f, 0.33f, 8.5f),
    Triple(0.92f, 0.24f, 9f),
    Triple(0.62f, 0.42f, 5.5f),
    Triple(0.55f, 0.22f, 4.5f),
  )
  blossoms.forEachIndexed { idx, (fx, fy, r) ->
    drawFivePetalFlower(
      center = Offset(w * fx, h * fy),
      radius = r,
      petalColor = if (idx % 2 == 0) petalMain else petalLight,
      centerColor = Color(0xFFF7D560),
    )
  }
}

private fun DrawScope.drawMienTrungArt(isDark: Boolean) {
  val w = size.width
  val h = size.height

  // Imperial Huế twilight sky gradient
  drawRect(
    brush = Brush.verticalGradient(
      colors = if (isDark) {
        listOf(Color(0xFF2B1840), Color(0xFF1A1221))
      } else {
        listOf(Color(0xFFF2E6F7), Color(0xFFFBF3E8))
      }
    )
  )

  // Warm ambient lantern glow behind right side
  drawCircle(
    brush = Brush.radialGradient(
      colors = listOf(
        Color(0xFFF3BA51).copy(alpha = if (isDark) 0.28f else 0.30f),
        Color.Transparent,
      ),
      center = Offset(w * 0.80f, h * 0.34f),
      radius = w * 0.38f,
    ),
    center = Offset(w * 0.80f, h * 0.34f),
    radius = w * 0.38f,
  )

  // Subtle curved imperial roof silhouette on lower right
  val roofColor = if (isDark) Color(0xFF3A2352) else Color(0xFFD5BFE3)
  val roof = Path().apply {
    moveTo(w * 0.48f, h * 0.88f)
    quadraticTo(w * 0.60f, h * 0.84f, w * 0.69f, h * 0.66f)
    lineTo(w * 0.86f, h * 0.66f)
    quadraticTo(w * 0.94f, h * 0.82f, w * 1.02f, h * 0.86f)
    lineTo(w * 1.02f, h)
    lineTo(w * 0.48f, h)
    close()
  }
  drawPath(roof, color = roofColor)

  // Soft curved golden roof ridge
  val ridge = Path().apply {
    moveTo(w * 0.56f, h * 0.83f)
    quadraticTo(w * 0.64f, h * 0.78f, w * 0.69f, h * 0.66f)
    lineTo(w * 0.86f, h * 0.66f)
    quadraticTo(w * 0.92f, h * 0.76f, w * 0.98f, h * 0.80f)
  }
  drawPath(
    ridge,
    color = if (isDark) Color(0xFFF3BA51).copy(alpha = 0.55f) else Color(0xFFB57210).copy(alpha = 0.35f),
    style = Stroke(width = 2.5f, cap = StrokeCap.Round),
  )

  // Hanging Hội An lanterns
  drawLantern(
    x = w * 0.76f,
    stringEnd = h * 0.27f,
    bodyW = 24f,
    bodyH = 30f,
    color = Color(0xFFF0A62C),
    accent = Color(0xFF9C2F3E),
  )
  drawLantern(
    x = w * 0.89f,
    stringEnd = h * 0.19f,
    bodyW = 19f,
    bodyH = 24f,
    color = Color(0xFFD94A5A),
    accent = Color(0xFFF5C45E),
  )
  drawLantern(
    x = w * 0.63f,
    stringEnd = h * 0.16f,
    bodyW = 15f,
    bodyH = 19f,
    color = Color(0xFFE7BA52),
    accent = Color(0xFF7D3396),
  )
}

private fun DrawScope.drawLantern(
  x: Float,
  stringEnd: Float,
  bodyW: Float,
  bodyH: Float,
  color: Color,
  accent: Color,
) {
  drawLine(
    color = accent.copy(alpha = 0.75f),
    start = Offset(x, 0f),
    end = Offset(x, stringEnd),
    strokeWidth = 1.6f,
  )
  drawRoundRect(
    color = color.copy(alpha = 0.90f),
    topLeft = Offset(x - bodyW / 2f, stringEnd),
    size = Size(bodyW, bodyH),
    cornerRadius = CornerRadius(bodyW * 0.48f, bodyH * 0.45f),
  )
  drawRect(
    color = accent,
    topLeft = Offset(x - bodyW * 0.28f, stringEnd - 2f),
    size = Size(bodyW * 0.56f, 4f),
  )
  drawRect(
    color = accent,
    topLeft = Offset(x - bodyW * 0.28f, stringEnd + bodyH - 2f),
    size = Size(bodyW * 0.56f, 4f),
  )
  // Tassel
  drawLine(
    color = accent.copy(alpha = 0.85f),
    start = Offset(x, stringEnd + bodyH + 2f),
    end = Offset(x, stringEnd + bodyH + 14f),
    strokeWidth = 2.2f,
    cap = StrokeCap.Round,
  )
}

private fun DrawScope.drawMienNamArt(isDark: Boolean) {
  val w = size.width
  val h = size.height

  // Warm sunlit golden cream / dusk sky
  drawRect(
    brush = Brush.verticalGradient(
      colors = if (isDark) {
        listOf(Color(0xFF2B2214), Color(0xFF1A1610))
      } else {
        listOf(Color(0xFFFFF5D4), Color(0xFFFDFBF2))
      }
    )
  )

  // Soft sunlit halo on upper right
  drawCircle(
    brush = Brush.radialGradient(
      colors = listOf(
        Color(0xFFF8C94C).copy(alpha = if (isDark) 0.22f else 0.36f),
        Color.Transparent,
      ),
      center = Offset(w * 0.82f, h * 0.28f),
      radius = w * 0.36f,
    ),
    center = Offset(w * 0.82f, h * 0.28f),
    radius = w * 0.36f,
  )

  // Mekong river waves sweeping across bottom
  val riverBack = Path().apply {
    moveTo(0f, h * 0.82f)
    quadraticTo(w * 0.28f, h * 0.72f, w * 0.58f, h * 0.80f)
    quadraticTo(w * 0.82f, h * 0.87f, w, h * 0.76f)
    lineTo(w, h)
    lineTo(0f, h)
    close()
  }
  drawPath(
    path = riverBack,
    color = if (isDark) Color(0xFF164758).copy(alpha = 0.6f) else Color(0xFF9AD0E0).copy(alpha = 0.45f),
  )

  val riverFront = Path().apply {
    moveTo(0f, h * 0.90f)
    quadraticTo(w * 0.32f, h * 0.82f, w * 0.68f, h * 0.90f)
    quadraticTo(w * 0.88f, h * 0.94f, w, h * 0.86f)
    lineTo(w, h)
    lineTo(0f, h)
    close()
  }
  drawPath(
    path = riverFront,
    color = if (isDark) Color(0xFF1B6D8A).copy(alpha = 0.45f) else Color(0xFF1B6D8A).copy(alpha = 0.16f),
  )

  // Delicate southern hoa mai branch & golden 5-petal blossoms
  val branchColor = if (isDark) Color(0xFF7D633A) else Color(0xFF7A562B)
  val branch = Path().apply {
    moveTo(w * 1.02f, h * 0.28f)
    cubicTo(w * 0.88f, h * 0.24f, w * 0.77f, h * 0.34f, w * 0.64f, h * 0.24f)
  }
  drawPath(branch, color = branchColor, style = Stroke(width = 3f, cap = StrokeCap.Round))

  val maiGold = if (isDark) Color(0xFFFAD355) else Color(0xFFE6A50A)
  val maiLight = if (isDark) Color(0xFFFFE58A) else Color(0xFFF7C93E)
  val blossoms = listOf(
    Triple(0.67f, 0.25f, 12f),
    Triple(0.76f, 0.30f, 10f),
    Triple(0.84f, 0.25f, 13.5f),
    Triple(0.92f, 0.27f, 9f),
    Triple(0.74f, 0.19f, 7.5f),
    Triple(0.58f, 0.38f, 5.5f),
    Triple(0.88f, 0.40f, 6f),
  )
  blossoms.forEachIndexed { idx, (fx, fy, r) ->
    drawFivePetalFlower(
      center = Offset(w * fx, h * fy),
      radius = r,
      petalColor = if (idx % 2 == 0) maiGold else maiLight,
      centerColor = Color(0xFFB84B2A),
    )
  }
}

private fun DrawScope.drawFivePetalFlower(
  center: Offset,
  radius: Float,
  petalColor: Color,
  centerColor: Color,
) {
  for (i in 0 until 5) {
    val angle = (i * 72.0 - 90.0) * PI / 180.0
    val px = center.x + (cos(angle) * radius * 0.56).toFloat()
    val py = center.y + (sin(angle) * radius * 0.56).toFloat()
    drawCircle(
      color = petalColor,
      radius = radius * 0.46f,
      center = Offset(px, py),
    )
  }
  drawCircle(
    color = centerColor,
    radius = radius * 0.25f,
    center = center,
  )
}
