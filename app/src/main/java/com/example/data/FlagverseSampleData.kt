package com.example.data

import com.example.R
import com.example.model.Athlete
import com.example.model.AthleteStats
import com.example.model.ChallengeCategory
import com.example.model.CommunityPoll
import com.example.model.CountryEngagementMetric
import com.example.model.FlagMatch
import com.example.model.LeaderboardEntry
import com.example.model.MatchPerformer
import com.example.model.MatchPerformance
import com.example.model.MatchStatRow
import com.example.model.MatchStatus
import com.example.model.PlaymakerQuestion
import com.example.model.PollOption
import com.example.model.Position

object FlagverseSampleData {

    const val SQUAD_MAX_SIZE = 5
    const val BUDGET_CAP_MILLIONS = 55.0

    val athletes: List<Athlete> = listOf(
        Athlete(
            id = "ath_01",
            name = "Mateo Morales",
            countryName = "Mexico",
            countryCode = "MEX",
            teamName = "Mexico National 5v5 (Demo)",
            position = Position.QB,
            jerseyNumber = 7,
            overallRating = 93,
            fantasyCost = 14.5,
            portraitResId = R.drawable.img_athlete_qb,
            bio = "Illustrative demo quarterback known for rapid RPO reads, no-look shovel passes, and red-zone 2-point precision in 5v5 international play.",
            stats = AthleteStats(
                primaryStatLabel = "PASS TD",
                primaryStatValue = "29",
                secondaryStatLabel = "COMP %",
                secondaryStatValue = "76.4%",
                tertiaryStatLabel = "PASS YDS",
                tertiaryStatValue = "1,840",
                speed = 88,
                agility = 91,
                iq = 96,
                playmaking = 94,
                avgFantasyPoints = 24.8
            ),
            recentMatches = listOf(
                MatchPerformance("USA", "W 34-32", 28.4, "4 Pass TD, 285 Yds, 1 Rush 1PT"),
                MatchPerformance("JPN", "W 41-19", 26.2, "5 Pass TD, 240 Yds, 0 INT"),
                MatchPerformance("AUT", "W 28-21", 21.0, "3 Pass TD, 210 Yds")
            ),
            isFeatured = true
        ),
        Athlete(
            id = "ath_02",
            name = "Maya Vance",
            countryName = "United States",
            countryCode = "USA",
            teamName = "USA National 5v5 (Demo)",
            position = Position.WR,
            jerseyNumber = 11,
            overallRating = 94,
            fantasyCost = 14.0,
            portraitResId = R.drawable.img_athlete_wr,
            bio = "Illustrative demo slot receiver with elite hip-dip separation and deep corner route acceleration along the 5-yard no-run boundary.",
            stats = AthleteStats(
                primaryStatLabel = "REC TD",
                primaryStatValue = "18",
                secondaryStatLabel = "REC YDS",
                secondaryStatValue = "965",
                tertiaryStatLabel = "YAC/REC",
                tertiaryStatValue = "11.4",
                speed = 97,
                agility = 96,
                iq = 90,
                playmaking = 95,
                avgFantasyPoints = 23.6
            ),
            recentMatches = listOf(
                MatchPerformance("MEX", "L 32-34", 24.5, "8 Rec, 132 Yds, 2 TD"),
                MatchPerformance("GBR", "W 39-14", 27.1, "9 Rec, 148 Yds, 3 TD"),
                MatchPerformance("CAN", "W 44-20", 21.8, "6 Rec, 110 Yds, 2 TD")
            ),
            isFeatured = true
        ),
        Athlete(
            id = "ath_03",
            name = "Lukas Steiner",
            countryName = "Austria",
            countryCode = "AUT",
            teamName = "Austria National 5v5 (Demo)",
            position = Position.RUSH,
            jerseyNumber = 24,
            overallRating = 91,
            fantasyCost = 11.5,
            portraitResId = R.drawable.img_athlete_db,
            bio = "Illustrative demo blitz specialist timing the 7-yard rush line with sub-1.6s pocket pressure and high-angle flag pulls.",
            stats = AthleteStats(
                primaryStatLabel = "FLAG PULLS",
                primaryStatValue = "46",
                secondaryStatLabel = "SACKS",
                secondaryStatValue = "14",
                tertiaryStatLabel = "PBU",
                tertiaryStatValue = "11",
                speed = 93,
                agility = 92,
                iq = 89,
                playmaking = 90,
                avgFantasyPoints = 19.4
            ),
            recentMatches = listOf(
                MatchPerformance("GER", "W 27-24", 22.0, "7 Flag Pulls, 3 Sacks, 1 INT"),
                MatchPerformance("FRA", "W 31-18", 18.5, "6 Flag Pulls, 2 Sacks"),
                MatchPerformance("MEX", "L 21-28", 16.8, "5 Flag Pulls, 1 Sack")
            ),
            isFeatured = true
        ),
        Athlete(
            id = "ath_04",
            name = "Jordan Brooks",
            countryName = "United States",
            countryCode = "USA",
            teamName = "USA National 5v5 (Demo)",
            position = Position.QB,
            jerseyNumber = 1,
            overallRating = 92,
            fantasyCost = 13.5,
            portraitResId = R.drawable.img_athlete_qb,
            bio = "Illustrative demo dual-threat quarterback capable of scrambling past the line of scrimmage before the 7-yard rusher closes.",
            stats = AthleteStats(
                primaryStatLabel = "PASS TD",
                primaryStatValue = "26",
                secondaryStatLabel = "COMP %",
                secondaryStatValue = "74.1%",
                tertiaryStatLabel = "RUSH YDS",
                tertiaryStatValue = "340",
                speed = 92,
                agility = 90,
                iq = 92,
                playmaking = 93,
                avgFantasyPoints = 23.1
            ),
            recentMatches = listOf(
                MatchPerformance("MEX", "L 32-34", 25.6, "4 Pass TD, 260 Yds, 45 Rush Yds"),
                MatchPerformance("GBR", "W 39-14", 24.0, "4 Pass TD, 215 Yds")
            )
        ),
        Athlete(
            id = "ath_05",
            name = "Hana Takahashi",
            countryName = "Japan",
            countryCode = "JPN",
            teamName = "Japan National 5v5 (Demo)",
            position = Position.C,
            jerseyNumber = 8,
            overallRating = 89,
            fantasyCost = 10.5,
            portraitResId = R.drawable.img_athlete_wr,
            bio = "Illustrative demo snap-and-release center who creates instant underneath leverage on mesh concepts and quick-outs.",
            stats = AthleteStats(
                primaryStatLabel = "REC",
                primaryStatValue = "54",
                secondaryStatLabel = "REC TD",
                secondaryStatValue = "12",
                tertiaryStatLabel = "CATCH %",
                tertiaryStatValue = "86.0%",
                speed = 89,
                agility = 94,
                iq = 92,
                playmaking = 88,
                avgFantasyPoints = 18.2
            ),
            recentMatches = listOf(
                MatchPerformance("AUS", "W 33-26", 20.4, "8 Rec, 94 Yds, 2 TD"),
                MatchPerformance("MEX", "L 19-41", 15.6, "6 Rec, 68 Yds, 1 TD")
            )
        ),
        Athlete(
            id = "ath_06",
            name = "Chloe Beaumont",
            countryName = "France",
            countryCode = "FRA",
            teamName = "France National 5v5 (Demo)",
            position = Position.DB,
            jerseyNumber = 21,
            overallRating = 88,
            fantasyCost = 9.5,
            portraitResId = R.drawable.img_athlete_db,
            bio = "Illustrative demo ball-hawking safety patrolling deep zone seams with elite closing burst on 2-point conversion attempts.",
            stats = AthleteStats(
                primaryStatLabel = "INT",
                primaryStatValue = "9",
                secondaryStatLabel = "FLAG PULLS",
                secondaryStatValue = "39",
                tertiaryStatLabel = "PICK-6",
                tertiaryStatValue = "3",
                speed = 91,
                agility = 90,
                iq = 91,
                playmaking = 89,
                avgFantasyPoints = 17.5
            ),
            recentMatches = listOf(
                MatchPerformance("ITA", "W 26-19", 21.0, "2 INT (1 Pick-6), 5 Flag Pulls"),
                MatchPerformance("AUT", "L 18-31", 14.2, "6 Flag Pulls, 2 PBU")
            )
        ),
        Athlete(
            id = "ath_07",
            name = "Elena Rossi",
            countryName = "Great Britain",
            countryCode = "GBR",
            teamName = "Great Britain 5v5 (Demo)",
            position = Position.WR,
            jerseyNumber = 19,
            overallRating = 87,
            fantasyCost = 9.0,
            portraitResId = R.drawable.img_athlete_wr,
            bio = "Illustrative demo perimeter vertical threat excelling at contested fade catches in the 10-yard endzone.",
            stats = AthleteStats(
                primaryStatLabel = "REC TD",
                primaryStatValue = "14",
                secondaryStatLabel = "REC YDS",
                secondaryStatValue = "810",
                tertiaryStatLabel = "DEEP REC",
                tertiaryStatValue = "17",
                speed = 93,
                agility = 88,
                iq = 85,
                playmaking = 88,
                avgFantasyPoints = 17.1
            ),
            recentMatches = listOf(
                MatchPerformance("CAN", "W 29-27", 19.5, "6 Rec, 118 Yds, 2 TD"),
                MatchPerformance("USA", "L 14-39", 13.8, "4 Rec, 72 Yds, 1 TD")
            )
        ),
        Athlete(
            id = "ath_08",
            name = "Max Weber",
            countryName = "Germany",
            countryCode = "GER",
            teamName = "Germany National 5v5 (Demo)",
            position = Position.C,
            jerseyNumber = 5,
            overallRating = 86,
            fantasyCost = 8.5,
            portraitResId = R.drawable.img_athlete_qb,
            bio = "Illustrative demo high-volume slot center delivering reliable 3rd-down conversions and deceptive lateral hook-and-ladder plays.",
            stats = AthleteStats(
                primaryStatLabel = "REC",
                primaryStatValue = "49",
                secondaryStatLabel = "1ST DWNS",
                secondaryStatValue = "34",
                tertiaryStatLabel = "CATCH %",
                tertiaryStatValue = "83.5%",
                speed = 86,
                agility = 89,
                iq = 90,
                playmaking = 85,
                avgFantasyPoints = 15.8
            ),
            recentMatches = listOf(
                MatchPerformance("AUT", "L 24-27", 17.2, "7 Rec, 84 Yds, 1 TD"),
                MatchPerformance("FRA", "W 30-22", 18.9, "8 Rec, 92 Yds, 1 TD")
            )
        ),
        Athlete(
            id = "ath_09",
            name = "Liam Mercer",
            countryName = "Canada",
            countryCode = "CAN",
            teamName = "Canada National 5v5 (Demo)",
            position = Position.DB,
            jerseyNumber = 2,
            overallRating = 85,
            fantasyCost = 8.0,
            portraitResId = R.drawable.img_athlete_db,
            bio = "Illustrative demo shutdown corner specializing in press-bail technique and open-field hip-flag isolation.",
            stats = AthleteStats(
                primaryStatLabel = "FLAG PULLS",
                primaryStatValue = "42",
                secondaryStatLabel = "INT",
                secondaryStatValue = "6",
                tertiaryStatLabel = "PBU",
                tertiaryStatValue = "15",
                speed = 90,
                agility = 89,
                iq = 86,
                playmaking = 84,
                avgFantasyPoints = 15.2
            ),
            recentMatches = listOf(
                MatchPerformance("GBR", "L 27-29", 16.0, "8 Flag Pulls, 1 INT"),
                MatchPerformance("USA", "L 20-44", 14.1, "6 Flag Pulls, 2 PBU")
            )
        ),
        Athlete(
            id = "ath_10",
            name = "Diego Rivera",
            countryName = "Mexico",
            countryCode = "MEX",
            teamName = "Mexico National 5v5 (Demo)",
            position = Position.RUSH,
            jerseyNumber = 99,
            overallRating = 88,
            fantasyCost = 9.5,
            portraitResId = R.drawable.img_athlete_db,
            bio = "Illustrative demo hyper-agile blitzer forcing hurried throws and disrupting lateral pitch timing behind the line.",
            stats = AthleteStats(
                primaryStatLabel = "SACKS",
                primaryStatValue = "12",
                secondaryStatLabel = "FLAG PULLS",
                secondaryStatValue = "35",
                tertiaryStatLabel = "HURRIES",
                tertiaryStatValue = "28",
                speed = 94,
                agility = 93,
                iq = 84,
                playmaking = 87,
                avgFantasyPoints = 16.9
            ),
            recentMatches = listOf(
                MatchPerformance("USA", "W 34-32", 20.2, "3 Sacks, 5 Flag Pulls, 1 Safety"),
                MatchPerformance("JPN", "W 41-19", 16.5, "2 Sacks, 4 Flag Pulls")
            )
        )
    )

