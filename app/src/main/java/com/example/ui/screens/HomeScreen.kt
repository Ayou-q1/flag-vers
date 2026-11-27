package com.example.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.SportsFootball
import androidx.compose.material.icons.filled.Stadium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.FlagverseSampleData
import com.example.model.Athlete
import com.example.model.FlagMatch
import com.example.model.MatchStatus
import com.example.ui.components.AthleteGameCard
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
fun HomeScreen(
    uiState: FlagverseUiState,
    onEnterArena: () -> Unit,
    onOpenMatches: () -> Unit,
    onOpenPlaymaker: () -> Unit,
    onOpenHubTab: (HubSubTab) -> Unit,
    onAthleteClick: (Athlete) -> Unit,
    onDraftToggle: (Athlete) -> Unit,
    onMatchClick: (FlagMatch) -> Unit,
    onClaimDailyBonus: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hero_pulse")
    val liveAlpha by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "live_dot_alpha"
    )

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Animated Hero Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .height(290.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, SlateBorder, RoundedCornerShape(24.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_stadium),
                    contentDescription = "Flag Football night stadium hero banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    NavyVoid.copy(alpha = 0.45f),
                                    NavyVoid.copy(alpha = 0.72f),
                                    NavyVoid.copy(alpha = 0.96f)
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        DemoDataBadge("IFAF WORLD DEMO")
                        Surface(
                            color = EmeraldLive.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, EmeraldLive.copy(alpha = 0.6f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .alpha(liveAlpha)
                                        .clip(CircleShape)
                                        .background(EmeraldLive)
                                )
                                Text(
                                    text = "2 LIVE SIMS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EmeraldLive
                                )
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "THE FUTURE OF 5v5 FLAG FOOTBALL",
                            style = MaterialTheme.typography.labelMedium,
                            color = NeonCyan
                        )
                        Text(
                            text = "BUILD YOUR GLOBAL FANTASY SQUAD",
                            style = MaterialTheme.typography.displayMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "Draft elite 5v5 athletes, track match telemetry, solve tactical challenges, and climb the global leaderboard.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        Spacer(Modifier.height(4.dp))
                        Button(
                            onClick = onEnterArena,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ElectricOrange,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("enter_arena_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.SportsFootball,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "ENTER THE ARENA",
                                style = MaterialTheme.typography.labelLarge
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        // 2. Fantasy Pulse & Daily Bonus
        item {
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, SlateBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = uiState.persisted.squadName.uppercase(),
                                style = MaterialTheme.typography.headlineMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "${uiState.levelTitle} • Rank #${uiState.userLeaderboardRank}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = NeonCyan
                            )
                        }
                        Surface(
                            color = if (uiState.persisted.dailyBonusClaimed) NavyElevated else ElectricOrange,
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .clickable(
                                    enabled = !uiState.persisted.dailyBonusClaimed,
                                    onClick = onClaimDailyBonus
                                )
                                .testTag("claim_daily_bonus_button")
                        ) {
                            Text(
                                text = if (uiState.persisted.dailyBonusClaimed) "STREAK CLAIMED ✓" else "CLAIM +100 XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (uiState.persisted.dailyBonusClaimed) EmeraldLive else Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PulseStatTile(
                            label = "FANTASY PTS",
                            value = String.format("%.1f", uiState.persisted.totalFantasyPoints),
                            accent = ChampGold,
                            modifier = Modifier.weight(1f)
                        )
                        PulseStatTile(
                            label = "SQUAD",
                            value = "${uiState.squadAthletes.size}/${FlagverseSampleData.SQUAD_MAX_SIZE}",
                            accent = ElectricOrange,
                            modifier = Modifier.weight(1f)
                        )
                        PulseStatTile(
                            label = "CAP LEFT",
                            value = "$${String.format("%.1f", uiState.squadBudgetRemaining)}M",
                            accent = NeonCyan,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // 3. Quick Universe Navigation Grid
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SectionHeader(
                    title = "Explore Flagverse",
                    subtitle = "Jump directly into any interactive module"
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickHubTile(
                        title = "Playmaker",
                        subtitle = "${uiState.persisted.correctQuestionIds.size}/${FlagverseSampleData.playmakerQuestions.size} Solved",
                        icon = Icons.Filled.Psychology,
                        accent = NeonCyan,
                        onClick = onOpenPlaymaker,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_playmaker")
                    )
                    QuickHubTile(
                        title = "Match Center",
                        subtitle = "Live & Upcoming",
                        icon = Icons.Filled.Stadium,
                        accent = EmeraldLive,
                        onClick = onOpenMatches,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_matches")
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickHubTile(
                        title = "Global Voice",
                        subtitle = "Fan Polls & Votes",
                        icon = Icons.Filled.Forum,
                        accent = ElectricOrange,
                        onClick = { onOpenHubTab(HubSubTab.COMMUNITY) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_community")
                    )
                    QuickHubTile(
                        title = "IFAF Insights",
                        subtitle = "Executive Telemetry",
                        icon = Icons.Filled.Analytics,
                        accent = ChampGold,
                        onClick = { onOpenHubTab(HubSubTab.IFAF_INSIGHTS) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_tile_insights")
                    )
                }
            }
        }

        // 4. Featured Athletes Carousel
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = "Featured Demo Athletes",
                    subtitle = "Tap any card for full stats & match log",
                    actionLabel = "FULL ROSTER",
                    onActionClick = onEnterArena,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.athletes.filter { it.isFeatured }, key = { it.id }) { athlete ->
                        val isDrafted = athlete.id in uiState.persisted.selectedSquadIds
                        AthleteGameCard(
                            athlete = athlete,
                            isDrafted = isDrafted,
                            isCompareMode = false,
                            isSelectedForCompare = false,
                            onCardClick = { onAthleteClick(athlete) },
                            onActionClick = { onDraftToggle(athlete) },
                            modifier = Modifier.width(206.dp)
                        )
                    }
                }
            }
        }

        // 5. Featured Matches Preview
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SectionHeader(
                    title = "Live & Upcoming Matches",
                    subtitle = "Illustrative showcase fixtures — tap for box score",
                    actionLabel = "ALL MATCHES",
                    onActionClick = onOpenMatches,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.matches.take(4), key = { it.id }) { match ->
                        HomeMatchPreviewCard(
                            match = match,
                            onClick = { onMatchClick(match) }
                        )
                    }
                }
            }
        }

        // 6. Rewards & Leaderboard Callout
        item {
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, ChampGold.copy(alpha = 0.4f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clickable { onOpenHubTab(HubSubTab.REWARDS) }
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(ChampGold.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = ChampGold
                            )
                        }
                        Column {
                            Text(
                                text = "GLOBAL LEADERBOARD & BADGES",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "${uiState.achievements.count { it.unlocked }}/${uiState.achievements.size} badges unlocked • ${uiState.persisted.xp} XP",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Open rewards",
                        tint = ChampGold
                    )
                }
            }
        }
    }
}

