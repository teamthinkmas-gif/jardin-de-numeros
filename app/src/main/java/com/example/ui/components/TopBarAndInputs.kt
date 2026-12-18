package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.CharcoalMuted
import com.example.ui.theme.CharcoalText
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.CreamCardBorder
import com.example.ui.theme.CreamSurface
import com.example.ui.theme.SageGreen
import com.example.ui.theme.SageGreenDeep
import com.example.ui.theme.SageGreenSoft
import com.example.ui.theme.SereneBlue
import com.example.ui.theme.SereneBlueDeep
import com.example.ui.theme.SereneBlueSoft
import com.example.ui.theme.SoftPeach
import com.example.ui.theme.SoftPeachSoft

/**
 * Always-visible calm header bar with optional Back, Audio Mute/Unmute toggle,
 * and Pause / Rincón de Calma button.
 */
@Composable
fun CalmTopBar(
  title: String,
  isMuted: Boolean,
  onToggleMute: () -> Unit,
  onOpenCalmCorner: () -> Unit,
  onBack: (() -> Unit)? = null,
  showCalmButton: Boolean = true,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier
      .fillMaxWidth()
      .background(CreamBackground)
      .padding(horizontal = 16.dp, vertical = 10.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.weight(1f),
    ) {
      if (onBack != null) {
        Surface(
          onClick = onBack,
          shape = RoundedCornerShape(16.dp),
          color = CreamSurface,
          border = BorderStroke(1.5.dp, CreamCardBorder),
          modifier = Modifier.testTag("top_back_button"),
        ) {
          Box(
            modifier = Modifier.size(48.dp),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = stringResource(R.string.action_back),
              tint = CharcoalText,
              modifier = Modifier.size(22.dp),
            )
          }
        }
        Spacer(modifier = Modifier.width(10.dp))
      }
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = CharcoalText,
        maxLines = 1,
      )
    }

    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      // Always-visible Audio / Mute button
      Surface(
        onClick = onToggleMute,
        shape = RoundedCornerShape(16.dp),
        color = if (isMuted) CreamSurface else SereneBlueSoft,
        border = BorderStroke(
          1.5.dp,
          if (isMuted) CreamCardBorder else SereneBlue,
        ),
        modifier = Modifier.testTag("audio_toggle_button"),
      ) {
        Row(
          modifier = Modifier
            .height(48.dp)
            .padding(horizontal = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = if (isMuted) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = if (isMuted) "Activar voz" else "Silenciar voz",
            tint = CharcoalText,
            modifier = Modifier.size(20.dp),
          )
          Text(
            text = if (isMuted) "Silencio" else "Voz",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = CharcoalText,
          )
        }
      }

      if (showCalmButton) {
        Surface(
          onClick = onOpenCalmCorner,
          shape = RoundedCornerShape(16.dp),
          color = SageGreenSoft,
          border = BorderStroke(1.5.dp, SageGreen),
          modifier = Modifier.testTag("calm_corner_top_button"),
        ) {
          Row(
            modifier = Modifier
              .height(48.dp)
              .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Spa,
              contentDescription = stringResource(R.string.action_calm_corner),
              tint = SageGreenDeep,
              modifier = Modifier.size(20.dp),
            )
            Text(
              text = "Calma",
              style = MaterialTheme.typography.bodyMedium,
              fontWeight = FontWeight.SemiBold,
              color = CharcoalText,
            )
          }
        }
      }
    }
  }
}

/**
 * Simple, calm on-screen numeric keypad (0-9, Backspace, Check) so children never face
 * an intrusive system keyboard.
 */
@Composable
fun CalmNumericKeypad(
  typedValue: String,
  onDigitClick: (Int) -> Unit,
  onBackspaceClick: () -> Unit,
  onSubmitClick: () -> Unit,
  enabled: Boolean,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(22.dp))
      .background(CreamSurface)
      .border(1.5.dp, CreamCardBorder, RoundedCornerShape(22.dp))
      .padding(14.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    // Current typed number display
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .background(SereneBlueSoft)
        .border(1.5.dp, SereneBlue, RoundedCornerShape(16.dp))
        .padding(horizontal = 18.dp, vertical = 12.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = "Tu número:",
        style = MaterialTheme.typography.bodyLarge,
        color = CharcoalMuted,
      )
      Text(
        text = typedValue.ifEmpty { "—" },
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        color = CharcoalText,
        modifier = Modifier.testTag("keypad_display"),
      )
    }

    val rows = listOf(
      listOf(1, 2, 3, 4, 5),
      listOf(6, 7, 8, 9, 0),
    )

    rows.forEach { rowDigits ->
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        rowDigits.forEach { digit ->
          Surface(
            onClick = { if (enabled) onDigitClick(digit) },
            enabled = enabled,
            shape = RoundedCornerShape(16.dp),
            color = CreamBackground,
            border = BorderStroke(1.5.dp, CreamCardBorder),
            modifier = Modifier
              .weight(1f)
              .height(56.dp)
              .testTag("keypad_digit_$digit"),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Text(
                text = digit.toString(),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = CharcoalText,
                textAlign = TextAlign.Center,
              )
            }
          }
        }
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      OutlinedButton(
        onClick = onBackspaceClick,
        enabled = enabled && typedValue.isNotEmpty(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, SoftPeach),
        colors = ButtonDefaults.outlinedButtonColors(
          containerColor = SoftPeachSoft,
          contentColor = CharcoalText,
        ),
        modifier = Modifier
          .weight(1f)
          .height(54.dp)
          .testTag("keypad_backspace"),
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.Backspace,
          contentDescription = "Borrar número",
          modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "Borrar", style = MaterialTheme.typography.labelLarge)
      }

      Button(
        onClick = onSubmitClick,
        enabled = enabled && typedValue.isNotEmpty(),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = SageGreen,
          contentColor = CharcoalText,
          disabledContainerColor = SageGreenSoft,
          disabledContentColor = CharcoalMuted,
        ),
        modifier = Modifier
          .weight(1.3f)
          .height(54.dp)
          .testTag("keypad_submit"),
      ) {
        Icon(
          imageVector = Icons.Filled.Check,
          contentDescription = "Comprobar respuesta",
          modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "Comprobar", style = MaterialTheme.typography.labelLarge)
      }
    }
  }
}