    val matches: List<FlagMatch> = listOf(
        FlagMatch(
            id = "match_01",
            competition = "IFAF World Series Showcase (Demo)",
            round = "Semifinal • Field A",
            homeCountry = "Mexico",
            homeCode = "MEX",
            homeScore = 27,
            awayCountry = "United States",
            awayCode = "USA",
            awayScore = 26,
            status = MatchStatus.LIVE,
            clockOrTime = "2H • 02:14",
            venue = "Düsseldorf Arena (Demo)",
            summary = "High-tempo 5v5 showcase featuring back-to-back 2-point conversion stops in the final three minutes.",
            teamStats = listOf(
                MatchStatRow("Passing Yards", "248", "239", 0.51f),
                MatchStatRow("Completion %", "78%", "74%", 0.52f),
                MatchStatRow("Flag Pulls", "19", "17", 0.53f),
                MatchStatRow("3rd/4th Conv.", "6/8", "5/8", 0.55f),
                MatchStatRow("Sacks / Blitz", "3", "2", 0.60f)
            ),
            topPerformers = listOf(
                MatchPerformer("ath_01", "Mateo Morales", "MEX", Position.QB, "4 TD • 248 YDS", 24.9),
                MatchPerformer("ath_02", "Maya Vance", "USA", Position.WR, "7 REC • 124 YDS • 2 TD", 23.4),
                MatchPerformer("ath_10", "Diego Rivera", "MEX", Position.RUSH, "2 SACKS • 5 PULLS", 18.0)
            ),
            playByPlay = listOf(
                "02:14 2H — MEX 2PT TRY: M. Morales hits corner fade to clinch 1-point lead.",
                "03:40 2H — USA TD: J. Brooks finds M. Vance on 18-yd seam route (PAT missed).",
                "05:12 2H — MEX DEF: D. Rivera blitzes from 7-yd mark for crucial sack."
            )
        ),
        FlagMatch(
            id = "match_02",
            competition = "IFAF European Invitational (Demo)",
            round = "Quarterfinal • Field B",
            homeCountry = "Austria",
            homeCode = "AUT",
            homeScore = 21,
            awayCountry = "Germany",
            awayCode = "GER",
            awayScore = 20,
            status = MatchStatus.LIVE,
            clockOrTime = "2H • 04:48",
            venue = "Vienna Turf Dome (Demo)",
            summary = "Tactical defensive chess match with 5 blitz sacks combined and razor-thin midfield spacing.",
            teamStats = listOf(
                MatchStatRow("Passing Yards", "192", "205", 0.48f),
                MatchStatRow("Completion %", "71%", "73%", 0.49f),
                MatchStatRow("Flag Pulls", "22", "19", 0.54f),
                MatchStatRow("Sacks", "3", "2", 0.60f)
            ),
            topPerformers = listOf(
                MatchPerformer("ath_03", "Lukas Steiner", "AUT", Position.RUSH, "3 SACKS • 7 PULLS", 21.6),
                MatchPerformer("ath_08", "Max Weber", "GER", Position.C, "7 REC • 84 YDS • 1 TD", 17.2)
            ),
            playByPlay = listOf(
                "04:48 2H — AUT DEF: L. Steiner records 3rd sack of the half!",
                "07:15 2H — GER TD: M. Weber catches quick slant at 5-yd line."
            )
        ),
        FlagMatch(
            id = "match_03",
            competition = "IFAF Pacific Cup (Demo)",
            round = "Group Stage",
            homeCountry = "Japan",
            homeCode = "JPN",
            homeScore = 33,
            awayCountry = "Canada",
            awayCode = "CAN",
            awayScore = 26,
            status = MatchStatus.FINAL,
            clockOrTime = "FINAL",
            venue = "Tokyo Bay Stadium (Demo)",
            summary = "Japan's up-tempo center mesh attack converted 85% of first-down midfield targets.",
            teamStats = listOf(
                MatchStatRow("Passing Yards", "264", "228", 0.54f),
                MatchStatRow("Completion %", "84%", "70%", 0.55f),
                MatchStatRow("Turnovers Forced", "2", "1", 0.67f)
            ),
            topPerformers = listOf(
                MatchPerformer("ath_05", "Hana Takahashi", "JPN", Position.C, "8 REC • 94 YDS • 2 TD", 20.4),
                MatchPerformer("ath_09", "Liam Mercer", "CAN", Position.DB, "8 PULLS • 1 INT", 16.0)
            ),
            playByPlay = listOf(
                "FINAL — Japan seals 33-26 victory after late fourth-down flag pull.",
                "01:10 2H — H. Takahashi scores 14-yd crossing route touchdown."
            )
        ),
        FlagMatch(
            id = "match_04",
            competition = "IFAF World Series Showcase (Demo)",
            round = "Group A",
            homeCountry = "France",
            homeCode = "FRA",
            homeScore = 0,
            awayCountry = "Great Britain",
            awayCode = "GBR",
            awayScore = 0,
            status = MatchStatus.UPCOMING,
            clockOrTime = "TODAY • 18:30",
            venue = "Paris Stade Annexe (Demo)",
            summary = "Clash between France's opportunistic ball-hawking secondary and Great Britain's vertical attack.",
            teamStats = listOf(
                MatchStatRow("Projected Pass Yds", "230", "242", 0.49f),
                MatchStatRow("Season Avg Pts", "28.4", "29.1", 0.49f)
            ),
            topPerformers = listOf(
                MatchPerformer("ath_06", "Chloe Beaumont", "FRA", Position.DB, "9 INT SEASON", 17.5),
                MatchPerformer("ath_07", "Elena Rossi", "GBR", Position.WR, "14 TD SEASON", 17.1)
            ),
            playByPlay = listOf(
                "PRE-MATCH — Kickoff scheduled for 18:30 local demo time."
            )
        ),
        FlagMatch(
            id = "match_05",
            competition = "IFAF World Series Showcase (Demo)",
            round = "Championship Preview",
            homeCountry = "United States",
            homeCode = "USA",
            homeScore = 0,
            awayCountry = "Japan",
            awayCode = "JPN",
            awayScore = 0,
            status = MatchStatus.UPCOMING,
            clockOrTime = "TOMORROW • 20:00",
            venue = "Main Showcase Field (Demo)",
            summary = "Speed vs. precision: USA's deep perimeter threats meet Japan's disciplined short-yardage execution.",
            teamStats = listOf(
                MatchStatRow("Avg Pts / Game", "36.2", "31.8", 0.53f),
                MatchStatRow("Red Zone TD %", "81%", "79%", 0.51f)
            ),
            topPerformers = listOf(
                MatchPerformer("ath_04", "Jordan Brooks", "USA", Position.QB, "26 TD SEASON", 23.1),
                MatchPerformer("ath_05", "Hana Takahashi", "JPN", Position.C, "86% CATCH RATE", 18.2)
            ),
            playByPlay = listOf(
                "PRE-MATCH — Captains coin toss at 19:50."
            )
        )
    )

