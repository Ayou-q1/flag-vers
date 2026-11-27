package com.example.model

import androidx.annotation.DrawableRes

enum class Position(val label: String, val fullName: String) {
    QB("QB", "Quarterback"),
    WR("WR", "Wide Receiver"),
    C("C", "Center / Slot"),
    DB("DB", "Defensive Back"),
    RUSH("RUSH", "Blitzer / Rusher")
}

data class AthleteStats(
    val primaryStatLabel: String,
    val primaryStatValue: String,
    val secondaryStatLabel: String,
    val secondaryStatValue: String,
    val tertiaryStatLabel: String,
    val tertiaryStatValue: String,
    val speed: Int,
    val agility: Int,
    val iq: Int,
    val playmaking: Int,
    val avgFantasyPoints: Double
)

data class MatchPerformance(
    val opponentCode: String,
    val result: String,
    val fantasyPoints: Double,
    val summary: String
)

data class Athlete(
    val id: String,
    val name: String,
    val countryName: String,
    val countryCode: String,
    val teamName: String,
    val position: Position,
    val jerseyNumber: Int,
    val overallRating: Int,
    val fantasyCost: Double,
    @DrawableRes val portraitResId: Int,
    val bio: String,
    val stats: AthleteStats,
    val recentMatches: List<MatchPerformance>,
    val isFeatured: Boolean = false,
    val isDemoAsset: Boolean = true
)

enum class MatchStatus(val label: String) {
    LIVE("LIVE"),
    UPCOMING("UPCOMING"),
    FINAL("FINAL")
}

data class MatchStatRow(
    val label: String,
    val homeValue: String,
    val awayValue: String,
    val homeRatio: Float
)

data class MatchPerformer(
    val athleteId: String,
    val athleteName: String,
    val countryCode: String,
    val position: Position,
    val statLine: String,
    val fantasyPoints: Double
)

data class FlagMatch(
    val id: String,
    val competition: String,
    val round: String,
    val homeCountry: String,
    val homeCode: String,
    val homeScore: Int,
    val awayCountry: String,
    val awayCode: String,
    val awayScore: Int,
    val status: MatchStatus,
    val clockOrTime: String,
    val venue: String,
    val summary: String,
    val teamStats: List<MatchStatRow>,
    val topPerformers: List<MatchPerformer>,
    val playByPlay: List<String>,
    val isDemoFeed: Boolean = true
)

enum class ChallengeCategory(val label: String) {
    RULES("5v5 Rules"),
    TACTICS("Tactical Read"),
    SCENARIO("Game Situation")
}

data class PlaymakerQuestion(
    val id: String,
    val category: ChallengeCategory,
    val difficulty: String,
    val situationContext: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val xpReward: Int
)

data class PollOption(
    val id: String,
    val label: String,
    val baseVotes: Int
)

data class CommunityPoll(
    val id: String,
    val tag: String,
    val title: String,
    val subtitle: String,
    val options: List<PollOption>
)

data class LeaderboardEntry(
    val rank: Int,
    val managerName: String,
    val countryCode: String,
    val squadName: String,
    val fantasyPoints: Double,
    val xp: Int,
    val isCurrentUser: Boolean = false
)

data class AchievementBadge(
    val id: String,
    val title: String,
    val description: String,
    val xpBonus: Int,
    val unlocked: Boolean
)

data class DailyChallenge(
    val id: String,
    val title: String,
    val subtitle: String,
    val current: Int,
    val target: Int,
    val xpReward: Int
) {
    val isCompleted: Boolean get() = current >= target
}

data class CountryEngagementMetric(
    val countryName: String,
    val countryCode: String,
    val activeManagers: Int,
    val growthPct: String,
    val ratio: Float
)

data class SimulatedPlayerScore(
    val athleteId: String,
    val athleteName: String,
    val position: Position,
    val points: Double,
    val highlight: String
)
