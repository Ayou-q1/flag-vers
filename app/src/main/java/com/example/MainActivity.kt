package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.SportsFootball
import androidx.compose.material.icons.filled.Stadium
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Hub
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.SportsFootball
import androidx.compose.material.icons.outlined.Stadium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.components.AthleteProfileSheet
import com.example.ui.components.FlagverseTopBar
import com.example.ui.components.MatchDetailSheet
import com.example.ui.components.PlayerCompareSheet
import com.example.ui.screens.FantasyArenaScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.HubScreen
import com.example.ui.screens.MatchCenterScreen
import com.example.ui.screens.PlaymakerScreen
import com.example.ui.theme.ElectricOrange
import com.example.ui.theme.FlagverseTheme
import com.example.ui.theme.NavyElevated
import com.example.ui.theme.NavySurface
import com.example.ui.theme.NavyVoid
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.FlagverseViewModel
import com.example.viewmodel.HubSubTab

const val ROUTE_HOME = "home"
const val ROUTE_ARENA = "arena"
const val ROUTE_MATCHES = "matches"
const val ROUTE_PLAYMAKER = "playmaker"
const val ROUTE_HUB = "hub"

private data class NavDestinationItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val flagverseDestinations = listOf(
    NavDestinationItem(ROUTE_HOME, "Universe", Icons.Filled.Home, Icons.Outlined.Home),
    NavDestinationItem(ROUTE_ARENA, "Arena", Icons.Filled.SportsFootball, Icons.Outlined.SportsFootball),
    NavDestinationItem(ROUTE_MATCHES, "Matches", Icons.Filled.Stadium, Icons.Outlined.Stadium),
    NavDestinationItem(ROUTE_PLAYMAKER, "Playmaker", Icons.Filled.Psychology, Icons.Outlined.Psychology),
    NavDestinationItem(ROUTE_HUB, "Hub", Icons.Filled.Hub, Icons.Outlined.Hub)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            FlagverseTheme {
                FlagverseAppRoot()
            }
        }
    }
}

