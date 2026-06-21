package mx.utng.memorymatchwear.presentation.data.datasource

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "memory_match_prefs"
)

class BestTimeDataSource(private val context: Context) {
    private val dataStore = context.dataStore

    private object Keys {
        val BEST_TIME = longPreferencesKey("best_time_seconds")
    }

    suspend fun getBestTime(): Long =
        dataStore.data
            .map { preferences ->
                preferences[Keys.BEST_TIME] ?: Long.MAX_VALUE
            }
            .first()

    suspend fun saveBestTime(seconds: Long) {
        dataStore.edit { preferences ->
            val current = preferences[Keys.BEST_TIME] ?: Long.MAX_VALUE
            if (seconds < current) {
                preferences[Keys.BEST_TIME] = seconds
            }
        }
    }
}
