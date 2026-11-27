package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Verified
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Athlete
import com.example.ui.theme.ChampGold
import com.example.ui.theme.ElectricOrange
import com.example.ui.theme.ElectricOrangeBright
import com.example.ui.theme.ElectricOrangeContainer
import com.example.ui.theme.EmeraldLive
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyElevated
import com.example.ui.theme.NavyVoid
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonCyanContainer
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun NationalFlagBadge(
    countryCode: String,
    modifier: Modifier = Modifier,
    width: Dp = 26.dp,
    height: Dp = 18.dp
) {
    Box(
        modifier = modifier
            .size(width = width, height = height)
            .clip(RoundedCornerShape(4.dp))
            .border(1.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(4.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            when (countryCode.uppercase()) {
                "USA" -> {
                    val stripeH = h / 7f
                    for (i in 0 until 7) {
                        drawRect(
                            color = if (i % 2 == 0) Color(0xFFD92638) else Color.White,
                            topLeft = Offset(0f, i * stripeH),
                            size = Size(w, stripeH + 1f)
                        )
                    }
                    drawRect(
                        color = Color(0xFF1A3A7A),
                        topLeft = Offset.Zero,
                        size = Size(w * 0.45f, h * 0.56f)
                    )
                }
                "MEX" -> {
                    drawRect(Color(0xFF006847), Offset.Zero, Size(w / 3f, h))
                    drawRect(Color.White, Offset(w / 3f, 0f), Size(w / 3f, h))
                    drawRect(Color(0xFFCE1126), Offset(2f * w / 3f, 0f), Size(w / 3f + 1f, h))
                    drawCircle(Color(0xFF8C6239), radius = h * 0.16f, center = Offset(w / 2f, h / 2f))
                }
                "JPN" -> {
                    drawRect(Color.White, Offset.Zero, Size(w, h))
                    drawCircle(Color(0xFFBC002D), radius = h * 0.28f, center = Offset(w / 2f, h / 2f))
                }
                "AUT" -> {
                    drawRect(Color(0xFFED2939), Offset.Zero, Size(w, h / 3f))
                    drawRect(Color.White, Offset(0f, h / 3f), Size(w, h / 3f))
                    drawRect(Color(0xFFED2939), Offset(0f, 2f * h / 3f), Size(w, h / 3f + 1f))
                }
                "GER" -> {
                    drawRect(Color(0xFF111111), Offset.Zero, Size(w, h / 3f))
                    drawRect(Color(0xFFDD0000), Offset(0f, h / 3f), Size(w, h / 3f))
                    drawRect(Color(0xFFFFCE00), Offset(0f, 2f * h / 3f), Size(w, h / 3f + 1f))
                }
                "FRA" -> {
                    drawRect(Color(0xFF0055A4), Offset.Zero, Size(w / 3f, h))
                    drawRect(Color.White, Offset(w / 3f, 0f), Size(w / 3f, h))
                    drawRect(Color(0xFFEF4135), Offset(2f * w / 3f, 0f), Size(w / 3f + 1f, h))
                }
                "GBR" -> {
                    drawRect(Color(0xFF012169), Offset.Zero, Size(w, h))
                    drawLine(Color.White, Offset.Zero, Offset(w, h), strokeWidth = h * 0.22f)
                    drawLine(Color.White, Offset(w, 0f), Offset(0f, h), strokeWidth = h * 0.22f)
                    drawLine(Color(0xFFC8102E), Offset.Zero, Offset(w, h), strokeWidth = h * 0.10f)
                    drawLine(Color(0xFFC8102E), Offset(w, 0f), Offset(0f, h), strokeWidth = h * 0.10f)
                    drawRect(Color.White, Offset(w * 0.4f, 0f), Size(w * 0.2f, h))
                    drawRect(Color.White, Offset(0f, h * 0.36f), Size(w, h * 0.28f))
                    drawRect(Color(0xFFC8102E), Offset(w * 0.44f, 0f), Size(w * 0.12f, h))
                    drawRect(Color(0xFFC8102E), Offset(0f, h * 0.42f), Size(w, h * 0.16f))
                }
                "CAN" -> {
                    drawRect(Color(0xFFFF0000), Offset.Zero, Size(w * 0.26f, h))
                    drawRect(Color.White, Offset(w * 0.26f, 0f), Size(w * 0.48f, h))
                    drawRect(Color(0xFFFF0000), Offset(w * 0.74f, 0f), Size(w * 0.26f + 1f, h))
                    drawCircle(Color(0xFFFF0000), radius = h * 0.20f, center = Offset(w / 2f, h / 2f))
                }
                else -> {
                    drawRect(NeonCyan, Offset.Zero, Size(w, h))
                }
            }
        }
    }
}

@Composable
fun FlagverseTopBar(
    level: Int,
    xp: Int,
    streakDays: Int,
    onRankClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = NavyVoid.copy(alpha = 0.94f),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(ElectricOrange, Color(0xFFFF8C42))
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Bolt,
                            contentDescription = "FLAGVERSE logo",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "FLAG",
                                style = MaterialTheme.typography.headlineMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "VERSE",
                                style = MaterialTheme.typography.headlineMedium,
                                color = ElectricOrange
                            )
                        }
                        Text(
                            text = "INTERACTIVE DEMO PLATFORM",
                            style = MaterialTheme.typography.labelSmall,
                            color = NeonCyan,
                            fontSize = 9.sp
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = ElectricOrangeContainer,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, ElectricOrange.copy(alpha = 0.45f)),
                        modifier = Modifier
                            .clickable(onClick = onRankClick)
                            .testTag("topbar_streak_pill")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = "Streak",
                                tint = ElectricOrange,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "${streakDays}D",
                                style = MaterialTheme.typography.labelMedium,
                                color = TextPrimary
                            )
                        }
                    }

                    Surface(
                        color = NavyElevated,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.45f)),
                        modifier = Modifier
                            .clickable(onClick = onRankClick)
                            .testTag("topbar_xp_pill")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(
                                text = "LVL $level",
                                style = MaterialTheme.typography.labelMedium,
                                color = NeonCyan
                            )
                            Text(
                                text = "•",
                                color = TextSecondary,
                                fontSize = 10.sp
                            )
                            Text(
                                text = "$xp XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = ChampGold
                            )
                        }
                    }
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(SlateBorder.copy(alpha = 0.6f))
            )
        }
    }
}

