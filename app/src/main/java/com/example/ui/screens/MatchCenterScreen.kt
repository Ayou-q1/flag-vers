package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.FlagMatch
import com.example.model.MatchStatus
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.NationalFlagBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ChampGold
import com.example.ui.theme.ElectricOrange
import com.example.ui.theme.ElectricOrangeBright
import com.example.ui.theme.EmeraldLive
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyElevated
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.FlagverseUiState

@Composable
fun MatchCenterScreen(
    uiState: FlagverseUiState,
    onSelectFilter: (MatchStatus?) -> Unit,
    onMatchClick: (FlagMatch) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SectionHeader(
                    title = "Live Match Center",
                    subtitle = "Tap any match for box score & play-by-play",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        item {
            DemoDataBadge("ILLUSTRATIVE DEMO FIXTURES & SCORES")
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = uiState.selectedMatchFilter == null,
                        onClick = { onSelectFilter(null) },
                        label = { Text("ALL (${uiState.matches.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ElectricOrange,
                            selectedLabelColor = Color.White,
                            containerColor = NavyCard,
                            labelColor = TextSecondary
                        )
                    )
                }
                items(MatchStatus.entries) { status ->
                    val count = uiState.matches.count { it.status == status }
                    FilterChip(
                        selected = uiState.selectedMatchFilter == status,
                        onClick = {
                            onSelectFilter(if (uiState.selectedMatchFilter == status) null else status)
                        },
                        label = { Text("${status.label} ($count)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = when (status) {
                                MatchStatus.LIVE -> EmeraldLive
                                MatchStatus.UPCOMING -> ElectricOrange
                                MatchStatus.FINAL -> NeonCyan
                            },
                            selectedLabelColor = Color.Black,
                            containerColor = NavyCard,
                            labelColor = TextSecondary
                        )
                    )
                }
            }
        }

        items(uiState.filteredMatches, key = { it.id }) { match ->
            MatchCenterCard(
                match = match,
                onClick = { onMatchClick(match) }
            )
        }
    }
}

@Composable
private fun MatchCenterCard(
    match: FlagMatch,
    onClick: () -> Unit
) {
    Surface(
        color = NavyCard,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            1.dp,
            if (match.status == MatchStatus.LIVE) EmeraldLive.copy(alpha = 0.55f) else SlateBorder
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag("match_card_${match.id}")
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
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = match.competition,
                        style = MaterialTheme.typography.labelMedium,
                        color = NeonCyan
                    )
                    Text(
                        text = match.round,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
                Surface(
                    color = when (match.status) {
                        MatchStatus.LIVE -> EmeraldLive.copy(alpha = 0.2f)
                        MatchStatus.UPCOMING -> ElectricOrange.copy(alpha = 0.2f)
                        MatchStatus.FINAL -> NavyElevated
                    },
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(
                        1.dp,
                        when (match.status) {
                            MatchStatus.LIVE -> EmeraldLive.copy(alpha = 0.6f)
                            MatchStatus.UPCOMING -> ElectricOrange.copy(alpha = 0.6f)
                            MatchStatus.FINAL -> SlateBorder
                        }
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        if (match.status == MatchStatus.LIVE) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldLive)
                            )
                        }
                        Text(
                            text = match.clockOrTime,
                            style = MaterialTheme.typography.labelSmall,
                            color = when (match.status) {
                                MatchStatus.LIVE -> EmeraldLive
                                MatchStatus.UPCOMING -> ElectricOrangeBright
                                MatchStatus.FINAL -> TextSecondary
                            }
                        )
                    }
                }
            }

            // Teams & Score Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(NavyElevated.copy(alpha = 0.5f))
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    NationalFlagBadge(match.homeCode, width = 34.dp, height = 24.dp)
                    Column {
                        Text(
                            text = match.homeCountry,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = match.homeCode,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }

                Text(
                    text = if (match.status == MatchStatus.UPCOMING) "VS" else "${match.homeScore}  :  ${match.awayScore}",
                    style = MaterialTheme.typography.displayMedium,
                    color = ChampGold,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier.weight(1f)
                ) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = match.awayCountry,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = match.awayCode,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                    Spacer(Modifier.width(10.dp))
                    NationalFlagBadge(match.awayCode, width = 34.dp, height = 24.dp)
                }
            }

            // Venue + CTA
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.LocationOn,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = match.venue,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "TELEMETRY",
                        style = MaterialTheme.typography.labelMedium,
                        color = ElectricOrangeBright
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = ElectricOrangeBright,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
