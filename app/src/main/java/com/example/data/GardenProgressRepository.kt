package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.gardenDataStore: DataStore<Preferences> by preferencesDataStore(
  name = "jardin_numeros_prefs"
)

data class GardenProgress(
  val isMuted: Boolean = false,
  val completedLevels: Set<Int> = emptySet(),
  val totalBloomsEarned: Int = 0,
)

class GardenProgressRepository(private val context: Context) {
  private val keyMuted = booleanPreferencesKey("audio_muted")
  private val keyCompletedLevels = stringSetPreferencesKey("completed_levels")
  private val keyTotalBlooms = intPreferencesKey("total_blooms")

  val progressFlow: Flow<GardenProgress> = context.gardenDataStore.data.map { prefs ->
    val levels = prefs[keyCompletedLevels]?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
    GardenProgress(
      isMuted = prefs[keyMuted] ?: false,
      completedLevels = levels,
      totalBloomsEarned = prefs[keyTotalBlooms] ?: 0,
    )
  }

  suspend fun setMuted(muted: Boolean) {
    context.gardenDataStore.edit { prefs ->
      prefs[keyMuted] = muted
    }
  }

  suspend fun recordLevelCompleted(levelId: Int, bloomsGrown: Int) {
    context.gardenDataStore.edit { prefs ->
      val current = prefs[keyCompletedLevels] ?: emptySet()
      prefs[keyCompletedLevels] = current + levelId.toString()
      val previousBlooms = prefs[keyTotalBlooms] ?: 0
      prefs[keyTotalBlooms] = previousBlooms + bloomsGrown
    }
  }
}
