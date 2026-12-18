package com.example.model

enum class LevelType {
  SEQUENCE,
  GRID,
  RELATION,
}

enum class PictogramType {
  STEP_FORWARD,
  STEP_BACK,
  GRID_MISSING,
  ADD_RELATION,
  SUBTRACT_RELATION,
}

enum class InputMode {
  OPTIONS,
  KEYPAD,
}

data class RelationRow(
  val left: Int,
  val middle: Int,
  val right: Int?,
)

sealed interface ChallengeLayout {
  data class Sequence(
    val items: List<Int?>,
    val stepLabel: String,
  ) : ChallengeLayout

  data class Grid(
    val rows: List<List<Int?>>,
    val gridSize: Int,
    val ruleLabel: String,
  ) : ChallengeLayout

  data class Relation(
    val rows: List<RelationRow>,
    val operatorSymbol: String,
  ) : ChallengeLayout
}

data class NumberExercise(
  val id: String,
  val levelId: Int,
  val title: String,
  val spokenPrompt: String,
  val pictogram: PictogramType,
  val layout: ChallengeLayout,
  val correctAnswer: Int,
  val options: List<Int>,
  val kindHint: String,
  val visualHintRule: String,
)

data class LevelInfo(
  val id: Int,
  val title: String,
  val subtitle: String,
  val description: String,
  val type: LevelType,
  val pictogram: PictogramType,
  val exercises: List<NumberExercise>,
)
