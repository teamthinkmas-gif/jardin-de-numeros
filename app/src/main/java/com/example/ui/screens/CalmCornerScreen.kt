package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.CalmTopBar
import com.example.ui.theme.CharcoalMuted
import com.example.ui.theme.CharcoalText
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamCardBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.SageGreen
import com.example.ui.theme.SageGreenDeep
import com.example.ui.theme.SageGreenSoft
import com.example.ui.theme.SereneBlue
import com.example.ui.theme.SereneBlueSoft
import kotlinx.coroutines.delay

private enum class BreathPhase(val label: String, val targetScale: Float, val durationMs: Int) {
  INHALE("Toma aire despacio...", 1.0f, 4000),
  HOLD("Sostén un momento...", 1.0f, 2000),
  EXHALE("Suelta el aire despacio...", 0.48f, 4000),
}

@Composable
fun CalmCornerScreen(
  isMuted: Boolean,
  onToggleMute: () -> Unit,
  onSpeakText: (String) -> Unit,
  onContinue: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var phaseIndex by remember { mutableIntStateOf(0) }
  val phases = remember { BreathPhase.entries }
  val currentPhase = phases[phaseIndex]

  LaunchedEffect(phaseIndex) {
    delay(currentPhase.durationMs.toLong())
    phaseIndex = (phaseIndex + 1) % phases.size
  }

  LaunchedEffect(Unit) {
    onSpeakText("Rincón de calma. Toma aire despacio y suelta el aire despacio.")
  }

  val breathScale by animateFloatAsState(
    targetValue = currentPhase.targetScale,
    animationSpec = tween(
      durationMillis = currentPhase.durationMs,
      easing = FastOutSlowInEasing,
    ),
    label = "breath_scale",
  )

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(CreamBackground),
  ) {
    CalmTopBar(
      title = stringResource(R.string.action_calm_corner),
      isMuted = isMuted,
      onToggleMute = onToggleMute,
      onOpenCalmCorner = {},
      onBack = onContinue,
      showCalmButton = false,
    )

    Box(
      modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 16.dp),
      contentAlignment = Alignment.Center,
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .widthIn(max = 560.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(22.dp),
      ) {
        Surface(
          shape = RoundedCornerShape(26.dp),
          color = CreamSurface,
          border = BorderStroke(1.5.dp, CreamCardBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
          ) {
            Text(
              text = "Tómate una pausa tranquila",
              style = MaterialTheme.typography.headlineMedium,
              textAlign = TextAlign.Center,
              color = CharcoalText,
            )

            Text(
              text = "Sigue el círculo con tu respiración.",
              style = MaterialTheme.typography.bodyLarge,
              textAlign = TextAlign.Center,
              color = CharcoalMuted,
            )

            Box(
              modifier = Modifier
                .size(230.dp)
                .testTag("breathing_circle_box"),
              contentAlignment = Alignment.Center,
            ) {
              Canvas(modifier = Modifier.fillMaxSize()) {
                val maxRadius = size.minDimension / 2f - 10.dp.toPx()
                val activeRadius = maxRadius * breathScale

                // Soft outer guide ring
                drawCircle(
                  color = SereneBlueSoft,
                  radius = maxRadius,
                )
                drawCircle(
                  color = SereneBlue,
                  radius = maxRadius,
                  style = Stroke(width = 2.dp.toPx()),
                )

                // Expanding / contracting sage green breath circle
                drawCircle(
                  color = SageGreenSoft,
                  radius = activeRadius,
                )
                drawCircle(
                  color = SageGreen,
                  radius = activeRadius * 0.82f,
                )
                drawCircle(
                  color = SageGreenDeep.copy(alpha = 0.55f),
                  radius = activeRadius,
                  style = Stroke(width = 2.5.dp.toPx()),
                )
              }
            }

            Surface(
              shape = RoundedCornerShape(18.dp),
              color = SereneBlueSoft,
              border = BorderStroke(1.dp, SereneBlue),
            ) {
              Text(
                text = currentPhase.label,
                style = MaterialTheme.typography.titleLarge,
                color = CharcoalText,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 22.dp, vertical = 12.dp),
              )
            }
          }
        }

        Button(
          onClick = onContinue,
          shape = RoundedCornerShape(20.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = SageGreen,
            contentColor = CharcoalText,
          ),
          border = BorderStroke(1.5.dp, SageGreenDeep),
          modifier = Modifier
            .fillMaxWidth()
            .height(62.dp)
            .testTag("calm_continue_button"),
        ) {
          Text(
            text = stringResource(R.string.action_continue_calm),
            style = MaterialTheme.typography.titleMedium,
          )
        }

        Spacer(modifier = Modifier.height(12.dp))
      }
    }
  }
}
