package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.FlagverseSampleData
import com.example.model.Athlete
import com.example.model.Position
import com.example.ui.components.AthleteGameCard
import com.example.ui.components.DemoDataBadge
import com.example.ui.components.NationalFlagBadge
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ChampGold
import com.example.ui.theme.CrimsonAlert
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

@Composable
fun FantasyArenaScreen(
    uiState: FlagverseUiState,
    onSearchChange: (String) -> Unit,
    onPositionFilter: (Position?) -> Unit,
    onToggleSquadAthlete: (Athlete) -> Unit,
    onAutoFill: () -> Unit,
    onToggleLock: () -> Unit,
    onSimulateMatchweek: () -> Unit,
    onResetSquad: () -> Unit,
    onToggleCompareMode: () -> Unit,
    onSelectForCompare: (String) -> Unit,
    onAthleteClick: (Athlete) -> Unit,
    modifier: Modifier = Modifier
) {
    val budgetRatio by animateFloatAsState(
        targetValue = (uiState.squadBudgetUsed / FlagverseSampleData.BUDGET_CAP_MILLIONS).toFloat().coerceIn(0f, 1f),
        label = "budget_ratio"
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val columns = if (maxWidth >= 700.dp) 3 else 2
        val chunkedAthletes = uiState.filteredAthletes.chunked(columns)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Arena Header + Budget Cap Card
            item {
                Surface(
                    color = NavyCard,
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, SlateBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "5v5 FANTASY ARENA",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Draft 5 athletes within the \$55.0M cap",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TextSecondary
                                )
                            }
                            DemoDataBadge("DEMO ROSTER")
                        }

                        // Budget progress bar
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "BUDGET: $${String.format("%.1f", uiState.squadBudgetUsed)}M / $55.0M",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ChampGold
                                )
                                Text(
                                    text = "$${String.format("%.1f", uiState.squadBudgetRemaining)}M LEFT",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NeonCyan
                                )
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
                                        .fillMaxWidth(budgetRatio)
                                        .height(10.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(
                                            Brush.horizontalGradient(
                                                listOf(ElectricOrange, ChampGold)
                                            )
                                        )
                                )
                            }
                        }

                        // 5 Squad Slots Visual Pitch Strip
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            for (slotIndex in 0 until FlagverseSampleData.SQUAD_MAX_SIZE) {
                                val drafted = uiState.squadAthletes.getOrNull(slotIndex)
                                SquadSlotChip(
                                    athlete = drafted,
                                    isLocked = uiState.persisted.isSquadLocked,
                                    onClick = {
                                        if (drafted != null) {
                                            onAthleteClick(drafted)
                                        }
                                    },
                                    onRemove = {
                                        if (drafted != null) {
                                            onToggleSquadAthlete(drafted)
                                        }
                                    },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        // Primary Controls
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = onAutoFill,
                                enabled = !uiState.persisted.isSquadLocked && !uiState.isSquadFull,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.6f)),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("arena_autofill_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    tint = NeonCyan,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(5.dp))
                                Text(
                                    text = "AUTO-FILL",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NeonCyan
                                )
                            }

                            OutlinedButton(
                                onClick = onToggleLock,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (uiState.persisted.isSquadLocked) ChampGold else SlateBorder
                                ),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("arena_lock_button")
                            ) {
                                Icon(
                                    imageVector = if (uiState.persisted.isSquadLocked) Icons.Filled.Lock else Icons.Filled.LockOpen,
                                    contentDescription = null,
                                    tint = if (uiState.persisted.isSquadLocked) ChampGold else TextPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(5.dp))
                                Text(
                                    text = if (uiState.persisted.isSquadLocked) "UNLOCK" else "LOCK TEAM",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (uiState.persisted.isSquadLocked) ChampGold else TextPrimary
                                )
                            }

                            IconButton(
                                onClick = onResetSquad,
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(NavyElevated)
                                    .testTag("arena_reset_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Refresh,
                                    contentDescription = "Reset squad",
                                    tint = TextSecondary
                                )
                            }
                        }

                        Button(
                            onClick = onSimulateMatchweek,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ElectricOrange,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("arena_simulate_button")
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "SIMULATE MATCHWEEK (EARN POINTS & XP)",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }

            // 2. Simulation Result Card (if simulated)
            item {
                AnimatedVisibility(visible = uiState.lastSimulationScores.isNotEmpty()) {
                    Surface(
                        color = NavyCard,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.5.dp, EmeraldLive.copy(alpha = 0.7f))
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
                                        text = "SIMULATED MATCHWEEK #${uiState.persisted.simulatedMatchweeks}",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = EmeraldLive
                                    )
                                    Text(
                                        text = "Total Fantasy Score: ${String.format("%.1f", uiState.lastSimulationTotal)} PTS",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = TextPrimary
                                    )
                                }
                                Text(
                                    text = "+${String.format("%.1f", uiState.lastSimulationTotal)}",
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 22.sp,
                                    color = ChampGold
                                )
                            }

                            uiState.lastSimulationScores.forEach { score ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(NavyElevated.copy(alpha = 0.65f))
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${score.athleteName} (${score.position.label})",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = TextPrimary
                                        )
                                        Text(
                                            text = score.highlight,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TextSecondary
                                        )
                                    }
                                    Text(
                                        text = "${String.format("%.1f", score.points)} PTS",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = EmeraldLive
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3. Roster Controls: Search, Compare Toggle, Position Filters
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        title = "Athlete Pool",
                        subtitle = if (uiState.compareModeEnabled) {
                            "Select 2 athletes to compare (${uiState.compareIds.size}/2)"
                        } else {
                            "${uiState.filteredAthletes.size} athletes available"
                        },
                        actionLabel = if (uiState.compareModeEnabled) "EXIT COMPARE" else "COMPARE 2",
                        onActionClick = onToggleCompareMode
                    )

                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = {
                            Text("Search athlete, nation, or position...", color = TextSecondary)
                        },
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = null, tint = NeonCyan)
                        },
                        trailingIcon = {
                            if (uiState.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Filled.Close, contentDescription = "Clear search", tint = TextSecondary)
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NeonCyan,
                            unfocusedBorderColor = SlateBorder,
                            focusedContainerColor = NavyCard,
                            unfocusedContainerColor = NavyCard,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("arena_search_input")
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = uiState.selectedPositionFilter == null,
                                onClick = { onPositionFilter(null) },
                                label = { Text("ALL") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = ElectricOrange,
                                    selectedLabelColor = Color.White,
                                    containerColor = NavyCard,
                                    labelColor = TextSecondary
                                )
                            )
                        }
                        items(Position.entries) { pos ->
                            FilterChip(
                                selected = uiState.selectedPositionFilter == pos,
                                onClick = {
                                    onPositionFilter(if (uiState.selectedPositionFilter == pos) null else pos)
                                },
                                label = { Text(pos.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = ElectricOrange,
                                    selectedLabelColor = Color.White,
                                    containerColor = NavyCard,
                                    labelColor = TextSecondary
                                )
                            )
                        }
                        item {
                            FilterChip(
                                selected = uiState.compareModeEnabled,
                                onClick = onToggleCompareMode,
                                leadingIcon = {
                                    Icon(
                                        Icons.Filled.CompareArrows,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                label = { Text("COMPARE") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = NeonCyan,
                                    selectedLabelColor = NavyVoid,
                                    containerColor = NavyCard,
                                    labelColor = NeonCyan
                                )
                            )
                        }
                    }
                }
            }

            // 4. Athlete Cards Grid
            items(chunkedAthletes) { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { athlete ->
                        val isDrafted = athlete.id in uiState.persisted.selectedSquadIds
                        val isSelectedForCompare = athlete.id in uiState.compareIds
                        AthleteGameCard(
                            athlete = athlete,
                            isDrafted = isDrafted,
                            isCompareMode = uiState.compareModeEnabled,
                            isSelectedForCompare = isSelectedForCompare,
                            onCardClick = { onAthleteClick(athlete) },
                            onActionClick = {
                                if (uiState.compareModeEnabled) {
                                    onSelectForCompare(athlete.id)
                                } else {
                                    onToggleSquadAthlete(athlete)
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size < columns) {
                        repeat(columns - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SquadSlotChip(
    athlete: Athlete?,
    isLocked: Boolean,
    onClick: () -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = if (athlete != null) NavyElevated else NavyVoid.copy(alpha = 0.6f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            1.dp,
            if (athlete != null) ElectricOrange.copy(alpha = 0.65f) else SlateBorder
        ),
        modifier = modifier
            .height(78.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(enabled = athlete != null, onClick = onClick)
    ) {
        if (athlete == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "+",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TextSecondary
                    )
                    Text(
                        text = "OPEN",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                        fontSize = 8.sp
                    )
                }
            }
        } else {
            Box(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box {
                        Image(
                            painter = painterResource(id = athlete.portraitResId),
                            contentDescription = athlete.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .border(1.dp, ChampGold, CircleShape)
                        )
                        NationalFlagBadge(
                            countryCode = athlete.countryCode,
                            width = 14.dp,
                            height = 10.dp,
                            modifier = Modifier.align(Alignment.BottomEnd)
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = athlete.name.substringAfterLast(" "),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontSize = 9.sp
                    )
                    Text(
                        text = athlete.position.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = NeonCyan,
                        fontSize = 8.sp
                    )
                }
                if (!isLocked) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(3.dp)
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(CrimsonAlert.copy(alpha = 0.85f))
                            .clickable(onClick = onRemove),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Close,
                            contentDescription = "Remove ${athlete.name}",
                            tint = Color.White,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }
            }
        }
    }
}
