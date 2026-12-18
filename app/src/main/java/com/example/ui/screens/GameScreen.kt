package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ChallengeLayout
import com.example.model.InputMode
import com.example.model.NumberExercise
import com.example.ui.components.BaseTenVisual
import com.example.ui.components.CalmNumericKeypad
import com.example.ui.components.CalmTopBar
import com.example.ui.components.InstructionPictogram
import com.example.ui.components.VisualLegendBar
import com.example.ui.components.ZenGardenProgressStrip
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
import com.example.ui.theme.SoftPeachDeep
import com.example.ui.theme.SoftPeachSoft
import com.example.ui.viewmodel.AnswerFeedback
import com.example.ui.viewmodel.JardinUiState

@Composable
fun GameScreen(
  uiState: JardinUiState,
  onBack: () -> Unit,
  onToggleMute: () -> Unit,
  onOpenCalmCorner: () -> Unit,
  onSpeakPrompt: (String) -> Unit,
  onToggleConcreteSupports: () -> Unit,
  onShowHint: () -> Unit,
  onSetInputMode: (InputMode) -> Unit,
  onSelectOption: (Int) -> Unit,
  onKeypadDigit: (Int) -> Unit,
  onKeypadBackspace: () -> Unit,
  onKeypadSubmit: () -> Unit,
  onNextClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val exercise = uiState.currentExercise
  val totalInLevel = uiState.activeLevel.exercises.size
  val stepText = "Reto ${uiState.currentExerciseIndex + 1} de $totalInLevel"

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(CreamBackground),
  ) {
    CalmTopBar(
      title = stepText,
      isMuted = uiState.isMuted,
      onToggleMute = onToggleMute,
      onOpenCalmCorner = onOpenCalmCorner,
      onBack = onBack,
    )

    Box(
      modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 18.dp, vertical = 10.dp),
      contentAlignment = Alignment.TopCenter,
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .widthIn(max = 640.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        // Gentle Zen Garden progress strip
        ZenGardenProgressStrip(
          solvedCount = uiState.solvedInCurrentLevel,
          totalCount = totalInLevel,
        )

        // Single Challenge Card
        ChallengeCard(
          exercise = exercise,
          isSolved = uiState.feedback == AnswerFeedback.CORRECT,
          showConcreteSupports = uiState.showConcreteSupports,
          onSpeakPrompt = { onSpeakPrompt(exercise.spokenPrompt) },
          onToggleConcreteSupports = onToggleConcreteSupports,
          onNumberTap = { num -> onSpeakPrompt(num.toString()) },
        )

        // Kind hint button / automatic soft peach visual hint
        if (uiState.showVisualHint && uiState.feedback != AnswerFeedback.CORRECT) {
          Surface(
            shape = RoundedCornerShape(20.dp),
            color = SoftPeachSoft,
            border = BorderStroke(1.5.dp, SoftPeach),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("kind_hint_card"),
          ) {
            Row(
              modifier = Modifier.padding(16.dp),
              verticalAlignment = Alignment.Top,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Icon(
                imageVector = Icons.Filled.Lightbulb,
                contentDescription = "Pista visual",
                tint = SoftPeachDeep,
                modifier = Modifier.size(26.dp),
              )
              Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                  text = if (uiState.feedback == AnswerFeedback.TRY_AGAIN_GENTLE) {
                    "Prueba otra vez con esta pista:"
                  } else {
                    "Pista tranquila:"
                  },
                  style = MaterialTheme.typography.titleMedium,
                  color = CharcoalText,
                )
                Text(
                  text = exercise.kindHint,
                  style = MaterialTheme.typography.bodyLarge,
                  color = CharcoalText,
                )
                Surface(
                  shape = RoundedCornerShape(12.dp),
                  color = CreamSurface,
                  border = BorderStroke(1.dp, SoftPeach),
                ) {
                  Text(
                    text = exercise.visualHintRule,
                    style = MaterialTheme.typography.titleMedium,
                    color = CharcoalText,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                  )
                }
              }
            }
          }
        } else if (uiState.feedback != AnswerFeedback.CORRECT) {
          OutlinedButton(
            onClick = onShowHint,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.5.dp, SoftPeach),
            colors = ButtonDefaults.outlinedButtonColors(
              containerColor = CreamSurface,
              contentColor = CharcoalText,
            ),
            modifier = Modifier
              .height(48.dp)
              .testTag("show_hint_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Lightbulb,
              contentDescription = null,
              tint = SoftPeachDeep,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = stringResource(R.string.action_hint),
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }

        // UDL Action & Expression: Choose between Large Options or On-Screen Numeric Keypad
        if (uiState.feedback != AnswerFeedback.CORRECT) {
          InputModeToggleBar(
            inputMode = uiState.inputMode,
            onSelectMode = onSetInputMode,
          )

          when (uiState.inputMode) {
            InputMode.OPTIONS -> {
              OptionsGrid(
                options = exercise.options,
                selectedOption = uiState.selectedOption,
                feedback = uiState.feedback,
                showConcreteSupports = uiState.showConcreteSupports,
                onOptionClick = onSelectOption,
              )
            }
            InputMode.KEYPAD -> {
              CalmNumericKeypad(
                typedValue = uiState.keypadText,
                onDigitClick = onKeypadDigit,
                onBackspaceClick = onKeypadBackspace,
                onSubmitClick = onKeypadSubmit,
                enabled = true,
              )
            }
          }
        }

        // Calm positive reinforcement & Next button
        AnimatedVisibility(
          visible = uiState.feedback == AnswerFeedback.CORRECT,
          enter = fadeIn(),
          exit = fadeOut(),
        ) {
          Surface(
            shape = RoundedCornerShape(22.dp),
            color = SageGreenSoft,
            border = BorderStroke(1.8.dp, SageGreen),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("correct_feedback_card"),
          ) {
            Column(
              modifier = Modifier.padding(18.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.CheckCircle,
                  contentDescription = "Respuesta correcta",
                  tint = SageGreenDeep,
                  modifier = Modifier.size(28.dp),
                )
                Column {
                  Text(
                    text = "¡Muy bien! Encontraste el ${exercise.correctAnswer}.",
                    style = MaterialTheme.typography.titleLarge,
                    color = CharcoalText,
                  )
                  Text(
                    text = "Un nuevo elemento creció en tu jardín zen.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = CharcoalMuted,
                  )
                }
              }

              Button(
                onClick = onNextClick,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                  containerColor = SageGreen,
                  contentColor = CharcoalText,
                ),
                border = BorderStroke(1.5.dp, SageGreenDeep),
                modifier = Modifier
                  .fillMaxWidth()
                  .height(60.dp)
                  .testTag("next_challenge_button"),
              ) {
                Text(
                  text = if (uiState.isLastExercise) {
                    stringResource(R.string.action_finish_garden)
                  } else {
                    stringResource(R.string.action_next)
                  },
                  style = MaterialTheme.typography.titleMedium,
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                  contentDescription = null,
                  modifier = Modifier.size(22.dp),
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(20.dp))
      }
    }
  }
}