    val playmakerQuestions: List<PlaymakerQuestion> = listOf(
        PlaymakerQuestion(
            id = "pm_01",
            category = ChallengeCategory.RULES,
            difficulty = "PRO",
            situationContext = "Opponent lines up on their own 20-yard line. Your team wants to blitz the quarterback.",
            question = "How far beyond the line of scrimmage must a designated rusher start to legally blitz the QB in IFAF 5v5 Flag Football?",
            options = listOf(
                "3 yards from the line of scrimmage",
                "7 yards from the line of scrimmage",
                "10 yards from the line of scrimmage",
                "Anywhere behind the defensive backs"
            ),
            correctIndex = 1,
            explanation = "Under IFAF 5v5 rules, rushers must line up at least 7 yards beyond the line of scrimmage (indicated by the referee's marker) before the snap.",
            xpReward = 120
        ),
        PlaymakerQuestion(
            id = "pm_02",
            category = ChallengeCategory.SCENARIO,
            difficulty = "ELITE",
            situationContext = "You score a touchdown with 0:18 left, trailing 26-28. You need 2 points to tie.",
            question = "From which yard line must your offense snap the ball for a 2-point conversion attempt?",
            options = listOf(
                "The 5-yard line",
                "The 7-yard line",
                "The 10-yard line",
                "The 15-yard line"
            ),
            correctIndex = 2,
            explanation = "In international 5v5 Flag Football, a 1-point PAT is attempted from the 5-yard line, while a 2-point conversion is attempted from the 10-yard line.",
            xpReward = 140
        ),
        PlaymakerQuestion(
            id = "pm_03",
            category = ChallengeCategory.RULES,
            difficulty = "ROOKIE",
            situationContext = "Your ball carrier is sprinting down the sideline inside the opponent's 5-yard 'No-Run Zone'.",
            question = "What happens if the offense calls a direct handoff or running play inside the 5-yard No-Run Zone?",
            options = listOf(
                "Legal as long as the QB pitches backward",
                "Illegal — all plays in the No-Run Zone must be forward passes",
                "Legal only on 4th down",
                "Counts for half points"
            ),
            correctIndex = 1,
            explanation = "No-Run Zones are located 5 yards before midfield and 5 yards before the goal line to prevent power-rushing collisions; offenses must execute forward pass plays.",
            xpReward = 100
        ),
        PlaymakerQuestion(
            id = "pm_04",
            category = ChallengeCategory.TACTICS,
            difficulty = "ELITE",
            situationContext = "4th & Goal from the 8-yard line. Defense shows Cover 2 High with an aggressive 7-yard blitzer.",
            question = "Which concept creates the fastest high-percentage read before the blitzer arrives?",
            options = listOf(
                "Four Verticals with a 5-step drop",
                "Center Snap-and-Mesh with a quick flat/seam read",
                "Double reverse flea-flicker",
                "QB keeper straight up the middle"
            ),
            correctIndex = 1,
            explanation = "A quick center release paired with a shallow mesh & flat read defeats both the 7-yard rush clock and two-deep safeties. Note: QBs cannot run past the line unless a handoff occurs.",
            xpReward = 150
        ),
        PlaymakerQuestion(
            id = "pm_05",
            category = ChallengeCategory.RULES,
            difficulty = "PRO",
            situationContext = "Your wide receiver catches a slant and instinctively swats away the defender's hand reaching for her flag belt.",
            question = "What penalty is called on the offense?",
            options = listOf(
                "Legal stiff-arm",
                "Flag Guarding (spot foul / 5-yard penalty & loss of down)",
                "Pass Interference",
                "Delay of Game"
            ),
            correctIndex = 1,
            explanation = "Flag guarding—shielding, swatting, spinning into contact, or covering flags with the ball or hands—is strictly prohibited to keep Flag Football fast and non-contact.",
            xpReward = 110
        ),
        PlaymakerQuestion(
            id = "pm_06",
            category = ChallengeCategory.SCENARIO,
            difficulty = "PRO",
            situationContext = "In a standard 50-yard IFAF Flag Football field, your offense takes possession at your own 5-yard line.",
            question = "How many downs do you get to cross midfield for a first down?",
            options = listOf(
                "3 downs",
                "4 downs to midfield, then 4 downs to score",
                "4 downs for every 10 yards",
                "5 downs total per possession"
            ),
            correctIndex = 1,
            explanation = "Teams have 4 downs to cross the midfield line for a first down, and once across midfield, 4 more downs to reach the end zone.",
            xpReward = 110
        )
    )

