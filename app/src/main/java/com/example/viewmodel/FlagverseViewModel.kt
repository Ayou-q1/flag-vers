package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FlagversePreferencesRepository
import com.example.data.FlagverseSampleData
import com.example.data.PersistedDemoState
import com.example.model.AchievementBadge
import com.example.model.Athlete
import com.example.model.CommunityPoll
import com.example.model.DailyChallenge
import com.example.model.FlagMatch
import com.example.model.LeaderboardEntry
import com.example.model.MatchStatus
import com.example.model.Position
import com.example.model.SimulatedPlayerScore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
import kotlin.random.Random

enum class HubSubTab(val label: String) {
    COMMUNITY("Global Voice"),
    REWARDS("Rewards & Ranks"),
    IFAF_INSIGHTS("IFAF Insights")
}

data class FlagverseUiState(
    val persisted: PersistedDemoState = PersistedDemoState(),
    val athletes: List<Athlete> = FlagverseSampleData.athletes,
    val matches: List<FlagMatch> = FlagverseSampleData.matches,
    val polls: List<CommunityPoll> = FlagverseSampleData.initialPolls,
    val searchQuery: String = "",
    val selectedPositionFilter: Position? = null,
    val selectedMatchFilter: MatchStatus? = null,
    val compareModeEnabled: Boolean = false,
    val compareIds: List<String> = emptyList(),
    val activeProfileAthlete: Athlete? = null,
    val activeMatchDetail: FlagMatch? = null,
    val showCompareSheet: Boolean = false,
    val lastSimulationScores: List<SimulatedPlayerScore> = emptyList(),
    val lastSimulationTotal: Double = 0.0,
    val currentQuestionIndex: Int = 0,
    val selectedQuizOptionIndex: Int? = null,
    val hubSubTab: HubSubTab = HubSubTab.COMMUNITY,
    val feedbackBanner: String? = null
) {
    val squadAthletes: List<Athlete>
        get() = athletes.filter { it.id in persisted.selectedSquadIds }

    val squadBudgetUsed: Double
        get() = squadAthletes.sumOf { it.fantasyCost }

    val squadBudgetRemaining: Double
        get() = (FlagverseSampleData.BUDGET_CAP_MILLIONS - squadBudgetUsed).coerceAtLeast(0.0)

    val isSquadFull: Boolean
        get() = squadAthletes.size >= FlagverseSampleData.SQUAD_MAX_SIZE

    val filteredAthletes: List<Athlete>
        get() = athletes.filter { athlete ->
            val matchesPos = selectedPositionFilter == null || athlete.position == selectedPositionFilter
            val query = searchQuery.trim().lowercase()
            val matchesQuery = query.isEmpty() ||
                athlete.name.lowercase().contains(query) ||
                athlete.countryName.lowercase().contains(query) ||
                athlete.countryCode.lowercase().contains(query) ||
                athlete.position.label.lowercase().contains(query)
            matchesPos && matchesQuery
        }

    val filteredMatches: List<FlagMatch>
        get() = matches.filter { match ->
            selectedMatchFilter == null || match.status == selectedMatchFilter
        }

    val userLevel: Int
        get() = (persisted.xp / 250) + 1

    val xpInCurrentLevel: Int
        get() = persisted.xp % 250

    val levelTitle: String
        get() = when {
            userLevel >= 6 -> "IFAF Hall of Fame"
            userLevel >= 4 -> "World Series Tactician"
            userLevel >= 2 -> "5v5 Squad Captain"
            else -> "Rookie Playmaker"
        }

    val dynamicLeaderboard: List<LeaderboardEntry>
        get() {
            val all = FlagverseSampleData.baseLeaderboard + LeaderboardEntry(
                rank = 0,
                managerName = "You (${persisted.squadName})",
                countryCode = "USA",
                squadName = persisted.squadName,
                pointsOrZero(persisted.totalFantasyPoints),
                xp = persisted.xp,
                isCurrentUser = true
            )
            return all.sortedByDescending { it.fantasyPoints }.mapIndexed { index, entry ->
                entry.copy(rank = index + 1)
            }
        }

    val userLeaderboardRank: Int
        get() = dynamicLeaderboard.firstOrNull { it.isCurrentUser }?.rank ?: 1

    val achievements: List<AchievementBadge>
        get() = listOf(
            AchievementBadge(
                id = "ach_squad",
                title = "5v5 Architect",
                description = "Draft a full 5-player Fantasy Flag squad under budget.",
                xpBonus = 150,
                unlocked = isSquadFull
            ),
            AchievementBadge(
                id = "ach_sim",
                title = "Arena Debut",
                description = "Lock your squad and simulate a Fantasy Matchweek.",
                xpBonus = 200,
                unlocked = persisted.simulatedMatchweeks >= 1
            ),
            AchievementBadge(
                id = "ach_quiz",
                title = "Rulebook Tactician",
                description = "Answer 3 Playmaker tactical challenges correctly.",
                xpBonus = 180,
                unlocked = persisted.correctQuestionIds.size >= 3
            ),
            AchievementBadge(
                id = "ach_voice",
                title = "Global Fan Voice",
                description = "Cast your vote in at least 2 Community polls.",
                xpBonus = 100,
                unlocked = persisted.pollVotes.size >= 2
            )
        )

    val dailyChallenges: List<DailyChallenge>
        get() = listOf(
            DailyChallenge(
                id = "dc_1",
                title = "Complete 5v5 Starting Squad",
                subtitle = "Draft 5 athletes within the \$55.0M cap",
                current = squadAthletes.size.coerceAtMost(5),
                target = 5,
                xpReward = 150
            ),
            DailyChallenge(
                id = "dc_2",
                title = "Sharpen Playmaker IQ",
                subtitle = "Solve 3 Playmaker challenges",
                current = persisted.answeredQuestionIds.size.coerceAtMost(3),
                target = 3,
                xpReward = 120
            ),
            DailyChallenge(
                id = "dc_3",
                title = "Have Your Say",
                subtitle = "Vote in 1 Global Voice community poll",
                current = persisted.pollVotes.size.coerceAtMost(1),
                target = 1,
                xpReward = 80
            )
        )
}

