package com.example.data

import com.example.model.ChallengeLayout
import com.example.model.LevelInfo
import com.example.model.LevelType
import com.example.model.NumberExercise
import com.example.model.PictogramType
import com.example.model.RelationRow

object ExerciseCatalog {

  val levels: List<LevelInfo> = listOf(
    LevelInfo(
      id = 1,
      title = "Nivel 1: Descubrir el patrón",
      subtitle = "Filas de números",
      description = "Observa cuánto cambia cada casilla para encontrar el número que falta.",
      type = LevelType.SEQUENCE,
      pictogram = PictogramType.STEP_FORWARD,
      exercises = listOf(
        NumberExercise(
          id = "n1_e1",
          levelId = 1,
          title = "Completa la fila sumando de 2 en 2.",
          spokenPrompt = "Nivel uno, reto uno. Completa la fila sumando de dos en dos. Dos, cuatro, seis, ocho, qué número sigue.",
          pictogram = PictogramType.STEP_FORWARD,
          layout = ChallengeLayout.Sequence(
            items = listOf(2, 4, 6, 8, null),
            stepLabel = "+ 2",
          ),
          correctAnswer = 10,
          options = listOf(9, 10, 11, 12),
          kindHint = "Cada casilla suma 2 al número anterior. A 8 súmale 2.",
          visualHintRule = "8 + 2 = ?",
        ),
        NumberExercise(
          id = "n1_e2",
          levelId = 1,
          title = "Encuentra el número que falta en la fila.",
          spokenPrompt = "Completa la fila. Cinco, diez, quince, casilla vacía, veinticinco.",
          pictogram = PictogramType.STEP_FORWARD,
          layout = ChallengeLayout.Sequence(
            items = listOf(5, 10, 15, null, 25),
            stepLabel = "+ 5",
          ),
          correctAnswer = 20,
          options = listOf(18, 20, 22, 24),
          kindHint = "Cada casilla avanza de 5 en 5. A 15 súmale 5.",
          visualHintRule = "15 + 5 = ?",
        ),
        NumberExercise(
          id = "n1_e3",
          levelId = 1,
          title = "Sigue el patrón de la fila.",
          spokenPrompt = "Sigue el patrón de la fila. Tres, seis, nueve, doce, qué número falta.",
          pictogram = PictogramType.STEP_FORWARD,
          layout = ChallengeLayout.Sequence(
            items = listOf(3, 6, 9, 12, null),
            stepLabel = "+ 3",
          ),
          correctAnswer = 15,
          options = listOf(13, 14, 15, 16),
          kindHint = "Cada paso suma 3. A 12 súmale 3.",
          visualHintRule = "12 + 3 = ?",
        ),
        NumberExercise(
          id = "n1_e4",
          levelId = 1,
          title = "Avanza de 10 en 10 en la fila.",
          spokenPrompt = "Avanza de diez en diez. Diez, veinte, treinta, casilla vacía, cincuenta.",
          pictogram = PictogramType.STEP_FORWARD,
          layout = ChallengeLayout.Sequence(
            items = listOf(10, 20, 30, null, 50),
            stepLabel = "+ 10",
          ),
          correctAnswer = 40,
          options = listOf(35, 40, 45, 60),
          kindHint = "Cada casilla suma una decena, que son 10 unidades. Suma 10 a 30.",
          visualHintRule = "30 + 10 = ?",
        ),
        NumberExercise(
          id = "n1_e5",
          levelId = 1,
          title = "Esta fila baja paso a paso. ¿Cuál falta?",
          spokenPrompt = "Esta fila baja de dos en dos. Dieciocho, dieciséis, catorce, casilla vacía, diez.",
          pictogram = PictogramType.STEP_BACK,
          layout = ChallengeLayout.Sequence(
            items = listOf(18, 16, 14, null, 10),
            stepLabel = "- 2",
          ),
          correctAnswer = 12,
          options = listOf(11, 12, 13, 15),
          kindHint = "Cada casilla resta 2 al número anterior. A 14 réstale 2.",
          visualHintRule = "14 - 2 = ?",
        ),
      ),
    ),
    LevelInfo(
      id = 2,
      title = "Nivel 2: El número perdido",
      subtitle = "Cuadrículas 2x2 y 3x3",
      description = "Mira las filas y columnas de la tabla para completar la casilla vacía.",
      type = LevelType.GRID,
      pictogram = PictogramType.GRID_MISSING,
      exercises = listOf(
        NumberExercise(
          id = "n2_e1",
          levelId = 2,
          title = "Encuentra el número perdido en la tabla.",
          spokenPrompt = "Nivel dos, reto uno. En la primera fila hay cuatro y seis. En la segunda fila hay diez y una casilla vacía.",
          pictogram = PictogramType.GRID_MISSING,
          layout = ChallengeLayout.Grid(
            rows = listOf(
              listOf(4, 6),
              listOf(10, null),
            ),
            gridSize = 2,
            ruleLabel = "Cada fila suma 2",
          ),
          correctAnswer = 12,
          options = listOf(11, 12, 14, 16),
          kindHint = "En la primera fila: 4 + 2 = 6. Haz lo mismo abajo: suma 2 a 10.",
          visualHintRule = "10 + 2 = ?",
        ),
        NumberExercise(
          id = "n2_e2",
          levelId = 2,
          title = "Observa la fila de arriba y completa la de abajo.",
          spokenPrompt = "Observa la fila de arriba: cinco y ocho. Abajo está diez y la casilla vacía.",
          pictogram = PictogramType.GRID_MISSING,
          layout = ChallengeLayout.Grid(
            rows = listOf(
              listOf(5, 8),
              listOf(10, null),
            ),
            gridSize = 2,
            ruleLabel = "Cada fila suma 3",
          ),
          correctAnswer = 13,
          options = listOf(11, 12, 13, 15),
          kindHint = "De 5 a 8 se suman 3. Suma 3 al número 10.",
          visualHintRule = "10 + 3 = ?",
        ),
        NumberExercise(
          id = "n2_e3",
          levelId = 2,
          title = "Completa el centro de esta tabla numérica.",
          spokenPrompt = "Tabla de tres por tres. Primera fila: once, doce, trece. Segunda fila: veintiuno, casilla vacía, veintitrés.",
          pictogram = PictogramType.GRID_MISSING,
          layout = ChallengeLayout.Grid(
            rows = listOf(
              listOf(11, 12, 13),
              listOf(21, null, 23),
              listOf(31, 32, 33),
            ),
            gridSize = 3,
            ruleLabel = "Cada fila suma 1",
          ),
          correctAnswer = 22,
          options = listOf(20, 22, 24, 25),
          kindHint = "En cada fila los números suben de 1 en 1. Después de 21 sigue 22.",
          visualHintRule = "21 + 1 = ?",
        ),
        NumberExercise(
          id = "n2_e4",
          levelId = 2,
          title = "Descubre el número de la esquina.",
          spokenPrompt = "Cada fila sube de dos en dos. La última fila tiene veintidós, veinticuatro y la casilla vacía.",
          pictogram = PictogramType.GRID_MISSING,
          layout = ChallengeLayout.Grid(
            rows = listOf(
              listOf(2, 4, 6),
              listOf(12, 14, 16),
              listOf(22, 24, null),
            ),
            gridSize = 3,
            ruleLabel = "Cada fila suma 2",
          ),
          correctAnswer = 26,
          options = listOf(25, 26, 28, 30),
          kindHint = "En cada fila sumamos 2 hacia la derecha. A 24 súmale 2.",
          visualHintRule = "24 + 2 = ?",
        ),
        NumberExercise(
          id = "n2_e5",
          levelId = 2,
          title = "Mira las filas y columnas para hallar el número.",
          spokenPrompt = "Observa la última fila: nueve, casilla vacía, once.",
          pictogram = PictogramType.GRID_MISSING,
          layout = ChallengeLayout.Grid(
            rows = listOf(
              listOf(3, 4, 5),
              listOf(6, 7, 8),
              listOf(9, null, 11),
            ),
            gridSize = 3,
            ruleLabel = "Cada fila suma 1",
          ),
          correctAnswer = 10,
          options = listOf(8, 10, 12, 13),
          kindHint = "Entre el 9 y el 11 falta un número. En cada columna también sube 3: 4, 7 y 10.",
          visualHintRule = "9 + 1 = ?",
        ),
      ),
    ),
    LevelInfo(
      id = 3,
      title = "Nivel 3: Relaciones sencillas",
      subtitle = "Sumas y restas en filas",
      description = "El número de la derecha se forma sumando o restando los dos números de la izquierda.",
      type = LevelType.RELATION,
      pictogram = PictogramType.ADD_RELATION,
      exercises = listOf(
        NumberExercise(
          id = "n3_e1",
          levelId = 3,
          title = "Observa cómo se forma el número de la derecha.",
          spokenPrompt = "Nivel tres, reto uno. Primera fila: tres y cuatro dan siete. Segunda fila: cinco y dos dan siete. Tercera fila: seis y tres, qué número va a la derecha.",
          pictogram = PictogramType.ADD_RELATION,
          layout = ChallengeLayout.Relation(
            rows = listOf(
              RelationRow(3, 4, 7),
              RelationRow(5, 2, 7),
              RelationRow(6, 3, null),
            ),
            operatorSymbol = "+",
          ),
          correctAnswer = 9,
          options = listOf(8, 9, 10, 12),
          kindHint = "Si sumas los dos números de la izquierda obtienes el de la derecha. Suma 6 más 3.",
          visualHintRule = "6 + 3 = ?",
        ),
        NumberExercise(
          id = "n3_e2",
          levelId = 3,
          title = "Junta los dos números de la izquierda.",
          spokenPrompt = "Primera fila: diez y cinco dan quince. Segunda fila: veinte y cuatro dan veinticuatro. Tercera fila: diez y ocho, qué número va a la derecha.",
          pictogram = PictogramType.ADD_RELATION,
          layout = ChallengeLayout.Relation(
            rows = listOf(
              RelationRow(10, 5, 15),
              RelationRow(20, 4, 24),
              RelationRow(10, 8, null),
            ),
            operatorSymbol = "+",
          ),
          correctAnswer = 18,
          options = listOf(16, 18, 19, 28),
          kindHint = "Suma el primer número y el segundo: 10 + 5 = 15. Ahora suma 10 + 8.",
          visualHintRule = "10 + 8 = ?",
        ),
        NumberExercise(
          id = "n3_e3",
          levelId = 3,
          title = "Observa esta relación de resta.",
          spokenPrompt = "Primera fila: nueve menos tres da seis. Segunda fila: ocho menos dos da seis. Tercera fila: diez menos cuatro, qué número va a la derecha.",
          pictogram = PictogramType.SUBTRACT_RELATION,
          layout = ChallengeLayout.Relation(
            rows = listOf(
              RelationRow(9, 3, 6),
              RelationRow(8, 2, 6),
              RelationRow(10, 4, null),
            ),
            operatorSymbol = "-",
          ),
          correctAnswer = 6,
          options = listOf(4, 5, 6, 14),
          kindHint = "Al primer número se le resta el segundo: 9 - 3 = 6. Ahora calcula 10 - 4.",
          visualHintRule = "10 - 4 = ?",
        ),
        NumberExercise(
          id = "n3_e4",
          levelId = 3,
          title = "Calcula el número que falta a la derecha.",
          spokenPrompt = "Primera fila: siete y cinco dan doce. Segunda fila: ocho y seis dan catorce. Tercera fila: nueve y cuatro, qué número falta.",
          pictogram = PictogramType.ADD_RELATION,
          layout = ChallengeLayout.Relation(
            rows = listOf(
              RelationRow(7, 5, 12),
              RelationRow(8, 6, 14),
              RelationRow(9, 4, null),
            ),
            operatorSymbol = "+",
          ),
          correctAnswer = 13,
          options = listOf(11, 12, 13, 14),
          kindHint = "En cada fila sumamos los dos números de la izquierda. Calcula 9 + 4.",
          visualHintRule = "9 + 4 = ?",
        ),
        NumberExercise(
          id = "n3_e5",
          levelId = 3,
          title = "Encuentra el resultado de la resta.",
          spokenPrompt = "Primera fila: quince menos cinco da diez. Segunda fila: catorce menos tres da once. Tercera fila: dieciséis menos cuatro, qué número va a la derecha.",
          pictogram = PictogramType.SUBTRACT_RELATION,
          layout = ChallengeLayout.Relation(
            rows = listOf(
              RelationRow(15, 5, 10),
              RelationRow(14, 3, 11),
              RelationRow(16, 4, null),
            ),
            operatorSymbol = "-",
          ),
          correctAnswer = 12,
          options = listOf(10, 12, 13, 20),
          kindHint = "Resta el segundo número al primero: 15 - 5 = 10. Ahora haz 16 - 4.",
          visualHintRule = "16 - 4 = ?",
        ),
      ),
    ),
  )

  fun getLevel(levelId: Int): LevelInfo =
    levels.firstOrNull { it.id == levelId } ?: levels.first()
}
