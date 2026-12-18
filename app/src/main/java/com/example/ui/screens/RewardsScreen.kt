package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ViewModule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.CalmTopBar
import com.example.ui.components.ZenGardenCanvas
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

@Composable
fun RewardsScreen(
  levelTitle: String,
  bloomCount: Int,
  isMuted: Boolean,
  onToggleMute: () -> Unit,
  onOpenCalmCorner: () -> Unit,
  onPlayAgain: () -> Unit,
  onChooseLevel: () -> Unit,
  onGoHome: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
      .fillMaxSize()
      .background(CreamBackground),
  ) {
    CalmTopBar(
      title = "Tu jardín zen",
      isMuted = isMuted,
      onToggleMute = onToggleMute,
      onOpenCalmCorner = onOpenCalmCorner,
    )

    Box(
      modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 20.dp, vertical = 14.dp),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .widthIn(max = 600.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp),
      ) {
        Surface(
          shape = RoundedCornerShape(26.dp),
          color = CreamSurface,
          border = BorderStroke(1.5.dp, CreamCardBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            Surface(
              shape = RoundedCornerShape(16.dp),
              color = SageGreenSoft,
              border = BorderStroke(1.dp, SageGreen),
            ) {
              Box(modifier = Modifier.padding(12.dp)) {
                Icon(
                  imageVector = Icons.Filled.LocalFlorist,
                  contentDescription = "Jardín zen completo",
                  tint = SageGreenDeep,
                  modifier = Modifier.size(34.dp),
                )
              }
            }

            Text(
              text = "¡Tu jardín creció!",
              style = MaterialTheme.typography.displaySmall,
              textAlign = TextAlign.Center,
              color = CharcoalText,
            )

            Text(
              text = "Completaste $levelTitle con calma y atención.",
              style = MaterialTheme.typography.bodyLarge,
              textAlign = TextAlign.Center,
              color = CharcoalMuted,
            )

            ZenGardenCanvas(
              bloomCount = bloomCount.coerceAtLeast(5),
              height = 220.dp,
            )

            Surface(
              shape = RoundedCornerShape(16.dp),
              color = SereneBlueSoft,
              border = BorderStroke(1.dp, SereneBlue),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Text(
                text = "En tu jardín crecieron un brote, piedras de río, flores de loto y bambú.",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = CharcoalText,
                modifier = Modifier.padding(14.dp),
              )
            }
          }
        }

        Button(
          onClick = onPlayAgain,
          shape = RoundedCornerShape(20.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = SageGreen,
            contentColor = CharcoalText,
          ),
          border = BorderStroke(1.5.dp, SageGreenDeep),
          modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .testTag("rewards_play_again_button"),
        ) {
          Icon(
            imageVector = Icons.Filled.Refresh,
            contentDescription = null,
            modifier = Modifier.size(22.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = stringResource(R.string.action_play_again),
            style = MaterialTheme.typography.titleMedium,
          )
        }

        OutlinedButton(
          onClick = onChooseLevel,
          shape = RoundedCornerShape(20.dp),
          border = BorderStroke(1.5.dp, SereneBlue),
          colors = ButtonDefaults.outlinedButtonColors(
            containerColor = CreamSurface,
            contentColor = CharcoalText,
          ),
          modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .testTag("rewards_choose_level_button"),
        ) {
          Icon(
            imageVector = Icons.Filled.ViewModule,
            contentDescription = null,
            modifier = Modifier.size(22.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = stringResource(R.string.action_choose_level),
            style = MaterialTheme.typography.titleMedium,
          )
        }

        OutlinedButton(
          onClick = onGoHome,
          shape = RoundedCornerShape(20.dp),
          border = BorderStroke(1.5.dp, CreamCardBorder),
          colors = ButtonDefaults.outlinedButtonColors(
            containerColor = CreamSurface,
            contentColor = CharcoalText,
          ),
          modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .testTag("rewards_home_button"),
        ) {
          Icon(
            imageVector = Icons.Filled.Home,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = stringResource(R.string.action_home),
            style = MaterialTheme.typography.titleMedium,
          )
        }

        Spacer(modifier = Modifier.height(14.dp))
      }
    }
  }
}
