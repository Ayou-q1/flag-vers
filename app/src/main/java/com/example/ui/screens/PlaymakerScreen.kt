package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.FlagverseSampleData
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ChampGold
import com.example.ui.theme.CrimsonAlert
import com.example.ui.theme.CrimsonContainer
import com.example.ui.theme.ElectricOrange
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldLive
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.NavyCard
import com.example.ui.theme.NavyElevated
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonCyanContainer
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.FlagverseUiState

@Composable
fun PlaymakerScreen(
    uiState: FlagverseUiState,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val questions = FlagverseSampleData.playmakerQuestions
    val currentQuestion = questions[uiState.currentQuestionIndex]
    val selectedOption = uiState.selectedQuizOptionIndex
    val isAnswered = selectedOption != null
    val isCorrect = selectedOption == currentQuestion.correctIndex

    val solvedCount = uiState.persisted.answeredQuestionIds.size
    val correctCount = uiState.persisted.correctQuestionIds.size
    val accuracy = if (solvedCount == 0) 0 else ((correctCount * 100f) / solvedCount).toInt()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionHeader(
                title = "Playmaker IQ Arena",
                subtitle = "Master official 5v5 Flag Football rules & tactics"
            )
        }

        // Progress Card
        item {
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, SlateBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        QuizStatCell("SOLVED", "$solvedCount/${questions.size}", NeonCyan)
                        QuizStatCell("CORRECT", "$correctCount", EmeraldLive)
                        QuizStatCell("ACCURACY", "$accuracy%", ChampGold)
                    }

                    // Question Stepper Dots
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        questions.forEachIndexed { idx, q ->
                            val isCurrent = idx == uiState.currentQuestionIndex
                            val qCorrect = q.id in uiState.persisted.correctQuestionIds
                            val qAnswered = q.id in uiState.persisted.answeredQuestionIds
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(34.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        when {
                                            isCurrent -> ElectricOrange
                                            qCorrect -> EmeraldLive.copy(alpha = 0.28f)
                                            qAnswered -> CrimsonAlert.copy(alpha = 0.25f)
                                            else -> NavyElevated
                                        }
                                    )
                                    .border(
                                        1.dp,
                                        if (isCurrent) Color.White.copy(alpha = 0.6f) else SlateBorder,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .clickable { onJumpToQuestion(idx) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = TextPrimary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Active Scenario & Question Card
        item {
            Surface(
                color = NavyCard,
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.4f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = NeonCyanContainer,
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Psychology,
                                    contentDescription = null,
                                    tint = NeonCyan,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = "${currentQuestion.category.label.uppercase()} • ${currentQuestion.difficulty}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NeonCyan
                                )
                            }
                        }

                        Surface(
                            color = ChampGold.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "+${currentQuestion.xpReward} XP",
                                style = MaterialTheme.typography.labelMedium,
                                color = ChampGold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    // Situation box
                    Surface(
                        color = NavyElevated.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, SlateBorder)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "GAME SITUATION",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricOrange
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = currentQuestion.situationContext,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }

                    Text(
                        text = currentQuestion.question,
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )

                    // Options
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        currentQuestion.options.forEachIndexed { index, optionText ->
                            val isChosen = selectedOption == index
                            val isRightOption = index == currentQuestion.correctIndex

                            val bgColor = when {
                                !isAnswered -> NavyElevated.copy(alpha = 0.65f)
                                isRightOption -> EmeraldContainer
                                isChosen && !isRightOption -> CrimsonContainer
                                else -> NavyElevated.copy(alpha = 0.35f)
                            }
                            val borderColor = when {
                                !isAnswered -> SlateBorder
                                isRightOption -> EmeraldLive
                                isChosen && !isRightOption -> CrimsonAlert
                                else -> SlateBorder.copy(alpha = 0.5f)
                            }

                            Surface(
                                color = bgColor,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.2.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable(enabled = !isAnswered) { onSelectOption(index) }
                                    .testTag("quiz_option_$index")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(NavyCard)
                                            .border(1.dp, borderColor, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = ('A' + index).toString(),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = TextPrimary
                                        )
                                    }
                                    Text(
                                        text = optionText,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = TextPrimary,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isAnswered && isRightOption) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = EmeraldLive
                                        )
                                    } else if (isAnswered && isChosen && !isRightOption) {
                                        Icon(
                                            imageVector = Icons.Filled.Cancel,
                                            contentDescription = "Incorrect",
                                            tint = CrimsonAlert
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Explanation & Next Button
                    AnimatedVisibility(visible = isAnswered) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Surface(
                                color = if (isCorrect) EmeraldContainer else NavyElevated,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (isCorrect) EmeraldLive.copy(alpha = 0.6f) else ElectricOrange.copy(alpha = 0.6f)
                                )
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = if (isCorrect) {
                                            "TACTICAL EXECUTION PERFECT!"
                                        } else {
                                            "COACH'S BREAKDOWN"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isCorrect) EmeraldLive else ElectricOrange
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = currentQuestion.explanation,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextPrimary
                                    )
                                }
                            }

                            Button(
                                onClick = onNextQuestion,
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = ElectricOrange,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("quiz_next_button")
                            ) {
                                Text(
                                    text = "NEXT CHALLENGE",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Spacer(Modifier.width(6.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuizStatCell(label: String, value: String, accent: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontFamily = JetBrainsMonoFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = accent
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary
        )
    }
}
