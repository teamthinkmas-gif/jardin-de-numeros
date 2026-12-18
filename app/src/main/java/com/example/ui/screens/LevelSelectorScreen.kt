package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.ExerciseCatalog
import com.example.model.LevelInfo
import com.example.ui.components.CalmTopBar
import com.example.ui.components.InstructionPictogram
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
import com.example.ui.theme.SoftPeach
import com.example.ui.theme.SoftPeachSoft

@Composable
fun LevelSelectorScreen(
  isMuted: Boolean,
  completedLevels: Set<Int>,
  onToggleMute: () -> Unit,
  onOpenCalmCorner: () -> Unit,
  onBack: () -> Unit,
  onSelectLevel: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
      .fillMaxSize()
      .background(CreamBackground),
  ) {
    CalmTopBar(
      title = "Elige un nivel",
      isMuted = isMuted,
      onToggleMute = onToggleMute,
      onOpenCalmCorner = onOpenCalmCorner,
      onBack = onBack,
    )

    Box(
      modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 12.dp),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .widthIn(max = 620.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        Text(
          text = "Cada nivel tiene 5 retos tranquilos para hacer crecer tu jardín.",
          style = MaterialTheme.typography.bodyLarge,
          color = CharcoalMuted,
        )

        ExerciseCatalog.levels.forEach { level ->
          LevelCard(
            level = level,
            isCompleted = completedLevels.contains(level.id),
            onClick = { onSelectLevel(level.id) },
          )
        }

        Spacer(modifier = Modifier.height(16.dp))
      }
    }
  }
}

@Composable
private fun LevelCard(
  level: LevelInfo,
  isCompleted: Boolean,
  onClick: () -> Unit,
) {
  val accentBg = when (level.id) {
    1 -> SereneBlueSoft
    2 -> SageGreenSoft
    else -> SoftPeachSoft
  }
  val accentBorder = when (level.id) {
    1 -> SereneBlue
    2 -> SageGreen
    else -> SoftPeach
  }

  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(24.dp),
    color = CreamSurface,
    border = BorderStroke(1.8.dp, accentBorder),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("level_card_${level.id}"),
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f),
        ) {
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = accentBg,
            border = BorderStroke(1.dp, accentBorder),
          ) {
            Box(
              modifier = Modifier.padding(10.dp),
              contentAlignment = Alignment.Center,
            ) {
              InstructionPictogram(type = level.pictogram, size = 46.dp)
            }
          }
          Spacer(modifier = Modifier.width(14.dp))
          Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
              text = level.title,
              style = MaterialTheme.typography.titleLarge,
              color = CharcoalText,
            )
            Text(
              text = "${level.subtitle} · ${level.exercises.size} retos",
              style = MaterialTheme.typography.bodyMedium,
              color = CharcoalMuted,
            )
          }
        }
      }

      Text(
        text = level.description,
        style = MaterialTheme.typography.bodyLarge,
        color = CharcoalText,
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (isCompleted) {
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = SageGreenSoft,
            border = BorderStroke(1.dp, SageGreen),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = "Nivel completado",
                tint = SageGreenDeep,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text = "Completado",
                style = MaterialTheme.typography.bodyMedium,
                color = CharcoalText,
              )
            }
          }
        } else {
          Spacer(modifier = Modifier.width(1.dp))
        }

        Surface(
          shape = RoundedCornerShape(16.dp),
          color = accentBg,
          border = BorderStroke(1.dp, CreamCardBorder),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = "Jugar",
              style = MaterialTheme.typography.labelLarge,
              color = CharcoalText,
            )
            Icon(
              imageVector = Icons.Filled.PlayArrow,
              contentDescription = null,
              tint = CharcoalText,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }
    }
  }
}
