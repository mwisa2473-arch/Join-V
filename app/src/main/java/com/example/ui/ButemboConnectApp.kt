package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.ConversationScreen
import com.example.ui.screens.DiscussionsScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OfferingScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.theme.DarkCard
import com.example.ui.theme.ElectricTurquoise
import com.example.ui.theme.ObsidianLow
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TurquoiseContainer

object ButemboRoutes {
    const val ROUTE_HOME = "home"
    const val ROUTE_DISCUSSIONS = "discussions"
    const val ROUTE_EXPLORE = "explore"
    const val ROUTE_PROFILE = "profile"
    const val ROUTE_CONVERSATION = "conversation/{chatId}"
    const val ROUTE_OFFERING = "offering/{offeringId}"

    fun conversationRoute(chatId: String) = "conversation/$chatId"
    fun offeringRoute(offeringId: String) = "offering/$offeringId"
}

private enum class TopLevelTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(
        route = ButemboRoutes.ROUTE_HOME,
        label = "Home",
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    DISCUSSIONS(
        route = ButemboRoutes.ROUTE_DISCUSSIONS,
        label = "Discussions",
        selectedIcon = Icons.Rounded.ChatBubble,
        unselectedIcon = Icons.Outlined.ChatBubbleOutline
    ),
    EXPLORE(
        route = ButemboRoutes.ROUTE_EXPLORE,
        label = "Explore",
        selectedIcon = Icons.Rounded.Explore,
        unselectedIcon = Icons.Outlined.Explore
    ),
    PROFILE(
        route = ButemboRoutes.ROUTE_PROFILE,
        label = "Profile",
        selectedIcon = Icons.Rounded.Person,
        unselectedIcon = Icons.Outlined.Person
    )
}