@Composable
private fun ChallengeCard(
  exercise: NumberExercise,
  isSolved: Boolean,
  showConcreteSupports: Boolean,
  onSpeakPrompt: () -> Unit,
  onToggleConcreteSupports: () -> Unit,
  onNumberTap: (Int) -> Unit,
) {
  Surface(
    shape = RoundedCornerShape(24.dp),
    color = CreamSurface,
    border = BorderStroke(1.5.dp, CreamCardBorder),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.padding(18.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Instruction header with pictogram and Speak button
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
            shape = RoundedCornerShape(14.dp),
            color = SereneBlueSoft,
            border = BorderStroke(1.dp, SereneBlue),
          ) {
            Box(modifier = Modifier.padding(8.dp)) {
              InstructionPictogram(type = exercise.pictogram, size = 40.dp)
            }
          }
          Spacer(modifier = Modifier.width(12.dp))
          Text(
            text = exercise.title,
            style = MaterialTheme.typography.titleMedium,
            color = CharcoalText,
          )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Surface(
          onClick = onSpeakPrompt,
          shape = RoundedCornerShape(14.dp),
          color = SereneBlueSoft,
          border = BorderStroke(1.dp, SereneBlue),
          modifier = Modifier.testTag("listen_button"),
        ) {
          Row(
            modifier = Modifier
              .height(48.dp)
              .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.VolumeUp,
              contentDescription = stringResource(R.string.action_listen),
              tint = CharcoalText,
              modifier = Modifier.size(20.dp),
            )
            Text(
              text = stringResource(R.string.action_listen),
              style = MaterialTheme.typography.bodyMedium,
              fontWeight = FontWeight.SemiBold,
              color = CharcoalText,
            )
          }
        }
      }

      // Visual support toggle + legend
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (showConcreteSupports) {
          VisualLegendBar()
        } else {
          Spacer(modifier = Modifier.width(1.dp))
        }
        Surface(
          onClick = onToggleConcreteSupports,
          shape = RoundedCornerShape(14.dp),
          color = CreamBackground,
          border = BorderStroke(1.dp, CreamCardBorder),
          modifier = Modifier.testTag("toggle_blocks_button"),
        ) {
          Row(
            modifier = Modifier
              .height(48.dp)
              .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(
              imageVector = if (showConcreteSupports) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
              contentDescription = "Mostrar u ocultar bloques visuales",
              tint = CharcoalMuted,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = if (showConcreteSupports) "Ocultar bloques" else "Ver bloques",
              style = MaterialTheme.typography.bodyMedium,
              color = CharcoalText,
            )
          }
        }
      }

      // Main challenge distribution layout
      when (val layout = exercise.layout) {
        is ChallengeLayout.Sequence -> {
          SequenceLayoutView(
            items = layout.items,
            solvedAnswer = if (isSolved) exercise.correctAnswer else null,
            showConcreteSupports = showConcreteSupports,
            onNumberTap = onNumberTap,
          )
        }
        is ChallengeLayout.Grid -> {
          GridLayoutView(
            rows = layout.rows,
            solvedAnswer = if (isSolved) exercise.correctAnswer else null,
            showConcreteSupports = showConcreteSupports,
            onNumberTap = onNumberTap,
          )
        }
        is ChallengeLayout.Relation -> {
          RelationLayoutView(
            rows = layout.rows,
            operatorSymbol = layout.operatorSymbol,
            solvedAnswer = if (isSolved) exercise.correctAnswer else null,
            showConcreteSupports = showConcreteSupports,
            onNumberTap = onNumberTap,
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SequenceLayoutView(
  items: List<Int?>,
  solvedAnswer: Int?,
  showConcreteSupports: Boolean,
  onNumberTap: (Int) -> Unit,
) {
  FlowRow(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
    verticalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    items.forEach { value ->
      val displayValue = value ?: solvedAnswer
      val isMissingSlot = value == null
      NumberTile(
        value = displayValue,
        isMissingSlot = isMissingSlot,
        isSolved = solvedAnswer != null,
        showConcreteSupports = showConcreteSupports,
        onTap = { displayValue?.let(onNumberTap) },
      )
    }
  }
}

@Composable
private fun GridLayoutView(
  rows: List<List<Int?>>,
  solvedAnswer: Int?,
  showConcreteSupports: Boolean,
  onNumberTap: (Int) -> Unit,
) {
  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(10.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    rows.forEach { row ->
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
      ) {
        row.forEach { cell ->
          val displayValue = cell ?: solvedAnswer
          val isMissingSlot = cell == null
          NumberTile(
            value = displayValue,
            isMissingSlot = isMissingSlot,
            isSolved = solvedAnswer != null,
            showConcreteSupports = showConcreteSupports,
            onTap = { displayValue?.let(onNumberTap) },
            modifier = Modifier.weight(1f),
          )
        }
      }
    }
  }
}

@Composable
private fun RelationLayoutView(
  rows: List<com.example.model.RelationRow>,
  operatorSymbol: String,
  solvedAnswer: Int?,
  showConcreteSupports: Boolean,
  onNumberTap: (Int) -> Unit,
) {
  Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    rows.forEach { row ->
      val rightVal = row.right ?: solvedAnswer
      val isMissing = row.right == null
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(18.dp))
          .background(CreamBackground)
          .border(1.dp, CreamCardBorder, RoundedCornerShape(18.dp))
          .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        NumberTile(
          value = row.left,
          isMissingSlot = false,
          isSolved = false,
          showConcreteSupports = showConcreteSupports,
          compact = true,
          onTap = { onNumberTap(row.left) },
          modifier = Modifier.weight(1f),
        )
        Text(
          text = operatorSymbol,
          fontSize = 22.sp,
          fontWeight = FontWeight.Bold,
          color = SereneBlueDeep,
          modifier = Modifier.padding(horizontal = 2.dp),
        )
        NumberTile(
          value = row.middle,
          isMissingSlot = false,
          isSolved = false,
          showConcreteSupports = showConcreteSupports,
          compact = true,
          onTap = { onNumberTap(row.middle) },
          modifier = Modifier.weight(1f),
        )
        Text(
          text = "=",
          fontSize = 22.sp,
          fontWeight = FontWeight.Bold,
          color = CharcoalMuted,
          modifier = Modifier.padding(horizontal = 2.dp),
        )
        NumberTile(
          value = rightVal,
          isMissingSlot = isMissing,
          isSolved = solvedAnswer != null,
          showConcreteSupports = showConcreteSupports,
          compact = true,
          onTap = { rightVal?.let(onNumberTap) },
          modifier = Modifier.weight(1f),
        )
      }
    }
  }
}