@Composable
fun AthleteGameCard(
    athlete: Athlete,
    isDrafted: Boolean,
    isCompareMode: Boolean,
    isSelectedForCompare: Boolean,
    onCardClick: () -> Unit,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = when {
        isSelectedForCompare -> NeonCyan
        isDrafted -> ElectricOrange
        else -> SlateBorder
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = NavyCard,
        border = BorderStroke(if (isDrafted || isSelectedForCompare) 1.5.dp else 1.dp, borderColor),
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onCardClick)
            .testTag("athlete_card_${athlete.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(168.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                NavyElevated,
                                NavyCard
                            )
                        )
                    )
            ) {
                Image(
                    painter = painterResource(id = athlete.portraitResId),
                    contentDescription = "${athlete.name} demo athlete portrait",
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
                                    Color.Transparent,
                                    NavyCard.copy(alpha = 0.96f)
                                )
                            )
                        )
                )

                // Top-left FUT Rating + Position
                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(NavyVoid.copy(alpha = 0.82f))
                        .border(1.dp, ChampGold.copy(alpha = 0.55f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = athlete.overallRating.toString(),
                        style = MaterialTheme.typography.headlineMedium,
                        color = ChampGold,
                        lineHeight = 20.sp
                    )
                    Text(
                        text = athlete.position.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = NeonCyan,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Top-right Flag + Jersey + Demo Badge
                Column(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(NavyVoid.copy(alpha = 0.78f))
                            .padding(horizontal = 6.dp, vertical = 4.dp)
                    ) {
                        NationalFlagBadge(
                            countryCode = athlete.countryCode,
                            width = 22.dp,
                            height = 15.dp
                        )
                        Text(
                            text = "#${athlete.jerseyNumber}",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextPrimary
                        )
                    }
                    Surface(
                        color = NavyVoid.copy(alpha = 0.78f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "DEMO",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary,
                            fontSize = 8.sp,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                        )
                    }
                }

                // Bottom-left Name & Country over scrim
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = athlete.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${athlete.countryCode} • ${athlete.position.fullName}",
                        style = MaterialTheme.typography.labelSmall,
                        color = NeonCyan,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Stat strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NavyVoid.copy(alpha = 0.4f))
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MiniStatColumn(athlete.stats.primaryStatLabel, athlete.stats.primaryStatValue)
                MiniStatColumn(athlete.stats.secondaryStatLabel, athlete.stats.secondaryStatValue)
                MiniStatColumn("AVG PTS", String.format("%.1f", athlete.stats.avgFantasyPoints))
            }

            // Bottom Action Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "VALUE",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                        fontSize = 9.sp
                    )
                    Text(
                        text = "$${String.format("%.1f", athlete.fantasyCost)}M",
                        fontFamily = JetBrainsMonoFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = ChampGold
                    )
                }

                Button(
                    onClick = onActionClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = when {
                            isCompareMode && isSelectedForCompare -> NeonCyan
                            isCompareMode -> NavyElevated
                            isDrafted -> EmeraldLive.copy(alpha = 0.22f)
                            else -> ElectricOrange
                        },
                        contentColor = when {
                            isCompareMode && isSelectedForCompare -> NavyVoid
                            isDrafted && !isCompareMode -> EmeraldLive
                            else -> Color.White
                        }
                    ),
                    border = if (isDrafted && !isCompareMode) {
                        BorderStroke(1.dp, EmeraldLive)
                    } else null,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        horizontal = 12.dp,
                        vertical = 8.dp
                    ),
                    modifier = Modifier
                        .height(40.dp)
                        .testTag("athlete_action_${athlete.id}")
                ) {
                    Icon(
                        imageVector = when {
                            isCompareMode -> Icons.Filled.CompareArrows
                            isDrafted -> Icons.Filled.Check
                            else -> Icons.Filled.Add
                        },
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = when {
                            isCompareMode && isSelectedForCompare -> "SELECTED"
                            isCompareMode -> "COMPARE"
                            isDrafted -> "DRAFTED"
                            else -> "DRAFT"
                        },
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun MiniStatColumn(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary,
            fontSize = 9.sp
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            color = TextPrimary,
            fontSize = 12.sp
        )
    }
}