@Composable
fun ButemboConnectApp(
    viewModel: ButemboViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val currentRoute = currentDestination?.route

    val showTopLevelNav = currentRoute in TopLevelTab.entries.map { it.route }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.statusMessage) {
        val message = uiState.statusMessage
        if (message != null) {
            snackbarHostState.showSnackbar(
                message = message,
                duration = SnackbarDuration.Short
            )
            viewModel.clearStatusMessage()
        }
    }

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openConversation(chatId: String) {
        viewModel.markChatAsRead(chatId)
        navController.navigate(ButemboRoutes.conversationRoute(chatId))
    }

    fun openOffering(offeringId: String) {
        navController.navigate(ButemboRoutes.offeringRoute(offeringId))
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = PureBlack,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = DarkCard,
                        contentColor = TextPrimary,
                        actionColor = ElectricTurquoise
                    )
                }
            },
            bottomBar = {
                if (showTopLevelNav && !useNavigationRail) {
                    NavigationBar(
                        containerColor = ObsidianLow,
                        contentColor = TextPrimary,
                        tonalElevation = 0.dp,
                        modifier = Modifier.testTag("bottom_navigation_bar")
                    ) {
                        TopLevelTab.entries.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                modifier = Modifier.testTag("nav_tab_${tab.route}"),
                                icon = {
                                    TabIconWithBadge(
                                        tab = tab,
                                        selected = selected,
                                        unreadCount = uiState.totalUnreadMessages
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = ElectricTurquoise,
                                    selectedTextColor = ElectricTurquoise,
                                    indicatorColor = TurquoiseContainer,
                                    unselectedIconColor = TextMuted,
                                    unselectedTextColor = TextMuted
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = innerPadding.calculateBottomPadding())
            ) {
                if (showTopLevelNav && useNavigationRail) {
                    NavigationRail(
                        containerColor = ObsidianLow,
                        contentColor = TextPrimary,
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.statusBars)
                            .testTag("navigation_rail")
                    ) {
                        TopLevelTab.entries.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                modifier = Modifier.testTag("nav_rail_${tab.route}"),
                                icon = {
                                    TabIconWithBadge(
                                        tab = tab,
                                        selected = selected,
                                        unreadCount = uiState.totalUnreadMessages
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ElectricTurquoise,
                                    selectedTextColor = ElectricTurquoise,
                                    indicatorColor = TurquoiseContainer,
                                    unselectedIconColor = TextMuted,
                                    unselectedTextColor = TextMuted
                                )
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    NavHost(
                        navController = navController,
                        startDestination = ButemboRoutes.ROUTE_HOME
                    ) {
                        composable(ButemboRoutes.ROUTE_HOME) {
                            HomeScreen(
                                uiState = uiState,
                                onSearchQueryChange = viewModel::updateHomeSearch,
                                onSearchSubmit = { query ->
                                    viewModel.prepareExploreNavigation(category = null, query = query)
                                    navigateToTab(ButemboRoutes.ROUTE_EXPLORE)
                                },
                                onServiceShortcutClick = { category ->
                                    viewModel.prepareExploreNavigation(category = category, query = "")
                                    navigateToTab(ButemboRoutes.ROUTE_EXPLORE)
                                },
                                onOpenOffering = ::openOffering,
                                onOpenChat = ::openConversation,
                                onOpenDiscussions = { navigateToTab(ButemboRoutes.ROUTE_DISCUSSIONS) },
                                onOpenProfile = { navigateToTab(ButemboRoutes.ROUTE_PROFILE) },
                                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                            )
                        }

                        composable(ButemboRoutes.ROUTE_DISCUSSIONS) {
                            DiscussionsScreen(
                                uiState = uiState,
                                onSearchQueryChange = viewModel::updateChatSearch,
                                onSelectFilter = viewModel::selectChatFilter,
                                onOpenChat = ::openConversation,
                                onStartChatWithOffering = { offering ->
                                    val chatId = viewModel.openOrCreateChatForOffering(offering)
                                    openConversation(chatId)
                                },
                                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                            )
                        }

                        composable(ButemboRoutes.ROUTE_EXPLORE) {
                            ExploreScreen(
                                uiState = uiState,
                                onSearchQueryChange = viewModel::updateExploreSearch,
                                onSelectCategory = viewModel::selectCategory,
                                onSelectQuartier = viewModel::selectQuartierFilter,
                                onOpenOffering = ::openOffering,
                                onToggleFavorite = viewModel::toggleFavorite,
                                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                            )
                        }

                        composable(ButemboRoutes.ROUTE_PROFILE) {
                            ProfileScreen(
                                uiState = uiState,
                                onOpenOffering = ::openOffering,
                                onToggleFavorite = viewModel::toggleFavorite,
                                onOpenDiscussions = { navigateToTab(ButemboRoutes.ROUTE_DISCUSSIONS) },
                                onToggleNotifications = viewModel::setNotificationsEnabled,
                                onToggleCompactChat = viewModel::setCompactChatMode,
                                onSelectQuartier = viewModel::setUserQuartier,
                                onSelectCurrency = viewModel::setCurrencyDisplay,
                                modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                            )
                        }

                        composable(
                            route = ButemboRoutes.ROUTE_CONVERSATION,
                            arguments = listOf(navArgument("chatId") { type = NavType.StringType })
                        ) { entry ->
                            val chatId = entry.arguments?.getString("chatId").orEmpty()
                            val chat = uiState.chats.find { it.id == chatId }
                            ConversationScreen(
                                chat = chat,
                                onBack = { navController.popBackStack() },
                                onSendMessage = { text -> viewModel.sendMessage(chatId, text) },
                                onToggleMute = { viewModel.toggleMuteChat(chatId) },
                                onOpenLinkedOffering = ::openOffering
                            )
                        }

                        composable(
                            route = ButemboRoutes.ROUTE_OFFERING,
                            arguments = listOf(navArgument("offeringId") { type = NavType.StringType })
                        ) { entry ->
                            val offeringId = entry.arguments?.getString("offeringId").orEmpty()
                            val offering = uiState.offerings.find { it.id == offeringId }
                            OfferingScreen(
                                offering = offering,
                                isFavorite = offeringId in uiState.favoriteIds,
                                currencyDisplay = uiState.currencyDisplay,
                                onBack = { navController.popBackStack() },
                                onToggleFavorite = { viewModel.toggleFavorite(offeringId) },
                                onMessageSeller = { target ->
                                    val chatId = viewModel.openOrCreateChatForOffering(target)
                                    openConversation(chatId)
                                },
                                onPlaceOrder = viewModel::placeOrder
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TabIconWithBadge(
    tab: TopLevelTab,
    selected: Boolean,
    unreadCount: Int
) {
    val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
    if (tab == TopLevelTab.DISCUSSIONS && unreadCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = ElectricTurquoise,
                    contentColor = PureBlack
                ) {
                    Text(
                        text = if (unreadCount > 99) "99+" else unreadCount.toString(),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        ) {
            Icon(imageVector = icon, contentDescription = tab.label)
        }
    } else {
        Icon(imageVector = icon, contentDescription = tab.label)
    }
}