private fun pointsOrZero(value: Double): Double = (value * 10.0).roundToInt() / 10.0

private data class TransientState(
    val searchQuery: String = "",
    val selectedPositionFilter: Position? = null,
    val selectedMatchFilter: MatchStatus? = null,
    val compareModeEnabled: Boolean = false,
    val compareIds: List<String> = emptyList(),
    val activeProfileAthlete: Athlete? = null,
    val activeMatchDetail: FlagMatch? = null,
    val showCompareSheet: Boolean = false,
    val lastSimulationScores: List<SimulatedPlayerScore> = emptyList(),
    val lastSimulationTotal: Double = 0.0,
    val currentQuestionIndex: Int = 0,
    val selectedQuizOptionIndex: Int? = null,
    val hubSubTab: HubSubTab = HubSubTab.COMMUNITY,
    val feedbackBanner: String? = null
)

class FlagverseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = FlagversePreferencesRepository(application.applicationContext)
    private val transientState = MutableStateFlow(TransientState())

    val uiState: StateFlow<FlagverseUiState> = combine(
        repository.stateFlow,
        transientState
    ) { persisted, transient ->
        FlagverseUiState(
            persisted = persisted,
            searchQuery = transient.searchQuery,
            selectedPositionFilter = transient.selectedPositionFilter,
            selectedMatchFilter = transient.selectedMatchFilter,
            compareModeEnabled = transient.compareModeEnabled,
            compareIds = transient.compareIds,
            activeProfileAthlete = transient.activeProfileAthlete,
            activeMatchDetail = transient.activeMatchDetail,
            showCompareSheet = transient.showCompareSheet,
            lastSimulationScores = transient.lastSimulationScores,
            lastSimulationTotal = transient.lastSimulationTotal,
            currentQuestionIndex = transient.currentQuestionIndex,
            selectedQuizOptionIndex = transient.selectedQuizOptionIndex,
            hubSubTab = transient.hubSubTab,
            feedbackBanner = transient.feedbackBanner
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = FlagverseUiState()
    )

    fun setSearchQuery(query: String) {
        transientState.update { it.copy(searchQuery = query) }
    }

    fun setPositionFilter(position: Position?) {
        transientState.update { it.copy(selectedPositionFilter = position) }
    }

    fun setMatchFilter(status: MatchStatus?) {
        transientState.update { it.copy(selectedMatchFilter = status) }
    }

    fun setHubSubTab(tab: HubSubTab) {
        transientState.update { it.copy(hubSubTab = tab) }
    }

    fun openAthleteProfile(athlete: Athlete) {
        transientState.update { it.copy(activeProfileAthlete = athlete) }
    }

    fun closeAthleteProfile() {
        transientState.update { it.copy(activeProfileAthlete = null) }
    }

    fun openMatchDetail(match: FlagMatch) {
        transientState.update { it.copy(activeMatchDetail = match) }
    }

    fun closeMatchDetail() {
        transientState.update { it.copy(activeMatchDetail = null) }
    }

    fun dismissFeedbackBanner() {
        transientState.update { it.copy(feedbackBanner = null) }
    }

    fun toggleCompareMode() {
        transientState.update { current ->
            val next = !current.compareModeEnabled
            current.copy(
                compareModeEnabled = next,
                compareIds = if (!next) emptyList() else current.compareIds,
                showCompareSheet = false
            )
        }
    }

    fun toggleAthleteForCompare(athleteId: String) {
        transientState.update { current ->
            val list = current.compareIds.toMutableList()
            if (athleteId in list) {
                list.remove(athleteId)
            } else {
                if (list.size >= 2) {
                    list.removeAt(0)
                }
                list.add(athleteId)
            }
            current.copy(
                compareIds = list,
                showCompareSheet = list.size == 2
            )
        }
    }

    fun closeCompareSheet() {
        transientState.update { it.copy(showCompareSheet = false, compareIds = emptyList()) }
    }

    fun toggleSquadAthlete(athlete: Athlete) {
        val currentState = uiState.value
        if (currentState.persisted.isSquadLocked) {
            transientState.update {
                it.copy(feedbackBanner = "Squad is locked! Unlock your roster to swap athletes.")
            }
            return
        }

        val currentIds = currentState.persisted.selectedSquadIds.toMutableSet()
        if (athlete.id in currentIds) {
            currentIds.remove(athlete.id)
            viewModelScope.launch { repository.saveSquadIds(currentIds) }
            transientState.update { it.copy(feedbackBanner = "Removed ${athlete.name} from squad.") }
        } else {
            if (currentIds.size >= FlagverseSampleData.SQUAD_MAX_SIZE) {
                transientState.update {
                    it.copy(feedbackBanner = "Squad full (5/5). Remove an athlete first.")
                }
                return
            }
            val projectedBudget = currentState.squadBudgetUsed + athlete.fantasyCost
            if (projectedBudget > FlagverseSampleData.BUDGET_CAP_MILLIONS) {
                transientState.update {
                    it.copy(
                        feedbackBanner = "Over \$55.0M cap! Need \$${String.format("%.1f", projectedBudget - FlagverseSampleData.BUDGET_CAP_MILLIONS)}M more space."
                    )
                }
                return
            }
            currentIds.add(athlete.id)
            viewModelScope.launch { repository.saveSquadIds(currentIds) }
            transientState.update { it.copy(feedbackBanner = "Drafted ${athlete.name} (+${athlete.position.label})!") }
        }
    }

    fun autoFillSquad() {
        val currentState = uiState.value
        if (currentState.persisted.isSquadLocked) {
            transientState.update {
                it.copy(feedbackBanner = "Unlock your squad before auto-drafting.")
            }
            return
        }

        val currentIds = currentState.persisted.selectedSquadIds.toMutableSet()
        var budgetUsed = currentState.squadAthletes.sumOf { it.fantasyCost }
        val candidates = FlagverseSampleData.athletes
            .filter { it.id !in currentIds }
            .sortedByDescending { it.overallRating / it.fantasyCost }

        for (candidate in candidates) {
            if (currentIds.size >= FlagverseSampleData.SQUAD_MAX_SIZE) break
            if (budgetUsed + candidate.fantasyCost <= FlagverseSampleData.BUDGET_CAP_MILLIONS) {
                currentIds.add(candidate.id)
                budgetUsed += candidate.fantasyCost
            }
        }
        viewModelScope.launch { repository.saveSquadIds(currentIds) }
        transientState.update {
            it.copy(feedbackBanner = "Auto-drafted optimal 5v5 squad within \$55.0M cap!")
        }
    }

    fun toggleLockSquad() {
        val currentState = uiState.value
        if (!currentState.persisted.isSquadLocked && !currentState.isSquadFull) {
            transientState.update {
                it.copy(feedbackBanner = "Draft 5 athletes before locking your 5v5 squad.")
            }
            return
        }
        val nextLocked = !currentState.persisted.isSquadLocked
        viewModelScope.launch { repository.setSquadLocked(nextLocked) }
        transientState.update {
            it.copy(
                feedbackBanner = if (nextLocked) {
                    "Squad locked! Ready to simulate Matchweek."
                } else {
                    "Squad unlocked for transfers."
                }
            )
        }
    }

    fun simulateMatchweek() {
        val currentState = uiState.value
        if (!currentState.isSquadFull) {
            transientState.update {
                it.copy(feedbackBanner = "Complete your 5-player squad first (tap Auto-Fill or draft manually).")
            }
            return
        }

        val breakdown = currentState.squadAthletes.map { athlete ->
            val variance = Random.nextDouble(-3.5, 6.5)
            val rawPts = (athlete.stats.avgFantasyPoints + variance).coerceAtLeast(8.0)
            val rounded = (rawPts * 10.0).roundToInt() / 10.0
            val highlight = when (athlete.position) {
                Position.QB -> "${Random.nextInt(3, 6)} Pass TD • ${Random.nextInt(185, 290)} Yds"
                Position.WR -> "${Random.nextInt(5, 10)} Rec • ${Random.nextInt(1, 4)} TD"
                Position.C -> "${Random.nextInt(6, 11)} Rec • ${Random.nextInt(75, 115)} Yds"
                Position.DB -> "${Random.nextInt(4, 9)} Flag Pulls • ${Random.nextInt(0, 2)} INT"
                Position.RUSH -> "${Random.nextInt(1, 4)} Sacks • ${Random.nextInt(4, 8)} Pulls"
            }
            SimulatedPlayerScore(
                athleteId = athlete.id,
                athleteName = athlete.name,
                position = athlete.position,
                points = rounded,
                highlight = highlight
            )
        }

        val totalWeekPts = ((breakdown.sumOf { it.points }) * 10.0).roundToInt() / 10.0
        val earnedXp = 120 + (totalWeekPts / 4).toInt()

        viewModelScope.launch {
            repository.recordSimulation(addedPoints = totalWeekPts, addedXp = earnedXp)
        }
        transientState.update {
            it.copy(
                lastSimulationScores = breakdown,
                lastSimulationTotal = totalWeekPts,
                feedbackBanner = "Matchweek Simulated: +${String.format("%.1f", totalWeekPts)} Fantasy Pts & +$earnedXp XP!"
            )
        }
    }

    fun resetSquad() {
        viewModelScope.launch {
            repository.setSquadLocked(false)
            repository.saveSquadIds(emptySet())
        }
        transientState.update {
            it.copy(
                lastSimulationScores = emptyList(),
                lastSimulationTotal = 0.0,
                feedbackBanner = "Squad cleared. Draft a new 5v5 lineup!"
            )
        }
    }

    fun selectQuizOption(optionIndex: Int) {
        val currentState = uiState.value
        val questions = FlagverseSampleData.playmakerQuestions
        val question = questions.getOrNull(currentState.currentQuestionIndex) ?: return
        if (currentState.selectedQuizOptionIndex != null) return

        val isCorrect = optionIndex == question.correctIndex
        val alreadyAnswered = question.id in currentState.persisted.answeredQuestionIds
        val xpReward = when {
            alreadyAnswered -> 0
            isCorrect -> question.xpReward
            else -> 25
        }

        transientState.update { it.copy(selectedQuizOptionIndex = optionIndex) }
        viewModelScope.launch {
            repository.recordQuizAnswer(question.id, isCorrect, xpReward)
        }
    }

    fun nextQuizQuestion() {
        val total = FlagverseSampleData.playmakerQuestions.size
        transientState.update { current ->
            current.copy(
                currentQuestionIndex = (current.currentQuestionIndex + 1) % total,
                selectedQuizOptionIndex = null
            )
        }
    }

    fun jumpToQuizQuestion(index: Int) {
        transientState.update {
            it.copy(
                currentQuestionIndex = index.coerceIn(0, FlagverseSampleData.playmakerQuestions.lastIndex),
                selectedQuizOptionIndex = null
            )
        }
    }

    fun voteInPoll(pollId: String, optionIndex: Int) {
        val firstVote = !uiState.value.persisted.pollVotes.containsKey(pollId)
        viewModelScope.launch {
            repository.recordPollVote(pollId, optionIndex, xpBonus = 60)
        }
        if (firstVote) {
            transientState.update {
                it.copy(feedbackBanner = "Vote recorded! +60 XP earned for Global Voice.")
            }
        }
    }

    fun claimDailyBonus() {
        if (uiState.value.persisted.dailyBonusClaimed) return
        viewModelScope.launch {
            repository.claimDailyBonus(xpBonus = 100)
        }
        transientState.update {
            it.copy(feedbackBanner = "Daily Check-In Streak Boost! +100 XP claimed.")
        }
    }
}
