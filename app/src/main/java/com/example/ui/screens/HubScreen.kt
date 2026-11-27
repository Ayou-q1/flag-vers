package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.FlagverseSampleData
import com.example.model.CommunityPoll
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.NationalFlagBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ChampGold
import com.example.ui.theme.ElectricOrange
import com.example.ui.theme.ElectricOrangeBright
import com.example.ui.theme.EmeraldLive
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyElevated
import com.example.ui.theme.NavyVoid
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.FlagverseUiState
import com.example.viewmodel.HubSubTab

@Composable
fun HubScreen(
    uiState: FlagverseUiState,
    onSelectSubTab: (HubSubTab) -> Unit,
    onVoteInPoll: (String, Int) -> Unit,
    onClaimDailyBonus: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        // Segmented Header Tabs
        Surface(
            color = NavyCard,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, SlateBorder),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                HubSubTab.entries.forEach { tab ->
                    val selected = uiState.hubSubTab == tab
                    Surface(
                        color = if (selected) ElectricOrange else Color.Transparent,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelectSubTab(tab) }
                            .testTag("hub_tab_${tab.name.lowercase()}")
                    ) {
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (selected) Color.White else TextSecondary,
                            maxLines = 1,
                            modifier = Modifier
                                .padding(vertical = 10.dp, horizontal = 6.dp)
                                .align(Alignment.CenterVertically),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }

        when (uiState.hubSubTab) {
            HubSubTab.COMMUNITY -> CommunityContent(
                uiState = uiState,
                onVoteInPoll = onVoteInPoll
            )
            HubSubTab.REWARDS -> RewardsAndLeaderboardContent(
                uiState = uiState,
                onClaimDailyBonus = onClaimDailyBonus
            )
            HubSubTab.IFAF_INSIGHTS -> IfafInsightsContent(uiState = uiState)
        }
    }
}

@Composable
private fun CommunityContent(
    uiState: FlagverseUiState,
    onVoteInPoll: (String, Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(
                title = "Global Voice",
                subtitle = "Vote on live fan polls — results update immediately"
            )
        }
        item {
            DemoDataBadge("DEMO COMMUNITY POLLS • LOCAL PERSISTENCE")
        }
        items(uiState.polls, key = { it.id }) { poll ->
            PollCard(
                poll = poll,
                votedOptionIndex = uiState.persisted.pollVotes[poll.id],
                onVote = { optionIndex -> onVoteInPoll(poll.id, optionIndex) }
            )
        }
    }
}

