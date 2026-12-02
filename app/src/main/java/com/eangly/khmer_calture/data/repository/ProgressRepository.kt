package com.eangly.khmer_calture.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/** The user's learning progress: items marked as learned, and the best quiz score. */
interface ProgressRepository {
    val learnedIds: Flow<Set<String>>
    val bestQuizScore: Flow<Int>

    suspend fun toggleLearned(itemId: String)

    /** Saves [score] if it beats the best so far. */
    suspend fun recordQuizScore(score: Int)

    /** Replaces learned items and the best score, e.g. with the copy saved to the user's account. */
    suspend fun replaceAll(learnedIds: Set<String>, bestQuizScore: Int)
}

/** Keeps progress in the app's Preferences DataStore, on the phone only. */
@Singleton
class DataStoreProgressRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : ProgressRepository {

    private val prefs: Flow<Preferences> = dataStore.data
        .catch { error -> if (error is IOException) emit(emptyPreferences()) else throw error }

    override val learnedIds: Flow<Set<String>> = prefs.map { it[LEARNED_IDS] ?: emptySet() }

    override val bestQuizScore: Flow<Int> = prefs.map { it[BEST_QUIZ_SCORE] ?: 0 }

    override suspend fun toggleLearned(itemId: String) {
        dataStore.edit { prefs ->
            val current = prefs[LEARNED_IDS] ?: emptySet()
            prefs[LEARNED_IDS] = if (itemId in current) current - itemId else current + itemId
        }
    }

    override suspend fun recordQuizScore(score: Int) {
        dataStore.edit { prefs ->
            if (score > (prefs[BEST_QUIZ_SCORE] ?: 0)) prefs[BEST_QUIZ_SCORE] = score
        }
    }

    override suspend fun replaceAll(learnedIds: Set<String>, bestQuizScore: Int) {
        dataStore.edit { prefs ->
            prefs[LEARNED_IDS] = learnedIds
            prefs[BEST_QUIZ_SCORE] = bestQuizScore
        }
    }

    private companion object {
        val LEARNED_IDS = stringSetPreferencesKey("learned_item_ids")
        val BEST_QUIZ_SCORE = intPreferencesKey("best_quiz_score")
    }
}
