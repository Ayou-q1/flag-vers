package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.SportsFootball
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Athlete
import com.example.model.FlagMatch
import com.example.model.MatchStatus
import com.example.ui.theme.ChampGold
import com.example.ui.theme.CrimsonAlert
import com.example.ui.theme.ElectricOrange
import com.example.ui.theme.ElectricOrangeBright
import com.example.ui.theme.EmeraldLive
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyElevated
import com.example.ui.theme.NavySurface
import com.example.ui.theme.NavyVoid
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AthleteProfileSheet(
    athlete: Athlete,
    isDrafted: Boolean,
    isSquadLocked: Boolean,
    onDismiss: () -> Unit,
    onToggleSquad: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = NavySurface,
        contentColor = TextPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp)
        ) {
            // Hero Header Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(NavyCard)
                    .border(1.dp, SlateBorder, RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = athlete.portraitResId),
                    contentDescription = "${athlete.name} studio portrait",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    NavyVoid.copy(alpha = 0.25f),
                                    NavyVoid.copy(alpha = 0.92f)
                                )
                            )
                        )
                )

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(50))
                        .background(NavyVoid.copy(alpha = 0.7f))
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close profile",
                        tint = TextPrimary
                    )
                }

                DemoDataBadge(
                    text = "DEMO ATHLETE PROFILE",
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                )

                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            NationalFlagBadge(athlete.countryCode, width = 28.dp, height = 19.dp)
                            Text(
                                text = "${athlete.countryName.uppercase()} • #${athlete.jerseyNumber}",
                                style = MaterialTheme.typography.labelMedium,
                                color = NeonCyan
                            )
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = athlete.name,
                            style = MaterialTheme.typography.displayMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "${athlete.position.fullName} • ${athlete.teamName}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                    Surface(
                        color = NavyVoid.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, ChampGold)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = athlete.overallRating.toString(),
                                style = MaterialTheme.typography.headlineLarge,
                                color = ChampGold
                            )
                            Text(
                                text = "OVR",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Key Career Numbers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ProfileMetricBox(
                    label = athlete.stats.primaryStatLabel,
                    value = athlete.stats.primaryStatValue,
                    accent = ElectricOrange,
                    modifier = Modifier.weight(1f)
                )
                ProfileMetricBox(
                    label = athlete.stats.secondaryStatLabel,
                    value = athlete.stats.secondaryStatValue,
                    accent = NeonCyan,
                    modifier = Modifier.weight(1f)
                )
                ProfileMetricBox(
                    label = athlete.stats.tertiaryStatLabel,
                    value = athlete.stats.tertiaryStatValue,
                    accent = ChampGold,
                    modifier = Modifier.weight(1f)
                )
                ProfileMetricBox(
                    label = "AVG FPTS",
                    value = String.format("%.1f", athlete.stats.avgFantasyPoints),
                    accent = EmeraldLive,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = athlete.bio,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )

            Spacer(Modifier.height(18.dp))

            // Attribute Bars
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, SlateBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "ATHLETE PERFORMANCE RATINGS",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextPrimary
                    )
                    AnimatedAttributeBar("Sprint Speed", athlete.stats.speed, ElectricOrange)
                    AnimatedAttributeBar("Cut & Flag Agility", athlete.stats.agility, NeonCyan)
                    AnimatedAttributeBar("5v5 Tactical IQ", athlete.stats.iq, ChampGold)
                    AnimatedAttributeBar("Clutch Playmaking", athlete.stats.playmaking, EmeraldLive)
                }
            }

            Spacer(Modifier.height(16.dp))

            // Recent Match History
            Text(
                text = "RECENT MATCH LOG (DEMO)",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Spacer(Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                athlete.recentMatches.forEach { perf ->
                    Surface(
                        color = NavyCard,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, SlateBorder)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                NationalFlagBadge(perf.opponentCode, width = 24.dp, height = 16.dp)
                                Column {
                                    Text(
                                        text = "vs ${perf.opponentCode} • ${perf.result}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = TextPrimary
                                    )
                                    Text(
                                        text = perf.summary,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextSecondary
                                    )
                                }
                            }
                            Surface(
                                color = EmeraldLive.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = "${String.format("%.1f", perf.fantasyPoints)} PTS",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = EmeraldLive,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = onToggleSquad,
                enabled = !isSquadLocked,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isDrafted) CrimsonAlert else ElectricOrange,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("profile_toggle_squad_button")
            ) {
                Icon(
                    imageVector = if (isDrafted) Icons.Filled.Remove else Icons.Filled.Add,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = when {
                        isSquadLocked -> "SQUAD LOCKED FOR MATCHWEEK"
                        isDrafted -> "REMOVE FROM FANTASY SQUAD"
                        else -> "DRAFT FOR $${String.format("%.1f", athlete.fantasyCost)}M"
                    },
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun ProfileMetricBox(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = NavyCard,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, SlateBorder),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = accent
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                fontSize = 9.sp,
                maxLines = 1
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerCompareSheet(
    first: Athlete,
    second: Athlete,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = NavySurface,
        contentColor = TextPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "HEAD-TO-HEAD COMPARISON",
                    style = MaterialTheme.typography.headlineLarge,
                    color = TextPrimary
                )
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Close compare", tint = TextPrimary)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CompareHeaderCard(first, ElectricOrange, Modifier.weight(1f))
                CompareHeaderCard(second, NeonCyan, Modifier.weight(1f))
            }

            CompareMetricRow("Overall Rating", first.overallRating, second.overallRating)
            CompareMetricRow("Sprint Speed", first.stats.speed, second.stats.speed)
            CompareMetricRow("Cut & Flag Agility", first.stats.agility, second.stats.agility)
            CompareMetricRow("5v5 Tactical IQ", first.stats.iq, second.stats.iq)
            CompareMetricRow("Playmaking", first.stats.playmaking, second.stats.playmaking)

            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, SlateBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$${String.format("%.1f", first.fantasyCost)}M",
                        style = MaterialTheme.typography.titleMedium,
                        color = ElectricOrange
                    )
                    Text(
                        text = "FANTASY VALUE",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                    Text(
                        text = "$${String.format("%.1f", second.fantasyCost)}M",
                        style = MaterialTheme.typography.titleMedium,
                        color = NeonCyan
                    )
                }
            }
        }
    }
}

