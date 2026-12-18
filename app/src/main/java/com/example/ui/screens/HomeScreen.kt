package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Spa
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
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

@Composable
fun HomeScreen(
  isMuted: Boolean,
  totalBloomsEarned: Int,
  onToggleMute: () -> Unit,
  onStartClick: () -> Unit,
  onCalmCornerClick: () -> Unit,
  onViewGardenClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
      .fillMaxSize()
      .background(CreamBackground),
  ) {
    CalmTopBar(
      title = stringResource(R.string.app_name),
      isMuted = isMuted,
      onToggleMute = onToggleMute,
      onOpenCalmCorner = onCalmCornerClick,
      showCalmButton = false,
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
          .widthIn(max = 600.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
      ) {
        // Hero card with serene illustration
        Surface(
          shape = RoundedCornerShape(26.dp),
          color = CreamSurface,
          border = BorderStroke(1.5.dp, CreamCardBorder),
          modifier = Modifier.fillMaxWidth(),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Image(
              painter = painterResource(id = R.drawable.img_zen_garden_hero_1797561271251),
              contentDescription = "Ilustración de un jardín zen tranquilo con flores y piedras",
              contentScale = ContentScale.Crop,
              modifier = Modifier
                .fillMaxWidth()
                .height(185.dp)
                .clip(RoundedCornerShape(18.dp)),
            )

            Text(
              text = stringResource(R.string.app_name),
              style = MaterialTheme.typography.displaySmall,
              textAlign = TextAlign.Center,
              color = CharcoalText,
            )

            Text(
              text = stringResource(R.string.app_subtitle),
              style = MaterialTheme.typography.titleLarge,
              textAlign = TextAlign.Center,
              color = CharcoalMuted,
            )

            Surface(
              shape = RoundedCornerShape(16.dp),
              color = SereneBlueSoft,
              border = BorderStroke(1.dp, SereneBlue),
              modifier = Modifier.fillMaxWidth(),
            ) {
              Text(
                text = "Descubre patrones, tablas y sumas a tu ritmo. Sin relojes ni prisas.",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = CharcoalText,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
              )
            }
          }
        }

        // Primary Start button
        Button(
          onClick = onStartClick,
          shape = RoundedCornerShape(22.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = SageGreen,
            contentColor = CharcoalText,
          ),
          border = BorderStroke(1.5.dp, SageGreenDeep),
          modifier = Modifier
            .fillMaxWidth()
            .height(66.dp)
            .testTag("start_button"),
        ) {
          Icon(
            imageVector = Icons.Filled.PlayArrow,
            contentDescription = null,
            modifier = Modifier.size(26.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = stringResource(R.string.action_start),
            style = MaterialTheme.typography.titleLarge,
          )
        }

        // Calm corner button
        OutlinedButton(
          onClick = onCalmCornerClick,
          shape = RoundedCornerShape(20.dp),
          border = BorderStroke(1.5.dp, SereneBlue),
          colors = ButtonDefaults.outlinedButtonColors(
            containerColor = CreamSurface,
            contentColor = CharcoalText,
          ),
          modifier = Modifier
            .fillMaxWidth()
            .height(58.dp)
            .testTag("home_calm_button"),
        ) {
          Icon(
            imageVector = Icons.Filled.Spa,
            contentDescription = null,
            tint = SageGreenDeep,
            modifier = Modifier.size(22.dp),
          )
          Spacer(modifier = Modifier.width(10.dp))
          Text(
            text = stringResource(R.string.action_calm_corner),
            style = MaterialTheme.typography.titleMedium,
          )
        }

        if (totalBloomsEarned > 0) {
          OutlinedButton(
            onClick = onViewGardenClick,
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.5.dp, SageGreen),
            colors = ButtonDefaults.outlinedButtonColors(
              containerColor = SageGreenSoft,
              contentColor = CharcoalText,
            ),
            modifier = Modifier
              .fillMaxWidth()
              .height(56.dp)
              .testTag("home_view_garden_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.LocalFlorist,
              contentDescription = null,
              tint = SageGreenDeep,
              modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = "Ver mi jardín ($totalBloomsEarned elementos)",
              style = MaterialTheme.typography.titleMedium,
            )
          }
        }

        Spacer(modifier = Modifier.height(12.dp))
      }
    }
  }
}
