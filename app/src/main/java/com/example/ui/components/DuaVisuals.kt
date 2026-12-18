package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.PictogramType
import com.example.ui.theme.CharcoalMuted
import com.example.ui.theme.CharcoalText
import com.example.ui.theme.SageGreen
import com.example.ui.theme.SageGreenDeep
import com.example.ui.theme.SereneBlue
import com.example.ui.theme.SereneBlueDeep
import com.example.ui.theme.SoftPeach
import com.example.ui.theme.SoftPeachDeep

/**
 * Concrete Base-10 visual support (tens bars in SereneBlue + unit dots in SageGreen)
 * so learners can count quantities concretely alongside numerals (UDL Representation).
 */
@Composable
fun BaseTenVisual(
  number: Int,
  modifier: Modifier = Modifier,
  compact: Boolean = false,
) {
  val safeValue = number.coerceIn(0, 99)
  val tens = safeValue / 10
  val ones = safeValue % 10

  val barWidth = if (compact) 7.dp else 9.dp
  val barHeight = if (compact) 18.dp else 22.dp
  val dotSize = if (compact) 6.dp else 8.dp
  val spacing = if (compact) 2.5.dp else 3.5.dp

  val widthEstimate = ((tens * 11) + (minOf(ones, 5) * 10) + 12).coerceAtLeast(24).dp
  val heightEstimate = if (ones > 5) (barHeight + dotSize + 8.dp) else (barHeight + 4.dp)

  Canvas(
    modifier = modifier
      .width(widthEstimate)
      .height(heightEstimate)
      .semantics {
        contentDescription = "$tens decenas y $ones unidades"
      }
  ) {
    val barW = barWidth.toPx()
    val barH = barHeight.toPx()
    val dotD = dotSize.toPx()
    val gap = spacing.toPx()

    val totalVisualW = (tens * (barW + gap)) +
      (if (ones > 0) (minOf(ones, 5) * (dotD + gap)) else 0f) - gap
    var startX = ((size.width - totalVisualW.coerceAtLeast(0f)) / 2f).coerceAtLeast(2f)

    // Draw tens bars
    for (i in 0 until tens) {
      val topY = (size.height - barH) / 2f
      drawRoundRect(
        color = SereneBlue,
        topLeft = Offset(startX, topY),
        size = Size(barW, barH),
        cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
      )
      drawRoundRect(
        color = SereneBlueDeep,
        topLeft = Offset(startX, topY),
        size = Size(barW, barH),
        cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
        style = Stroke(width = 1.2.dp.toPx()),
      )
      startX += barW + gap
    }

    if (tens > 0 && ones > 0) {
      startX += gap * 0.5f
    }

    // Draw ones dots in neat rows of up to 5
    if (ones > 0) {
      val rows = if (ones > 5) 2 else 1
      val totalDotsH = rows * dotD + (rows - 1) * gap
      val firstRowY = (size.height - totalDotsH) / 2f

      for (index in 0 until ones) {
        val row = index / 5
        val col = index % 5
        val cx = startX + col * (dotD + gap) + dotD / 2f
        val cy = firstRowY + row * (dotD + gap) + dotD / 2f
        drawCircle(
          color = SageGreen,
          radius = dotD / 2f,
          center = Offset(cx, cy),
        )
        drawCircle(
          color = SageGreenDeep,
          radius = dotD / 2f,
          center = Offset(cx, cy),
          style = Stroke(width = 1.1.dp.toPx()),
        )
      }
    }
  }
}

/**
 * Simple literal SVG-style Canvas pictograms paired with each instruction.
 */
