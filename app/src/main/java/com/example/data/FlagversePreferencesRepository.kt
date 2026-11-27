package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONObject

private val Context.flagverseDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "flagverse_demo_prefs"
)

data class PersistedDemoState(
    val selectedSquadIds: Set<String> = setOf("ath_01", "ath_02", "ath_03"),
    val isSquadLocked: Boolean = false,
    val totalFantasyPoints: Double = 42.5,
    val simulatedMatchweeks: Int = 0,
    val xp: Int = 450,
    val streakDays: Int = 3,
    val answeredQuestionIds: Set<String> = emptySet(),
    val correctQuestionIds: Set<String> = emptySet(),
    val pollVotes: Map<String, Int> = emptyMap(),
    val dailyBonusClaimed: Boolean = false,
    val squadName: String = "Team Flagverse"
)

class FlagversePreferencesRepository(private val context: Context) {

    private object Keys {
        val SQUAD_IDS = stringSetPreferencesKey("squad_ids")
        val SQUAD_LOCKED = booleanPreferencesKey("squad_locked")
        val FANTASY_POINTS = doublePreferencesKey("fantasy_points")
        val SIMULATED_WEEKS = intPreferencesKey("simulated_weeks")
        val XP = intPreferencesKey("xp")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val ANSWERED_QUESTIONS = stringSetPreferencesKey("answered_questions")
        val CORRECT_QUESTIONS = stringSetPreferencesKey("correct_questions")
        val POLL_VOTES_JSON = stringPreferencesKey("poll_votes_json")
        val DAILY_BONUS_CLAIMED = booleanPreferencesKey("daily_bonus_claimed")
        val SQUAD_NAME = stringPreferencesKey("squad_name")
    }

    val stateFlow: Flow<PersistedDemoState> = context.flagverseDataStore.data.map { prefs ->
        val pollVotes = parsePollVotes(prefs[Keys.POLL_VOTES_JSON])
        PersistedDemoState(
            selectedSquadIds = prefs[Keys.SQUAD_IDS] ?: setOf("ath_01", "ath_02", "ath_03"),
            isSquadLocked = prefs[Keys.SQUAD_LOCKED] ?: false,
            totalFantasyPoints = prefs[Keys.FANTASY_POINTS] ?: 42.5,
            simulatedMatchweeks = prefs[Keys.SIMULATED_WEEKS] ?: 0,
            xp = prefs[Keys.XP] ?: 450,
            streakDays = prefs[Keys.STREAK_DAYS] ?: 3,
            answeredQuestionIds = prefs[Keys.ANSWERED_QUESTIONS] ?: emptySet(),
            correctQuestionIds = prefs[Keys.CORRECT_QUESTIONS] ?: emptySet(),
            pollVotes = pollVotes,
            dailyBonusClaimed = prefs[Keys.DAILY_BONUS_CLAIMED] ?: false,
            squadName = prefs[Keys.SQUAD_NAME] ?: "Team Flagverse"
        )
    }

    suspend fun saveSquadIds(ids: Set<String>) {
        context.flagverseDataStore.edit { prefs ->
            prefs[Keys.SQUAD_IDS] = ids
        }
    }

    suspend fun setSquadLocked(locked: Boolean) {
        context.flagverseDataStore.edit { prefs ->
            prefs[Keys.SQUAD_LOCKED] = locked
        }
    }

    suspend fun recordSimulation(addedPoints: Double, addedXp: Int) {
        context.flagverseDataStore.edit { prefs ->
            val currentPts = prefs[Keys.FANTASY_POINTS] ?: 42.5
            val currentWeeks = prefs[Keys.SIMULATED_WEEKS] ?: 0
            val currentXp = prefs[Keys.XP] ?: 450
            prefs[Keys.FANTASY_POINTS] = currentPts + addedPoints
            prefs[Keys.SIMULATED_WEEKS] = currentWeeks + 1
            prefs[Keys.XP] = currentXp + addedXp
            prefs[Keys.SQUAD_LOCKED] = true
        }
    }

    suspend fun recordQuizAnswer(questionId: String, isCorrect: Boolean, xpAward: Int) {
        context.flagverseDataStore.edit { prefs ->
            val answered = (prefs[Keys.ANSWERED_QUESTIONS] ?: emptySet()) + questionId
            val correct = if (isCorrect) {
                (prefs[Keys.CORRECT_QUESTIONS] ?: emptySet()) + questionId
            } else {
                prefs[Keys.CORRECT_QUESTIONS] ?: emptySet()
            }
            val currentXp = prefs[Keys.XP] ?: 450
            prefs[Keys.ANSWERED_QUESTIONS] = answered
            prefs[Keys.CORRECT_QUESTIONS] = correct
            prefs[Keys.XP] = currentXp + xpAward
        }
    }

    suspend fun resetQuizProgress() {
        context.flagverseDataStore.edit { prefs ->
            prefs[Keys.ANSWERED_QUESTIONS] = emptySet()
            prefs[Keys.CORRECT_QUESTIONS] = emptySet()
        }
    }

    suspend fun recordPollVote(pollId: String, optionIndex: Int, xpBonus: Int) {
        context.flagverseDataStore.edit { prefs ->
            val map = parsePollVotes(prefs[Keys.POLL_VOTES_JSON]).toMutableMap()
            val firstTimeVoting = !map.containsKey(pollId)
            map[pollId] = optionIndex
            prefs[Keys.POLL_VOTES_JSON] = serializePollVotes(map)
            if (firstTimeVoting) {
                prefs[Keys.XP] = (prefs[Keys.XP] ?: 450) + xpBonus
            }
        }
    }

    suspend fun claimDailyBonus(xpBonus: Int) {
        context.flagverseDataStore.edit { prefs ->
            if (prefs[Keys.DAILY_BONUS_CLAIMED] != true) {
                prefs[Keys.DAILY_BONUS_CLAIMED] = true
                prefs[Keys.XP] = (prefs[Keys.XP] ?: 450) + xpBonus
                prefs[Keys.STREAK_DAYS] = (prefs[Keys.STREAK_DAYS] ?: 3) + 1
            }
        }
    }

    suspend fun updateSquadName(name: String) {
        context.flagverseDataStore.edit { prefs ->
            prefs[Keys.SQUAD_NAME] = name
        }
    }

    private fun parsePollVotes(raw: String?): Map<String, Int> {
        if (raw.isNullOrBlank()) return emptyMap()
        return try {
            val json = JSONObject(raw)
            val result = mutableMapOf<String, Int>()
            val keys = json.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                result[key] = json.getInt(key)
            }
            result
        } catch (_: Exception) {
            emptyMap()
        }
    }

    private fun serializePollVotes(map: Map<String, Int>): String {
        val json = JSONObject()
        map.forEach { (k, v) -> json.put(k, v) }
        return json.toString()
    }
}
