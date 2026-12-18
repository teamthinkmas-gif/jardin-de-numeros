package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.model.InputMode
import com.example.ui.screens.CalmCornerScreen
import com.example.ui.screens.GameScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LevelSelectorScreen
import com.example.ui.screens.RewardsScreen
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.JardinDeNumerosTheme
import com.example.ui.viewmodel.JardinViewModel

object JardinRoutes {
  const val HOME = "home"
  const val LEVELS = "levels"
  const val GAME = "game"
  const val CALM_CORNER = "calm_corner"
  const val REWARDS = "rewards"
}

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    val creamArgb = AndroidColor.rgb(0xF8, 0xF7, 0xF2)
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.light(creamArgb, creamArgb),
      navigationBarStyle = SystemBarStyle.light(creamArgb, creamArgb),
    )
    setContent {
      JardinDeNumerosTheme {
        JardinApp()
      }
    }
  }
}

@Composable
fun JardinApp(
  viewModel: JardinViewModel = viewModel(),
) {
  val navController = rememberNavController()
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()

  Scaffold(
    modifier = Modifier
      .fillMaxSize()
      .background(CreamBackground),
    containerColor = CreamBackground,
    contentWindowInsets = WindowInsets.safeDrawing,
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
    ) {
      NavHost(
        navController = navController,
        startDestination = JardinRoutes.HOME,
        enterTransition = { fadeIn(animationSpec = tween(220)) },
        exitTransition = { fadeOut(animationSpec = tween(220)) },
        popEnterTransition = { fadeIn(animationSpec = tween(220)) },
        popExitTransition = { fadeOut(animationSpec = tween(220)) },
      ) {
        composable(JardinRoutes.HOME) {
          HomeScreen(
            isMuted = uiState.isMuted,
            totalBloomsEarned = uiState.totalBloomsEarned,
            onToggleMute = viewModel::toggleMute,
            onStartClick = {
              viewModel.speakText("Elige un nivel para empezar.")
              navController.navigate(JardinRoutes.LEVELS)
            },
            onCalmCornerClick = {
              navController.navigate(JardinRoutes.CALM_CORNER)
            },
            onViewGardenClick = {
              navController.navigate(JardinRoutes.REWARDS)
            },
          )
        }

        composable(JardinRoutes.LEVELS) {
          LevelSelectorScreen(
            isMuted = uiState.isMuted,
            completedLevels = uiState.completedLevels,
            onToggleMute = viewModel::toggleMute,
            onOpenCalmCorner = {
              navController.navigate(JardinRoutes.CALM_CORNER)
            },
            onBack = {
              viewModel.stopSpeaking()
              navController.popBackStack()
            },
            onSelectLevel = { levelId ->
              viewModel.startLevel(levelId)
              navController.navigate(JardinRoutes.GAME)
            },
          )
        }

        composable(JardinRoutes.GAME) {
          GameScreen(
            uiState = uiState,
            onBack = {
              viewModel.stopSpeaking()
              navController.popBackStack()
            },
            onToggleMute = viewModel::toggleMute,
            onOpenCalmCorner = {
              navController.navigate(JardinRoutes.CALM_CORNER)
            },
            onSpeakPrompt = viewModel::speakText,
            onToggleConcreteSupports = viewModel::toggleConcreteSupports,
            onShowHint = viewModel::revealHint,
            onSetInputMode = { mode: InputMode -> viewModel.setInputMode(mode) },
            onSelectOption = viewModel::selectOption,
            onKeypadDigit = viewModel::appendKeypadDigit,
            onKeypadBackspace = viewModel::deleteKeypadDigit,
            onKeypadSubmit = viewModel::submitKeypadAnswer,
            onNextClick = {
              val finished = viewModel.advanceOrFinishLevel()
              if (finished) {
                navController.navigate(JardinRoutes.REWARDS) {
                  popUpTo(JardinRoutes.LEVELS) { inclusive = false }
                }
              }
            },
          )
        }

        composable(JardinRoutes.CALM_CORNER) {
          CalmCornerScreen(
            isMuted = uiState.isMuted,
            onToggleMute = viewModel::toggleMute,
            onSpeakText = viewModel::speakText,
            onContinue = {
              viewModel.stopSpeaking()
              navController.popBackStack()
            },
          )
        }

        composable(JardinRoutes.REWARDS) {
          RewardsScreen(
            levelTitle = uiState.activeLevel.title,
            bloomCount = uiState.solvedInCurrentLevel.coerceAtLeast(5),
            isMuted = uiState.isMuted,
            onToggleMute = viewModel::toggleMute,
            onOpenCalmCorner = {
              navController.navigate(JardinRoutes.CALM_CORNER)
            },
            onPlayAgain = {
              viewModel.startLevel(uiState.activeLevel.id)
              navController.navigate(JardinRoutes.GAME) {
                popUpTo(JardinRoutes.LEVELS) { inclusive = false }
              }
            },
            onChooseLevel = {
              viewModel.stopSpeaking()
              navController.navigate(JardinRoutes.LEVELS) {
                popUpTo(JardinRoutes.HOME) { inclusive = false }
              }
            },
            onGoHome = {
              viewModel.stopSpeaking()
              navController.navigate(JardinRoutes.HOME) {
                popUpTo(JardinRoutes.HOME) { inclusive = true }
              }
            },
          )
        }
      }
    }
  }
}