@Composable
private fun NumberTile(
  value: Int?,
  isMissingSlot: Boolean,
  isSolved: Boolean,
  showConcreteSupports: Boolean,
  onTap: () -> Unit,
  modifier: Modifier = Modifier,
  compact: Boolean = false,
) {
  val bg = when {
    isMissingSlot && isSolved -> SageGreenSoft
    isMissingSlot -> SoftPeachSoft
    else -> SereneBlueSoft
  }
  val border = when {
    isMissingSlot && isSolved -> SageGreenDeep
    isMissingSlot -> SoftPeachDeep
    else -> SereneBlue
  }

  Surface(
    onClick = onTap,
    shape = RoundedCornerShape(16.dp),
    color = bg,
    border = BorderStroke(1.8.dp, border),
    modifier = modifier.widthIn(min = if (compact) 60.dp else 72.dp),
  ) {
    Column(
      modifier = Modifier.padding(
        horizontal = if (compact) 6.dp else 10.dp,
        vertical = if (compact) 8.dp else 10.dp,
      ),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Text(
        text = value?.toString() ?: "?",
        fontSize = if (compact) 22.sp else 26.sp,
        fontWeight = FontWeight.Bold,
        color = CharcoalText,
        textAlign = TextAlign.Center,
      )
      if (showConcreteSupports && value != null) {
        BaseTenVisual(number = value, compact = true)
      } else if (showConcreteSupports && value == null) {
        Text(
          text = "casilla",
          style = MaterialTheme.typography.bodyMedium,
          color = CharcoalMuted,
          fontSize = 12.sp,
        )
      }
    }
  }
}

