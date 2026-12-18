package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.CalmSpeechManager
import com.example.data.ExerciseCatalog
import com.example.data.GardenProgressRepository
import com.example.model.InputMode
import com.example.model.LevelInfo
import com.example.model.NumberExercise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class AnswerFeedback {
  NONE,
  TRY_AGAIN_GENTLE,
  CORRECT,
}

data class JardinUiState(
  val isMuted: Boolean = false,
  val completedLevels: Set<Int> = emptySet(),
  val totalBloomsEarned: Int = 0,
  val activeLevel: LevelInfo = ExerciseCatalog.levels.first(),
  val currentExerciseIndex: Int = 0,
  val solvedInCurrentLevel: Int = 0,
  val inputMode: InputMode = InputMode.OPTIONS,
  val keypadText: String = "",
  val selectedOption: Int? = null,
  val feedback: AnswerFeedback = AnswerFeedback.NONE,
  val showVisualHint: Boolean = false,
  val showConcreteSupports: Boolean = true,
) {
  val currentExercise: NumberExercise
    get() = activeLevel.exercises[currentExerciseIndex.coerceIn(0, activeLevel.exercises.lastIndex)]

  val isLastExercise: Boolean
    get() = currentExerciseIndex >= activeLevel.exercises.lastIndex
}

class JardinViewModel(application: Application) : AndroidViewModel(application) {
  private val repository = GardenProgressRepository(application)
  private val speechManager = CalmSpeechManager(application)

  private val _uiState = MutableStateFlow(JardinUiState())
  val uiState: StateFlow<JardinUiState> = _uiState.asStateFlow()

  init {
    viewModelScope.launch {
      repository.progressFlow.collect { progress ->
        speechManager.setMuted(progress.isMuted)
        _uiState.update { state ->
          state.copy(
            isMuted = progress.isMuted,
            completedLevels = progress.completedLevels,
            totalBloomsEarned = progress.totalBloomsEarned,
          )
        }
      }
    }
  }

  fun toggleMute() {
    val nextMuted = !_uiState.value.isMuted
    speechManager.setMuted(nextMuted)
    viewModelScope.launch {
      repository.setMuted(nextMuted)
    }
    if (!nextMuted) {
      speechManager.speak("Voz activa. Puedes escuchar las instrucciones con calma.", forceEvenIfMuted = true)
    }
  }

  fun speakText(text: String) {
    speechManager.speak(text)
  }

  fun stopSpeaking() {
    speechManager.stop()
  }

  fun startLevel(levelId: Int) {
    val level = ExerciseCatalog.getLevel(levelId)
    _uiState.update {
      it.copy(
        activeLevel = level,
        currentExerciseIndex = 0,
        solvedInCurrentLevel = 0,
        keypadText = "",
        selectedOption = null,
        feedback = AnswerFeedback.NONE,
        showVisualHint = false,
      )
    }
    speechManager.speak(level.exercises.first().spokenPrompt)
  }

  fun setInputMode(mode: InputMode) {
    _uiState.update {
      it.copy(
        inputMode = mode,
        keypadText = "",
        selectedOption = null,
        feedback = if (it.feedback == AnswerFeedback.CORRECT) AnswerFeedback.CORRECT else AnswerFeedback.NONE,
      )
    }
  }

  fun toggleConcreteSupports() {
    _uiState.update { it.copy(showConcreteSupports = !it.showConcreteSupports) }
  }

  fun revealHint() {
    val exercise = _uiState.value.currentExercise
    _uiState.update { it.copy(showVisualHint = true) }
    speechManager.speak(exercise.kindHint)
  }

  fun selectOption(option: Int) {
    if (_uiState.value.feedback == AnswerFeedback.CORRECT) return
    evaluateAnswer(option)
  }

  fun appendKeypadDigit(digit: Int) {
    if (_uiState.value.feedback == AnswerFeedback.CORRECT) return
    val current = _uiState.value.keypadText
    if (current.length >= 2) return
    val updated = if (current == "0") digit.toString() else "$current$digit"
    _uiState.update {
      it.copy(
        keypadText = updated,
        feedback = AnswerFeedback.NONE,
      )
    }
  }

  fun deleteKeypadDigit() {
    if (_uiState.value.feedback == AnswerFeedback.CORRECT) return
    val current = _uiState.value.keypadText
    if (current.isNotEmpty()) {
      _uiState.update {
        it.copy(
          keypadText = current.dropLast(1),
          feedback = AnswerFeedback.NONE,
        )
      }
    }
  }

  fun submitKeypadAnswer() {
    if (_uiState.value.feedback == AnswerFeedback.CORRECT) return
    val parsed = _uiState.value.keypadText.toIntOrNull() ?: return
    evaluateAnswer(parsed)
  }

  private fun evaluateAnswer(answer: Int) {
    val state = _uiState.value
    val exercise = state.currentExercise
    if (answer == exercise.correctAnswer) {
      val nextSolved = (state.solvedInCurrentLevel + 1).coerceAtMost(state.activeLevel.exercises.size)
      _uiState.update {
        it.copy(
          selectedOption = answer,
          keypadText = answer.toString(),
          feedback = AnswerFeedback.CORRECT,
          solvedInCurrentLevel = nextSolved,
        )
      }
      speechManager.speak("Muy bien. El número es $answer. Tu jardín creció.")
    } else {
      _uiState.update {
        it.copy(
          selectedOption = answer,
          feedback = AnswerFeedback.TRY_AGAIN_GENTLE,
          showVisualHint = true,
        )
      }
      speechManager.speak("Casi. ${exercise.kindHint}")
    }
  }

  /**
   * Advances to the next exercise, or returns true when the level is finished.
   */
  fun advanceOrFinishLevel(): Boolean {
    val state = _uiState.value
    if (state.isLastExercise) {
      viewModelScope.launch {
        repository.recordLevelCompleted(
          levelId = state.activeLevel.id,
          bloomsGrown = state.activeLevel.exercises.size,
        )
      }
      speechManager.speak("Completaste el nivel. Mira cómo creció tu jardín.")
      return true
    } else {
      val nextIndex = state.currentExerciseIndex + 1
      val nextExercise = state.activeLevel.exercises[nextIndex]
      _uiState.update {
        it.copy(
          currentExerciseIndex = nextIndex,
          keypadText = "",
          selectedOption = null,
          feedback = AnswerFeedback.NONE,
          showVisualHint = false,
        )
      }
      speechManager.speak(nextExercise.spokenPrompt)
      return false
    }
  }

  override fun onCleared() {
    super.onCleared()
    speechManager.release()
  }
}