@Composable
fun InstructionPictogram(
  type: PictogramType,
  modifier: Modifier = Modifier,
  size: Dp = 44.dp,
) {
  Canvas(
    modifier = modifier
      .size(size)
      .semantics {
        contentDescription = when (type) {
          PictogramType.STEP_FORWARD -> "Pictograma de avanzar en fila"
          PictogramType.STEP_BACK -> "Pictograma de retroceder en fila"
          PictogramType.GRID_MISSING -> "Pictograma de tabla con casilla vacía"
          PictogramType.ADD_RELATION -> "Pictograma de sumar dos grupos"
          PictogramType.SUBTRACT_RELATION -> "Pictograma de restar un grupo"
        }
      }
  ) {
    val w = this.size.width
    val h = this.size.height
    val stroke = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    val thinStroke = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

    when (type) {
      PictogramType.STEP_FORWARD, PictogramType.STEP_BACK -> {
        val boxW = w * 0.24f
        val boxH = h * 0.34f
        val boxY = h * 0.52f
        val xs = listOf(w * 0.08f, w * 0.38f, w * 0.68f)
        xs.forEachIndexed { idx, x ->
          drawRoundRect(
            color = if (idx == 2) SoftPeach else SereneBlue,
            topLeft = Offset(x, boxY),
            size = Size(boxW, boxH),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
          )
          drawRoundRect(
            color = CharcoalText.copy(alpha = 0.45f),
            topLeft = Offset(x, boxY),
            size = Size(boxW, boxH),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
            style = thinStroke,
          )
        }
        // Gentle step arc above
        val arcPath = Path().apply {
          moveTo(w * 0.20f, h * 0.40f)
          quadraticTo(w * 0.50f, h * 0.14f, w * 0.80f, h * 0.40f)
        }
        drawPath(
          path = arcPath,
          color = if (type == PictogramType.STEP_FORWARD) SageGreenDeep else SoftPeachDeep,
          style = stroke,
        )
        // Arrow head
        drawLine(
          color = if (type == PictogramType.STEP_FORWARD) SageGreenDeep else SoftPeachDeep,
          start = Offset(w * 0.72f, h * 0.38f),
          end = Offset(w * 0.80f, h * 0.40f),
          strokeWidth = 2.dp.toPx(),
          cap = StrokeCap.Round,
        )
        drawLine(
          color = if (type == PictogramType.STEP_FORWARD) SageGreenDeep else SoftPeachDeep,
          start = Offset(w * 0.78f, h * 0.31f),
          end = Offset(w * 0.80f, h * 0.40f),
          strokeWidth = 2.dp.toPx(),
          cap = StrokeCap.Round,
        )
      }

      PictogramType.GRID_MISSING -> {
        val cell = w * 0.34f
        val gap = w * 0.08f
        val start = w * 0.12f
        val cells = listOf(
          Triple(0, 0, SereneBlue),
          Triple(1, 0, SageGreen),
          Triple(0, 1, SageGreen),
          Triple(1, 1, SoftPeach),
        )
        cells.forEach { (col, row, color) ->
          val x = start + col * (cell + gap)
          val y = start + row * (cell + gap)
          drawRoundRect(
            color = color,
            topLeft = Offset(x, y),
            size = Size(cell, cell),
            cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx()),
          )
          drawRoundRect(
            color = CharcoalText.copy(alpha = 0.4f),
            topLeft = Offset(x, y),
            size = Size(cell, cell),
            cornerRadius = CornerRadius(5.dp.toPx(), 5.dp.toPx()),
            style = thinStroke,
          )
        }
      }

      PictogramType.ADD_RELATION, PictogramType.SUBTRACT_RELATION -> {
        // Two left circles -> arrow -> right square
        drawCircle(
          color = SereneBlue,
          radius = w * 0.12f,
          center = Offset(w * 0.20f, h * 0.36f),
        )
        drawCircle(
          color = SageGreen,
          radius = w * 0.12f,
          center = Offset(w * 0.20f, h * 0.68f),
        )
        // Arrow line
        drawLine(
          color = CharcoalMuted,
          start = Offset(w * 0.40f, h * 0.52f),
          end = Offset(w * 0.58f, h * 0.52f),
          strokeWidth = 2.4.dp.toPx(),
          cap = StrokeCap.Round,
        )
        drawLine(
          color = CharcoalMuted,
          start = Offset(w * 0.51f, h * 0.44f),
          end = Offset(w * 0.58f, h * 0.52f),
          strokeWidth = 2.4.dp.toPx(),
          cap = StrokeCap.Round,
        )
        drawLine(
          color = CharcoalMuted,
          start = Offset(w * 0.51f, h * 0.60f),
          end = Offset(w * 0.58f, h * 0.52f),
          strokeWidth = 2.4.dp.toPx(),
          cap = StrokeCap.Round,
        )
        drawRoundRect(
          color = SoftPeach,
          topLeft = Offset(w * 0.64f, h * 0.34f),
          size = Size(w * 0.28f, h * 0.36f),
          cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
        )
        drawRoundRect(
          color = SoftPeachDeep,
          topLeft = Offset(w * 0.64f, h * 0.34f),
          size = Size(w * 0.28f, h * 0.36f),
          cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
          style = thinStroke,
        )
      }
    }
  }
}

@Composable
fun VisualLegendBar(modifier: Modifier = Modifier) {
  Row(
    modifier = modifier.padding(horizontal = 4.dp),
    horizontalArrangement = Arrangement.spacedBy(16.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Canvas(modifier = Modifier.size(width = 10.dp, height = 18.dp)) {
        drawRoundRect(
          color = SereneBlue,
          cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
        )
        drawRoundRect(
          color = SereneBlueDeep,
          cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
          style = Stroke(width = 1.dp.toPx()),
        )
      }
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = "= 10",
        style = MaterialTheme.typography.bodyMedium,
        color = CharcoalMuted,
      )
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
      Canvas(modifier = Modifier.size(10.dp)) {
        drawCircle(color = SageGreen)
        drawCircle(
          color = SageGreenDeep,
          style = Stroke(width = 1.dp.toPx()),
        )
      }
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = "= 1",
        style = MaterialTheme.typography.bodyMedium,
        color = CharcoalMuted,
      )
    }
  }
}
