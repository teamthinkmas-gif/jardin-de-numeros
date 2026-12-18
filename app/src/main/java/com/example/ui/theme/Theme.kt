package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val CalmLightColorScheme = lightColorScheme(
  primary = SereneBlue,
  onPrimary = CharcoalText,
  primaryContainer = SereneBlueSoft,
  onPrimaryContainer = CharcoalText,
  secondary = SageGreen,
  onSecondary = CharcoalText,
  secondaryContainer = SageGreenSoft,
  onSecondaryContainer = CharcoalText,
  tertiary = SoftPeach,
  onTertiary = CharcoalText,
  tertiaryContainer = SoftPeachSoft,
  onTertiaryContainer = CharcoalText,
  background = CreamBackground,
  onBackground = CharcoalText,
  surface = CreamSurface,
  onSurface = CharcoalText,
  surfaceVariant = SandBeige,
  onSurfaceVariant = CharcoalMuted,
  outline = CreamCardBorder,
  outlineVariant = CreamCardBorder,
)

private val CalmShapes = Shapes(
  small = RoundedCornerShape(12.dp),
  medium = RoundedCornerShape(18.dp),
  large = RoundedCornerShape(24.dp),
  extraLarge = RoundedCornerShape(30.dp),
)

@Composable
fun JardinDeNumerosTheme(
  content: @Composable () -> Unit,
) {
  MaterialTheme(
    colorScheme = CalmLightColorScheme,
    typography = JardinTypography,
    shapes = CalmShapes,
    content = content,
  )
}