    val initialPolls: List<CommunityPoll> = listOf(
        CommunityPoll(
            id = "poll_01",
            tag = "OLYMPIC ROAD • LA28",
            title = "Which nation will surprise the world in 5v5 Flag Football?",
            subtitle = "Global fan pulse across IFAF emerging programs (Demo Poll)",
            options = listOf(
                PollOption("p1_a", "Mexico — Dynamic RPO & Blitz Speed", 1420),
                PollOption("p1_b", "Japan — Elite Precision & Execution", 1180),
                PollOption("p1_c", "Austria — European Tactical Discipline", 890),
                PollOption("p1_d", "France — Rising Athletic Secondary", 760)
            )
        ),
        CommunityPoll(
            id = "poll_02",
            tag = "TACTICAL DEBATE",
            title = "Most clutch fantasy position in 5v5 Flag Football?",
            subtitle = "Where should top fantasy budget go first?",
            options = listOf(
                PollOption("p2_a", "Elite Dual-Read Quarterback (QB)", 1640),
                PollOption("p2_b", "Separation Slot Receiver (WR)", 1290),
                PollOption("p2_c", "7-Yard Blitz Rusher (RUSH)", 680)
            )
        ),
        CommunityPoll(
            id = "poll_03",
            tag = "FAN EXPERIENCE",
            title = "Which interactive feature should FLAGVERSE expand next?",
            subtitle = "Help shape the digital fan ecosystem",
            options = listOf(
                PollOption("p3_a", "Live AR Field Playbook Simulator", 1510),
                PollOption("p3_b", "Head-to-Head Friend Fantasy Leagues", 1920),
                PollOption("p3_c", "Youth Academy Rules Certification", 830)
            )
        )
    )