@Composable
private fun InputModeToggleBar(
  inputMode: InputMode,
  onSelectMode: (InputMode) -> Unit,
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(18.dp))
      .background(CreamSurface)
      .border(1.5.dp, CreamCardBorder, RoundedCornerShape(18.dp))
      .padding(6.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    Surface(
      onClick = { onSelectMode(InputMode.OPTIONS) },
      shape = RoundedCornerShape(14.dp),
      color = if (inputMode == InputMode.OPTIONS) SereneBlueSoft else CreamSurface,
      border = if (inputMode == InputMode.OPTIONS) BorderStroke(1.5.dp, SereneBlue) else null,
      modifier = Modifier
        .weight(1f)
        .height(48.dp)
        .testTag("mode_options_button"),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
      ) {
        Icon(
          imageVector = Icons.Filled.GridView,
          contentDescription = null,
          tint = CharcoalText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "Opciones",
          style = MaterialTheme.typography.labelLarge,
          color = CharcoalText,
        )
      }
    }

    Surface(
      onClick = { onSelectMode(InputMode.KEYPAD) },
      shape = RoundedCornerShape(14.dp),
      color = if (inputMode == InputMode.KEYPAD) SereneBlueSoft else CreamSurface,
      border = if (inputMode == InputMode.KEYPAD) BorderStroke(1.5.dp, SereneBlue) else null,
      modifier = Modifier
        .weight(1f)
        .height(48.dp)
        .testTag("mode_keypad_button"),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
      ) {
        Icon(
          imageVector = Icons.Filled.Dialpad,
          contentDescription = null,
          tint = CharcoalText,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "Teclado",
          style = MaterialTheme.typography.labelLarge,
          color = CharcoalText,
        )
      }
    }
  }
}

@Composable
private fun OptionsGrid(
  options: List<Int>,
  selectedOption: Int?,
  feedback: AnswerFeedback,
  showConcreteSupports: Boolean,
  onOptionClick: (Int) -> Unit,
) {
  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    options.chunked(2).forEach { pair ->
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        pair.forEach { option ->
          val isSelected = selectedOption == option
          val bg = when {
            isSelected && feedback == AnswerFeedback.TRY_AGAIN_GENTLE -> SoftPeachSoft
            else -> CreamSurface
          }
          val border = when {
            isSelected && feedback == AnswerFeedback.TRY_AGAIN_GENTLE -> SoftPeach
            else -> SereneBlue
          }

          Surface(
            onClick = { onOptionClick(option) },
            shape = RoundedCornerShape(20.dp),
            color = bg,
            border = BorderStroke(1.8.dp, border),
            modifier = Modifier
              .weight(1f)
              .height(if (showConcreteSupports) 92.dp else 72.dp)
              .testTag("option_button_$option"),
          ) {
            Column(
              modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.Center,
            ) {
              Text(
                text = option.toString(),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = CharcoalText,
              )
              if (showConcreteSupports) {
                Spacer(modifier = Modifier.height(4.dp))
                BaseTenVisual(number = option, compact = true)
              }
            }
          }
        }
      }
    }
  }
}