@Composable
private fun PollCard(
    poll: CommunityPoll,
    votedOptionIndex: Int?,
    onVote: (Int) -> Unit
) {
    val totalVotes = poll.options.sumOf { it.baseVotes } + if (votedOptionIndex != null) 1 else 0
    Surface(
        color = NavyCard,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, SlateBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = ElectricOrange.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Forum,
                            contentDescription = null,
                            tint = ElectricOrangeBright,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = poll.tag,
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricOrangeBright
                        )
                    }
                }
                Text(
                    text = "$totalVotes VOTES",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }

            Text(
                text = poll.title,
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
            Text(
                text = poll.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                poll.options.forEachIndexed { index, option ->
                    val optionVotes = option.baseVotes + if (votedOptionIndex == index) 1 else 0
                    val ratio = if (totalVotes == 0) 0f else optionVotes.toFloat() / totalVotes.toFloat()
                    val pct = (ratio * 100).toInt()
                    val animatedRatio by animateFloatAsState(
                        targetValue = if (votedOptionIndex != null) ratio else 0f,
                        animationSpec = tween(550),
                        label = "poll_bar_${poll.id}_$index"
                    )
                    val isSelected = votedOptionIndex == index

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(NavyElevated.copy(alpha = 0.6f))
                            .border(
                                1.2.dp,
                                if (isSelected) NeonCyan else SlateBorder,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable { onVote(index) }
                            .testTag("poll_${poll.id}_opt_$index")
                    ) {
                        if (votedOptionIndex != null) {
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .fillMaxWidth()
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(animatedRatio)
                                        .height(48.dp)
                                        .background(
                                            if (isSelected) NeonCyan.copy(alpha = 0.22f)
                                            else ElectricOrange.copy(alpha = 0.14f)
                                        )
                                )
                            }
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 13.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "Your vote",
                                        tint = NeonCyan,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Text(
                                    text = option.label,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = TextPrimary
                                )
                            }
                            if (votedOptionIndex != null) {
                                Text(
                                    text = "$pct%",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (isSelected) NeonCyan else ChampGold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RewardsAndLeaderboardContent(
    uiState: FlagverseUiState,
    onClaimDailyBonus: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Level & XP Progress Card
        item {
            val levelProgress = (uiState.xpInCurrentLevel / 250f).coerceIn(0f, 1f)
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, ChampGold.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "LEVEL ${uiState.userLevel} • ${uiState.levelTitle.uppercase()}",
                                style = MaterialTheme.typography.headlineMedium,
                                color = ChampGold
                            )
                            Text(
                                text = "${uiState.persisted.xp} Total XP • ${uiState.persisted.streakDays}-Day Streak",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                        Surface(
                            color = if (uiState.persisted.dailyBonusClaimed) NavyElevated else ElectricOrange,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier.clickable(
                                enabled = !uiState.persisted.dailyBonusClaimed,
                                onClick = onClaimDailyBonus
                            )
                        ) {
                            Text(
                                text = if (uiState.persisted.dailyBonusClaimed) "CLAIMED ✓" else "+100 XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (uiState.persisted.dailyBonusClaimed) EmeraldLive else Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50))
                            .background(NavyElevated)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(levelProgress)
                                .height(10.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    Brush.horizontalGradient(listOf(ElectricOrange, ChampGold))
                                )
                        )
                    }
                    Text(
                        text = "${250 - uiState.xpInCurrentLevel} XP to Level ${uiState.userLevel + 1}",
                        style = MaterialTheme.typography.labelSmall,
                        color = NeonCyan
                    )
                }
            }
        }

        // Daily Challenges
        item {
            SectionHeader(
                title = "Daily Challenges",
                subtitle = "Earn bonus XP through interactive modules"
            )
        }
        items(uiState.dailyChallenges, key = { it.id }) { challenge ->
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(
                    1.dp,
                    if (challenge.isCompleted) EmeraldLive.copy(alpha = 0.55f) else SlateBorder
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = challenge.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "${challenge.subtitle} (${challenge.current}/${challenge.target})",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                    Surface(
                        color = if (challenge.isCompleted) EmeraldLive.copy(alpha = 0.2f) else NavyElevated,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = if (challenge.isCompleted) "DONE ✓" else "+${challenge.xpReward} XP",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (challenge.isCompleted) EmeraldLive else ChampGold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // Achievement Badges
        item {
            SectionHeader(
                title = "Achievement Badges",
                subtitle = "${uiState.achievements.count { it.unlocked }} of ${uiState.achievements.size} unlocked"
            )
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                uiState.achievements.chunked(2).forEach { rowBadges ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowBadges.forEach { badge ->
                            Surface(
                                color = if (badge.unlocked) NavyElevated else NavyCard,
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (badge.unlocked) ChampGold.copy(alpha = 0.65f) else SlateBorder
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = if (badge.unlocked) Icons.Filled.MilitaryTech else Icons.Filled.Lock,
                                            contentDescription = null,
                                            tint = if (badge.unlocked) ChampGold else TextSecondary,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Text(
                                            text = "+${badge.xpBonus} XP",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (badge.unlocked) EmeraldLive else TextSecondary
                                        )
                                    }
                                    Text(
                                        text = badge.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = badge.description,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Dynamic Global Leaderboard
        item {
            SectionHeader(
                title = "Global Fantasy Leaderboard",
                subtitle = "Simulate matchweeks in the Arena to climb ranks"
            )
        }
        items(uiState.dynamicLeaderboard, key = { "${it.rank}_${it.managerName}" }) { entry ->
            Surface(
                color = if (entry.isCurrentUser) ElectricOrange.copy(alpha = 0.18f) else NavyCard,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(
                    1.dp,
                    if (entry.isCurrentUser) ElectricOrange else SlateBorder
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(
                                    when (entry.rank) {
                                        1 -> ChampGold
                                        2 -> Color(0xFFCBD5E1)
                                        3 -> Color(0xFFCD7F32)
                                        else -> NavyElevated
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "#${entry.rank}",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (entry.rank <= 3) NavyVoid else TextPrimary
                            )
                        }
                        NationalFlagBadge(entry.countryCode, width = 24.dp, height = 16.dp)
                        Column {
                            Text(
                                text = entry.managerName,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (entry.isCurrentUser) ElectricOrangeBright else TextPrimary
                            )
                            Text(
                                text = "${entry.squadName} • ${entry.xp} XP",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                    Text(
                        text = "${String.format("%.1f", entry.fantasyPoints)} PTS",
                        fontFamily = JetBrainsMonoFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = ChampGold
                    )
                }
            }
        }
    }
}

@Composable
private fun IfafInsightsContent(uiState: FlagverseUiState) {
    val trendValues = listOf(0.28f, 0.39f, 0.46f, 0.62f, 0.78f, 0.94f)
    val months = listOf("JUN", "JUL", "AUG", "SEP", "OCT", "NOV")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(
                title = "IFAF Executive Insights",
                subtitle = "Federation fan engagement & digital ecosystem telemetry"
            )
        }
        item {
            DemoDataBadge("ILLUSTRATIVE EXECUTIVE DEMO TELEMETRY")
        }

        // KPI Grid
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    InsightKpiCard(
                        title = "DEMO FAN REACH",
                        value = "172.6K",
                        delta = "+29% YoY",
                        icon = Icons.Filled.Public,
                        accent = NeonCyan,
                        modifier = Modifier.weight(1f)
                    )
                    InsightKpiCard(
                        title = "FANTASY SQUADS",
                        value = "${64200 + if (uiState.isSquadFull) 1 else 0}",
                        delta = "Avg 4.8 Picks",
                        icon = Icons.Filled.EmojiEvents,
                        accent = ElectricOrange,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    InsightKpiCard(
                        title = "PLAYMAKER RATE",
                        value = "78.4%",
                        delta = "Rule Mastery",
                        icon = Icons.Filled.TrendingUp,
                        accent = EmeraldLive,
                        modifier = Modifier.weight(1f)
                    )
                    InsightKpiCard(
                        title = "POLL VOTES",
                        value = "${12030 + uiState.persisted.pollVotes.size}",
                        delta = "48 Nations",
                        icon = Icons.Filled.Analytics,
                        accent = ChampGold,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Growth Trend Canvas Chart
        item {
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, SlateBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "6-MONTH ENGAGEMENT VELOCITY (DEMO)",
                                style = MaterialTheme.typography.headlineMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "Monthly active digital fan interactions",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                        Text(
                            text = "+34%",
                            style = MaterialTheme.typography.headlineMedium,
                            color = EmeraldLive
                        )
                    }

                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                    ) {
                        val w = size.width
                        val h = size.height
                        val stepX = w / (trendValues.size - 1)

                        // Grid lines
                        for (i in 1..3) {
                            val y = h * (i / 4f)
                            drawLine(
                                color = SlateBorder.copy(alpha = 0.5f),
                                start = Offset(0f, y),
                                end = Offset(w, y),
                                strokeWidth = 1.dp.toPx()
                            )
                        }

                        val points = trendValues.mapIndexed { idx, v ->
                            Offset(idx * stepX, h - (v * (h * 0.85f)) - 10f)
                        }

                        val fillPath = Path().apply {
                            moveTo(points.first().x, h)
                            points.forEach { lineTo(it.x, it.y) }
                            lineTo(points.last().x, h)
                            close()
                        }
                        drawPath(
                            path = fillPath,
                            brush = Brush.verticalGradient(
                                listOf(NeonCyan.copy(alpha = 0.35f), Color.Transparent)
                            )
                        )

                        val linePath = Path().apply {
                            moveTo(points.first().x, points.first().y)
                            points.drop(1).forEach { lineTo(it.x, it.y) }
                        }
                        drawPath(
                            path = linePath,
                            color = NeonCyan,
                            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                        )

                        points.forEach { pt ->
                            drawCircle(color = ElectricOrange, radius = 5.dp.toPx(), center = pt)
                            drawCircle(color = NavyVoid, radius = 2.5.dp.toPx(), center = pt)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        months.forEach { month ->
                            Text(
                                text = month,
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }
        }

        // Country-level Engagement Breakdown
        item {
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, SlateBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "COUNTRY-LEVEL ADOPTION (DEMO)",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                    FlagverseSampleData.countryEngagementMetrics.forEach { metric ->
                        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    NationalFlagBadge(metric.countryCode, width = 22.dp, height = 15.dp)
                                    Text(
                                        text = metric.countryName,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = TextPrimary
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        text = "${metric.activeManagers / 1000}.${(metric.activeManagers % 1000) / 100}K",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = metric.growthPct,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = EmeraldLive
                                    )
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(NavyElevated)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(metric.ratio)
                                        .height(7.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(ElectricOrange, NeonCyan)
                                            )
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InsightKpiCard(
    title: String,
    value: String,
    delta: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = NavyCard,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, SlateBorder),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = value,
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = TextPrimary
            )
            Text(
                text = delta,
                style = MaterialTheme.typography.labelSmall,
                color = accent
            )
        }
    }
}