@Composable
private fun PulseStatTile(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = NavyElevated.copy(alpha = 0.7f),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = accent
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                fontSize = 9.sp
            )
        }
    }
}

@Composable
private fun QuickHubTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = NavyCard,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, SlateBorder),
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun HomeMatchPreviewCard(
    match: FlagMatch,
    onClick: () -> Unit
) {
    Surface(
        color = NavyCard,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            1.dp,
            if (match.status == MatchStatus.LIVE) EmeraldLive.copy(alpha = 0.5f) else SlateBorder
        ),
        modifier = Modifier
            .width(250.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = match.round.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                Surface(
                    color = when (match.status) {
                        MatchStatus.LIVE -> EmeraldLive.copy(alpha = 0.2f)
                        MatchStatus.UPCOMING -> ElectricOrange.copy(alpha = 0.2f)
                        MatchStatus.FINAL -> NavyElevated
                    },
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = match.clockOrTime,
                        style = MaterialTheme.typography.labelSmall,
                        color = when (match.status) {
                            MatchStatus.LIVE -> EmeraldLive
                            MatchStatus.UPCOMING -> ElectricOrangeBright
                            MatchStatus.FINAL -> TextSecondary
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    NationalFlagBadge(match.homeCode, width = 28.dp, height = 19.dp)
                    Text(
                        text = match.homeCode,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                }
                Text(
                    text = if (match.status == MatchStatus.UPCOMING) "VS" else "${match.homeScore} - ${match.awayScore}",
                    style = MaterialTheme.typography.headlineMedium,
                    color = ChampGold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = match.awayCode,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    NationalFlagBadge(match.awayCode, width = 28.dp, height = 19.dp)
                }
            }

            Text(
                text = match.venue,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                maxLines = 1
            )
        }
    }
}