@Composable
fun AnimatedAttributeBar(
    label: String,
    value: Int,
    accentColor: Color = NeonCyan,
    modifier: Modifier = Modifier
) {
    val progress by animateFloatAsState(
        targetValue = (value / 100f).coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 600),
        label = "attr_bar_$label"
    )
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
            Text(
                text = "$value / 99",
                style = MaterialTheme.typography.labelMedium,
                color = accentColor
            )
        }
        Spacer(Modifier.height(5.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50))
                .background(NavyElevated)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .height(8.dp)
                    .clip(RoundedCornerShape(50))
                    .background(
                        Brush.horizontalGradient(
                            listOf(accentColor.copy(alpha = 0.7f), accentColor)
                        )
                    )
            )
        }
    }
}

@Composable
fun DemoDataBadge(
    text: String = "ILLUSTRATIVE DEMO DATA",
    modifier: Modifier = Modifier
) {
    Surface(
        color = NeonCyanContainer.copy(alpha = 0.85f),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.35f)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Verified,
                contentDescription = null,
                tint = NeonCyan,
                modifier = Modifier.size(13.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = NeonCyan,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title.uppercase(),
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }
        if (actionLabel != null && onActionClick != null) {
            Surface(
                color = NavyElevated,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, SlateBorder),
                modifier = Modifier.clickable(onClick = onActionClick)
            ) {
                Text(
                    text = actionLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = ElectricOrangeBright,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                )
            }
        }
    }
}