@Composable
fun FlagverseAppRoot(
    viewModel: FlagverseViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: ROUTE_HOME
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.feedbackBanner) {
        val message = uiState.feedbackBanner
        if (message != null) {
            snackbarHostState.showSnackbar(
                message = message,
                duration = SnackbarDuration.Short
            )
            viewModel.dismissFeedbackBanner()
        }
    }

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(NavyVoid)
    ) {
        val useNavRail = maxWidth >= 680.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavRail) {
                NavigationRail(
                    containerColor = NavySurface,
                    contentColor = TextPrimary,
                    modifier = Modifier
                        .fillMaxHeight()
                        .statusBarsPadding()
                        .navigationBarsPadding()
                ) {
                    flagverseDestinations.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateTopLevel(item.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = ElectricOrange,
                                selectedTextColor = ElectricOrange,
                                indicatorColor = ElectricOrange.copy(alpha = 0.16f),
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary
                            ),
                            modifier = Modifier.testTag("nav_${item.route}")
                        )
                    }
                }
            }

            Scaffold(
                containerColor = NavyVoid,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = {
                    SnackbarHost(hostState = snackbarHostState) { data ->
                        Snackbar(
                            snackbarData = data,
                            containerColor = NavyElevated,
                            contentColor = TextPrimary,
                            shape = RoundedCornerShape(14.dp)
                        )
                    }
                },
                topBar = {
                    FlagverseTopBar(
                        level = uiState.userLevel,
                        xp = uiState.persisted.xp,
                        streakDays = uiState.persisted.streakDays,
                        onRankClick = {
                            viewModel.setHubSubTab(HubSubTab.REWARDS)
                            navigateTopLevel(ROUTE_HUB)
                        },
                        modifier = Modifier.statusBarsPadding()
                    )
                },
                bottomBar = {
                    if (!useNavRail) {
                        NavigationBar(
                            containerColor = NavySurface,
                            tonalElevation = 0.dp
                        ) {
                            flagverseDestinations.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(item.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = item.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = ElectricOrange,
                                        selectedTextColor = ElectricOrange,
                                        indicatorColor = ElectricOrange.copy(alpha = 0.16f),
                                        unselectedIconColor = TextSecondary,
                                        unselectedTextColor = TextSecondary
                                    ),
                                    modifier = Modifier.testTag("nav_${item.route}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_HOME
                    ) {
                        composable(ROUTE_HOME) {
                            HomeScreen(
                                uiState = uiState,
                                onEnterArena = { navigateTopLevel(ROUTE_ARENA) },
                                onOpenMatches = { navigateTopLevel(ROUTE_MATCHES) },
                                onOpenPlaymaker = { navigateTopLevel(ROUTE_PLAYMAKER) },
                                onOpenHubTab = { tab ->
                                    viewModel.setHubSubTab(tab)
                                    navigateTopLevel(ROUTE_HUB)
                                },
                                onAthleteClick = viewModel::openAthleteProfile,
                                onDraftToggle = viewModel::toggleSquadAthlete,
                                onMatchClick = viewModel::openMatchDetail,
                                onClaimDailyBonus = viewModel::claimDailyBonus
                            )
                        }
                        composable(ROUTE_ARENA) {
                            FantasyArenaScreen(
                                uiState = uiState,
                                onSearchChange = viewModel::setSearchQuery,
                                onPositionFilter = viewModel::setPositionFilter,
                                onToggleSquadAthlete = viewModel::toggleSquadAthlete,
                                onAutoFill = viewModel::autoFillSquad,
                                onToggleLock = viewModel::toggleLockSquad,
                                onSimulateMatchweek = viewModel::simulateMatchweek,
                                onResetSquad = viewModel::resetSquad,
                                onToggleCompareMode = viewModel::toggleCompareMode,
                                onSelectForCompare = viewModel::toggleAthleteForCompare,
                                onAthleteClick = viewModel::openAthleteProfile
                            )
                        }
                        composable(ROUTE_MATCHES) {
                            MatchCenterScreen(
                                uiState = uiState,
                                onSelectFilter = viewModel::setMatchFilter,
                                onMatchClick = viewModel::openMatchDetail
                            )
                        }
                        composable(ROUTE_PLAYMAKER) {
                            PlaymakerScreen(
                                uiState = uiState,
                                onSelectOption = viewModel::selectQuizOption,
                                onNextQuestion = viewModel::nextQuizQuestion,
                                onJumpToQuestion = viewModel::jumpToQuizQuestion
                            )
                        }
                        composable(ROUTE_HUB) {
                            HubScreen(
                                uiState = uiState,
                                onSelectSubTab = viewModel::setHubSubTab,
                                onVoteInPoll = viewModel::voteInPoll,
                                onClaimDailyBonus = viewModel::claimDailyBonus
                            )
                        }
                    }
                }
            }
        }

        // Athlete Profile Bottom Sheet
        uiState.activeProfileAthlete?.let { athlete ->
            AthleteProfileSheet(
                athlete = athlete,
                isDrafted = athlete.id in uiState.persisted.selectedSquadIds,
                isSquadLocked = uiState.persisted.isSquadLocked,
                onDismiss = viewModel::closeAthleteProfile,
                onToggleSquad = { viewModel.toggleSquadAthlete(athlete) }
            )
        }

        // Player Comparison Sheet
        if (uiState.showCompareSheet && uiState.compareIds.size == 2) {
            val first = uiState.athletes.firstOrNull { it.id == uiState.compareIds[0] }
            val second = uiState.athletes.firstOrNull { it.id == uiState.compareIds[1] }
            if (first != null && second != null) {
                PlayerCompareSheet(
                    first = first,
                    second = second,
                    onDismiss = viewModel::closeCompareSheet
                )
            }
        }

        // Match Detail Sheet
        uiState.activeMatchDetail?.let { match ->
            MatchDetailSheet(
                match = match,
                onDismiss = viewModel::closeMatchDetail,
                onPerformerClick = { athleteId ->
                    val found = uiState.athletes.firstOrNull { it.id == athleteId }
                    if (found != null) {
                        viewModel.closeMatchDetail()
                        viewModel.openAthleteProfile(found)
                    }
                }
            )
        }
    }
}
