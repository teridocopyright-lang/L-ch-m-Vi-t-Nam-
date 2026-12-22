package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LunarTheme
import kotlin.math.cos

/**
 * Draws an illuminated lunar phase disc — smooth circle in classic mode,
 * iconic 8x8 blocky square moon in Minecraft mode.
 */
@Composable
fun MoonPhaseDisc(
  phaseRatio: Float,
  contentDescription: String,
  modifier: Modifier = Modifier,
  size: Dp = 40.dp,
) {
  val ext = LunarTheme.extended
  val litColor = ext.goldAccent.copy(alpha = 0.96f)
  val shadowColor = if (ext.isDark) Color(0xFF352C25) else Color(0xFFE6DAC9)
  val rimColor = ext.goldAccent.copy(alpha = 0.42f)

  if (ext.isMinecraft) {
    val mcBg = if (ext.isDark) Color(0xFF141820) else Color(0xFF28323E)
    val mcLit = Color(0xFFFFE57F)
    val mcMid = Color(0xFFE6BF4E)
    val mcShadow = Color(0xFF3C4654)
    val phase = phaseRatio.coerceIn(0f, 1f)
    val fullness = (1f - kotlin.math.abs(phase - 0.5f) * 2f).coerceIn(0.15f, 1f)

    Canvas(
      modifier = modifier
        .size(size)
        .semantics { this.contentDescription = contentDescription },
    ) {
      val s = this.size.minDimension
      val cell = s / 8f
      drawRect(color = mcBg, size = Size(s, s))
      // Crisp 6x6 inner pixel moon block
      val litCols = (fullness * 6f).toInt().coerceIn(1, 6)
      val startCol = if (phase <= 0.5f) 7 - litCols else 1
      for (r in 1..6) {
        for (c in 1..6) {
          val isLit = c in startCol until (startCol + litCols)
          val color = when {
            isLit && ((r + c) % 5 == 0) -> mcMid
            isLit -> mcLit
            else -> mcShadow
          }
          drawRect(
            color = color,
            topLeft = Offset(c * cell, r * cell),
            size = Size(cell + 0.5f, cell + 0.5f),
          )
        }
      }
      drawRect(
        color = Color(0xFF111318),
        size = Size(s, s),
        style = Stroke(width = 2.dp.toPx()),
      )
    }
    return
  }

  Canvas(
    modifier = modifier
      .size(size)
      .semantics { this.contentDescription = contentDescription },
  ) {
    val radius = this.size.minDimension / 2f
    val center = Offset(this.size.width / 2f, this.size.height / 2f)
    val circlePath = Path().apply {
      addOval(Rect(center = center, radius = radius))
    }

    drawCircle(color = shadowColor, radius = radius, center = center)

    clipPath(circlePath) {
      val phase = phaseRatio.coerceIn(0f, 1f)
      val isWaxing = phase <= 0.5f
      val terminatorWidth = radius * cos(phase * 2f * Math.PI).toFloat()

      if (isWaxing) {
        drawRect(
          color = litColor,
          topLeft = Offset(center.x, center.y - radius),
          size = Size(radius, radius * 2f),
        )
        val ellipseColor = if (terminatorWidth >= 0f) shadowColor else litColor
        val rx = kotlin.math.abs(terminatorWidth)
        drawOval(
          color = ellipseColor,
          topLeft = Offset(center.x - rx, center.y - radius),
          size = Size(rx * 2f, radius * 2f),
        )
      } else {
        drawRect(
          color = litColor,
          topLeft = Offset(center.x - radius, center.y - radius),
          size = Size(radius, radius * 2f),
        )
        val ellipseColor = if (terminatorWidth <= 0f) litColor else shadowColor
        val rx = kotlin.math.abs(terminatorWidth)
        drawOval(
          color = ellipseColor,
          topLeft = Offset(center.x - rx, center.y - radius),
          size = Size(rx * 2f, radius * 2f),
        )
      }
    }

    drawCircle(
      color = rimColor,
      radius = radius,
      center = center,
      style = Stroke(width = 1.2.dp.toPx()),
    )
  }
}

@Composable
fun HoangDaoBadge(
  isHoangDao: Boolean,
  starName: String,
  modifier: Modifier = Modifier,
) {
  val ext = LunarTheme.extended
  val bg = if (isHoangDao) ext.auspiciousContainer else ext.inauspiciousContainer
  val fg = if (isHoangDao) ext.auspicious else ext.inauspicious
  val label = if (isHoangDao) "Hoàng Đạo · $starName" else "Hắc Đạo · $starName"

  Surface(
    modifier = modifier,
    shape = if (ext.isMinecraft) RoundedCornerShape(2.dp) else RoundedCornerShape(50),
    color = bg,
    border = if (ext.isMinecraft) BorderStroke(1.5.dp, fg.copy(alpha = 0.55f)) else null,
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Box(
        modifier = Modifier
          .size(7.dp)
          .clip(if (ext.isMinecraft) RectangleShape else CircleShape)
          .background(fg),
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        color = fg,
        maxLines = 1,
      )
    }
  }
}

@Composable
fun SectionHeader(
  title: String,
  subtitle: String? = null,
  modifier: Modifier = Modifier,
  trailing: @Composable (() -> Unit)? = null,
) {
  Row(
    modifier = modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onBackground,
      )
      if (!subtitle.isNullOrBlank()) {
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
    if (trailing != null) {
      Spacer(modifier = Modifier.width(8.dp))
      trailing()
    }
  }
}

@Composable
fun EditorialCard(
  modifier: Modifier = Modifier,
  content: @Composable () -> Unit,
) {
  val ext = LunarTheme.extended
  if (ext.isMinecraft) {
    val hi = ext.bevelHighlight
    val sh = ext.bevelShadow
    val outer = Color(0xFF191C16)
    Surface(
      modifier = modifier.drawWithContent {
        drawContent()
        val stroke = 2.dp.toPx()
        // Outer crisp dark border
        drawRect(color = outer, style = Stroke(width = 1.5.dp.toPx()))
        // Top & left highlight bevel
        drawLine(hi.copy(alpha = 0.65f), Offset(stroke, stroke), Offset(size.width - stroke, stroke), stroke)
        drawLine(hi.copy(alpha = 0.65f), Offset(stroke, stroke), Offset(stroke, size.height - stroke), stroke)
        // Bottom & right shadow bevel
        drawLine(sh, Offset(stroke, size.height - stroke), Offset(size.width - stroke, size.height - stroke), stroke)
        drawLine(sh, Offset(size.width - stroke, stroke), Offset(size.width - stroke, size.height - stroke), stroke)
      },
      shape = RoundedCornerShape(2.dp),
      color = MaterialTheme.colorScheme.surfaceContainerLowest,
      tonalElevation = 0.dp,
    ) {
      content()
    }
  } else {
    Surface(
      modifier = modifier,
      shape = RoundedCornerShape(20.dp),
      color = MaterialTheme.colorScheme.surfaceContainerLowest,
      border = BorderStroke(1.dp, ext.hairline),
      tonalElevation = 1.dp,
    ) {
      content()
    }
  }
}