    val baseLeaderboard: List<LeaderboardEntry> = listOf(
        LeaderboardEntry(1, "Sofia M.", "MEX", "Aztec Blitzers", 148.6, 1840),
        LeaderboardEntry(2, "Kaito R.", "JPN", "Tokyo Mesh 5", 136.2, 1620),
        LeaderboardEntry(3, "Lukas B.", "AUT", "Vienna Rushers", 124.5, 1410),
        LeaderboardEntry(4, "Emma K.", "USA", "Apex No-Run", 112.0, 1290),
        LeaderboardEntry(5, "Noah D.", "GBR", "London Deep Threat", 96.4, 980),
        LeaderboardEntry(6, "Claire P.", "FRA", "Paris Pick-Six", 82.0, 810),
        LeaderboardEntry(7, "Lucas W.", "GER", "Berlin Slot", 64.5, 620)
    )

    val countryEngagementMetrics: List<CountryEngagementMetric> = listOf(
        CountryEngagementMetric("United States", "USA", 42800, "+28%", 1.00f),
        CountryEngagementMetric("Mexico", "MEX", 36400, "+34%", 0.85f),
        CountryEngagementMetric("Germany", "GER", 24100, "+22%", 0.56f),
        CountryEngagementMetric("Japan", "JPN", 21900, "+31%", 0.51f),
        CountryEngagementMetric("Great Britain", "GBR", 18400, "+19%", 0.43f),
        CountryEngagementMetric("Austria", "AUT", 15200, "+25%", 0.36f),
        CountryEngagementMetric("France", "FRA", 13800, "+41%", 0.32f)
    )
}