@Composable
private fun CompareHeaderCard(athlete: Athlete, accent: Color, modifier: Modifier = Modifier) {
    Surface(
        color = NavyCard,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.7f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = athlete.portraitResId),
                contentDescription = athlete.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(14.dp))
            )
            Spacer(Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                NationalFlagBadge(athlete.countryCode, width = 20.dp, height = 14.dp)
                Text(
                    text = athlete.position.label,
                    style = MaterialTheme.typography.labelMedium,
                    color = accent
                )
            }
            Text(
                text = athlete.name,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Avg ${String.format("%.1f", athlete.stats.avgFantasyPoints)} pts",
                style = MaterialTheme.typography.labelSmall,
                color = EmeraldLive
            )
        }
    }
}

@Composable
private fun CompareMetricRow(label: String, firstVal: Int, secondVal: Int) {
    Surface(
        color = NavyCard,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, SlateBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "$firstVal",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (firstVal >= secondVal) ElectricOrange else TextSecondary
                )
                Text(
                    text = label.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                Text(
                    text = "$secondVal",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (secondVal >= firstVal) NeonCyan else TextSecondary
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                        .background(NavyElevated),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(firstVal / 100f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(50))
                            .background(ElectricOrange)
                    )
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                        .background(NavyElevated)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(secondVal / 100f)
                            .height(6.dp)
                            .clip(RoundedCornerShape(50))
                            .background(NeonCyan)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchDetailSheet(
    match: FlagMatch,
    onDismiss: () -> Unit,
    onPerformerClick: (String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = NavySurface,
        contentColor = TextPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                DemoDataBadge("DEMO MATCH CENTER FEED")
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Close match", tint = TextPrimary)
                }
            }

            // Scoreboard Card
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, SlateBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${match.competition} • ${match.round}",
                        style = MaterialTheme.typography.labelMedium,
                        color = NeonCyan,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            NationalFlagBadge(match.homeCode, width = 44.dp, height = 30.dp)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = match.homeCountry,
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = if (match.status == MatchStatus.UPCOMING) "VS" else "${match.homeScore} : ${match.awayScore}",
                                style = MaterialTheme.typography.displayMedium,
                                color = ChampGold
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
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            NationalFlagBadge(match.awayCode, width = 44.dp, height = 30.dp)
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = match.awayCountry,
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "${match.venue} — ${match.summary}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Team Comparison Stats
            Text(
                text = "MATCH TELEMETRY",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, SlateBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    match.teamStats.forEach { stat ->
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(stat.homeValue, style = MaterialTheme.typography.labelLarge, color = ElectricOrange)
                                Text(stat.label.uppercase(), style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                Text(stat.awayValue, style = MaterialTheme.typography.labelLarge, color = NeonCyan)
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(NeonCyan.copy(alpha = 0.75f))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(stat.homeRatio.coerceIn(0.15f, 0.85f))
                                        .height(7.dp)
                                        .background(ElectricOrange)
                                )
                            }
                        }
                    }
                }
            }

            // Key Performers
            Text(
                text = "KEY PERFORMERS (TAP FOR PROFILE)",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            match.topPerformers.forEach { performer ->
                Surface(
                    color = NavyCard,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPerformerClick(performer.athleteId) }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            NationalFlagBadge(performer.countryCode, width = 24.dp, height = 16.dp)
                            Column {
                                Text(
                                    text = "${performer.athleteName} (${performer.position.label})",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TextPrimary
                                )
                                Text(
                                    text = performer.statLine,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextSecondary
                                )
                            }
                        }
                        Text(
                            text = "${String.format("%.1f", performer.fantasyPoints)} FP",
                            style = MaterialTheme.typography.labelMedium,
                            color = ChampGold
                        )
                    }
                }
            }

            // Play-by-Play Demo Log
            Text(
                text = "PLAY-BY-PLAY HIGHLIGHTS",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            match.playByPlay.forEach { event ->
                Surface(
                    color = NavyElevated.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SportsFootball,
                            contentDescription = null,
                            tint = ElectricOrange,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = event,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary
                        )
                    }
                }
            }
        }
    }
}
