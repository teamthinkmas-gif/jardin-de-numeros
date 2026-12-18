package com.example

import com.example.data.ExerciseCatalog
import com.example.model.ChallengeLayout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExerciseCatalogTest {
  @Test
  fun allLevelsHaveAtLeastFourValidExercises() {
    assertEquals(3, ExerciseCatalog.levels.size)

    ExerciseCatalog.levels.forEach { level ->
      assertTrue(
        "Level ${level.id} should have at least 4 exercises",
        level.exercises.size >= 4,
      )
      level.exercises.forEach { exercise ->
        assertTrue(
          "Correct answer ${exercise.correctAnswer} missing from options in ${exercise.id}",
          exercise.options.contains(exercise.correctAnswer),
        )
        assertEquals(4, exercise.options.distinct().size)

        when (val layout = exercise.layout) {
          is ChallengeLayout.Sequence -> {
            assertEquals(1, layout.items.count { it == null })
          }
          is ChallengeLayout.Grid -> {
            val missingCount = layout.rows.flatten().count { it == null }
            assertEquals(1, missingCount)
          }
          is ChallengeLayout.Relation -> {
            assertEquals(1, layout.rows.count { it.right == null })
            val lastRow = layout.rows.last()
            val expected = if (layout.operatorSymbol == "+") {
              lastRow.left + lastRow.middle
            } else {
              lastRow.left - lastRow.middle
            }
            assertEquals(expected, exercise.correctAnswer)
          }
        }
      }
    }
  }
}
