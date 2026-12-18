package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.CharcoalText
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamCardBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.SageGreen
import com.example.ui.theme.SageGreenDeep
import com.example.ui.theme.SageGreenSoft
import com.example.ui.theme.SandBeige
import com.example.ui.theme.SereneBlue
import com.example.ui.theme.SereneBlueDeep
import com.example.ui.theme.SereneBlueSoft
import com.example.ui.theme.SoftPeach
import com.example.ui.theme.SoftPeachDeep
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Interactive-looking Zen Garden Canvas that calmly grows elements (sprouts, stones, lotus flowers,
 * bamboo, and gentle pond ripples) as the child solves exercises.
 */
@Composable
fun ZenGardenCanvas(
  bloomCount: Int,
  modifier: Modifier = Modifier,
  height: Dp = 140.dp,
) {
  val transition = rememberInfiniteTransition(label = "zen_sway")
  val gentlePhase by transition.animateFloat(
    initialValue = 0f,
    targetValue = 1f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 6500, easing = LinearEasing),
      repeatMode = RepeatMode.Reverse,
    ),
    label = "sway_phase",
  )

  Canvas(
    modifier = modifier
      .fillMaxWidth()
      .height(height)
      .clip(RoundedCornerShape(22.dp))
      .border(1.5.dp, CreamCardBorder, RoundedCornerShape(22.dp))
      .semantics {
        contentDescription = "Jardín zen con $bloomCount elementos cultivados"
      }
  ) {
    val w = size.width
    val h = size.height

    // Soft cream sky & zen sand base
    drawRect(color = CreamSurface, size = size)

    // Gentle hill in SageGreenSoft
    val hillPath = Path().apply {
      moveTo(0f, h * 0.65f)
      quadraticTo(w * 0.28f, h * 0.48f, w * 0.56f, h * 0.60f)
      quadraticTo(w * 0.80f, h * 0.70f, w, h * 0.54f)
      lineTo(w, h)
      lineTo(0f, h)
      close()
    }
    drawPath(path = hillPath, color = SageGreenSoft)

    // Calm water/sand lower strip
    drawRect(
      color = SandBeige.copy(alpha = 0.65f),
      topLeft = Offset(0f, h * 0.72f),
      size = Size(w, h * 0.28f),
    )

    // Serene blue pond on the right half
    drawOval(
      color = SereneBlueSoft,
      topLeft = Offset(w * 0.44f, h * 0.70f),
      size = Size(w * 0.50f, h * 0.25f),
    )

    // Raked zen sand lines on the left
    for (i in 0..2) {
      val y = h * (0.78f + i * 0.065f)
      val wave = Path().apply {
        moveTo(w * 0.05f, y)
        quadraticTo(w * 0.22f, y - 4.dp.toPx(), w * 0.39f, y)
      }
      drawPath(
        path = wave,
        color = CreamCardBorder,
        style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round),
      )
    }

    val swayOffset = (gentlePhase - 0.5f) * 4.dp.toPx()

    // Element 1: Tender sage sprout on the left hill
    if (bloomCount >= 1) {
      val baseX = w * 0.16f
      val baseY = h * 0.74f
      val stemPath = Path().apply {
        moveTo(baseX, baseY)
        quadraticTo(baseX + swayOffset * 0.5f, baseY - h * 0.14f, baseX + swayOffset, baseY - h * 0.25f)
      }
      drawPath(
        path = stemPath,
        color = SageGreenDeep,
        style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round),
      )
      // Two rounded leaves
      drawOval(
        color = SageGreen,
        topLeft = Offset(baseX + swayOffset - 16.dp.toPx(), baseY - h * 0.24f),
        size = Size(16.dp.toPx(), 10.dp.toPx()),
      )
      drawOval(
        color = SageGreen,
        topLeft = Offset(baseX + swayOffset, baseY - h * 0.27f),
        size = Size(16.dp.toPx(), 10.dp.toPx()),
      )
    }

    // Element 2: Smooth stacked river stones
    if (bloomCount >= 2) {
      val stoneX = w * 0.32f
      val stoneY = h * 0.75f
      drawOval(
        color = SereneBlue,
        topLeft = Offset(stoneX - 20.dp.toPx(), stoneY - 10.dp.toPx()),
        size = Size(40.dp.toPx(), 18.dp.toPx()),
      )
      drawOval(
        color = SoftPeach,
        topLeft = Offset(stoneX - 13.dp.toPx(), stoneY - 22.dp.toPx()),
        size = Size(26.dp.toPx(), 14.dp.toPx()),
      )
      drawOval(
        color = SageGreen,
        topLeft = Offset(stoneX - 8.dp.toPx(), stoneY - 31.dp.toPx()),
        size = Size(16.dp.toPx(), 10.dp.toPx()),
      )
    }

    // Element 3: Lotus flower on the calm pond
    if (bloomCount >= 3) {
      val lx = w * 0.62f
      val ly = h * 0.80f
      // Lily pad
      drawOval(
        color = SageGreen,
        topLeft = Offset(lx - 22.dp.toPx(), ly - 4.dp.toPx()),
        size = Size(44.dp.toPx(), 14.dp.toPx()),
      )
      // Pond ripple
      drawOval(
        color = SereneBlueDeep.copy(alpha = 0.35f),
        topLeft = Offset(lx - 28.dp.toPx(), ly - 7.dp.toPx()),
        size = Size(56.dp.toPx(), 20.dp.toPx()),
        style = Stroke(width = 1.4.dp.toPx()),
      )
      // Soft peach lotus petals
      drawLotusFlower(center = Offset(lx, ly - 5.dp.toPx()), radius = 14.dp.toPx(), petalColor = SoftPeach)
    }

    // Element 4: Calm bamboo stalks on the right bank
    if (bloomCount >= 4) {
      val bx = w * 0.84f
      val by = h * 0.72f
      for (seg in 0..2) {
        val segBottom = by - seg * (h * 0.14f)
        val segTop = segBottom - h * 0.12f
        val xShift = swayOffset * (seg + 1) * 0.35f
        drawLine(
          color = SageGreen,
          start = Offset(bx + xShift * 0.6f, segBottom),
          end = Offset(bx + xShift, segTop),
          strokeWidth = 6.dp.toPx(),
          cap = StrokeCap.Round,
        )
        drawLine(
          color = SageGreenDeep,
          start = Offset(bx + xShift - 4.dp.toPx(), segTop),
          end = Offset(bx + xShift + 4.dp.toPx(), segTop),
          strokeWidth = 1.8.dp.toPx(),
          cap = StrokeCap.Round,
        )
      }
      // Bamboo leaf
      drawOval(
        color = SageGreenDeep.copy(alpha = 0.75f),
        topLeft = Offset(bx + swayOffset - 18.dp.toPx(), by - h * 0.38f),
        size = Size(16.dp.toPx(), 7.dp.toPx()),
      )
    }

    // Element 5: Second lotus blossom & warm sunlit circle in sky
    if (bloomCount >= 5) {
      drawCircle(
        color = SoftPeach.copy(alpha = 0.45f),
        radius = 22.dp.toPx(),
        center = Offset(w * 0.82f, h * 0.24f),
      )
      drawCircle(
        color = SoftPeach.copy(alpha = 0.85f),
        radius = 13.dp.toPx(),
        center = Offset(w * 0.82f, h * 0.24f),
      )
      val lx2 = w * 0.76f
      val ly2 = h * 0.85f
      drawOval(
        color = SageGreen,
        topLeft = Offset(lx2 - 16.dp.toPx(), ly2 - 3.dp.toPx()),
        size = Size(32.dp.toPx(), 10.dp.toPx()),
      )
      drawLotusFlower(center = Offset(lx2, ly2 - 4.dp.toPx()), radius = 11.dp.toPx(), petalColor = CreamBackground)
    }
  }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawLotusFlower(
  center: Offset,
  radius: Float,
  petalColor: Color,
) {
  val angles = listOf(-35f, 0f, 35f)
  angles.forEach { angleDeg ->
    val rad = angleDeg * (PI / 180.0)
    val dx = (sin(rad) * radius * 0.65f).toFloat()
    val dy = (-cos(rad) * radius * 0.5f).toFloat()
    drawOval(
      color = petalColor,
      topLeft = Offset(center.x + dx - radius * 0.38f, center.y + dy - radius * 0.55f),
      size = Size(radius * 0.76f, radius * 1.1f),
    )
    drawOval(
      color = SoftPeachDeep.copy(alpha = 0.5f),
      topLeft = Offset(center.x + dx - radius * 0.38f, center.y + dy - radius * 0.55f),
      size = Size(radius * 0.76f, radius * 1.1f),
      style = Stroke(width = 1.2.dp.toPx()),
    )
  }
}

@Composable
fun ZenGardenProgressStrip(
  solvedCount: Int,
  totalCount: Int,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(20.dp))
      .background(CreamSurface)
      .border(1.5.dp, CreamCardBorder, RoundedCornerShape(20.dp))
      .padding(14.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = "Tu jardín zen ($solvedCount de $totalCount)",
        style = MaterialTheme.typography.titleMedium,
        color = CharcoalText,
      )
      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        for (i in 1..totalCount) {
          val grown = i <= solvedCount
          Spacer(
            modifier = Modifier
              .size(14.dp)
              .clip(CircleShape)
              .background(if (grown) SageGreen else SandBeige)
              .border(
                width = 1.5.dp,
                color = if (grown) SageGreenDeep else CreamCardBorder,
                shape = CircleShape,
              )
          )
        }
      }
    }
    ZenGardenCanvas(bloomCount = solvedCount, height = 104.dp)
  }
}
