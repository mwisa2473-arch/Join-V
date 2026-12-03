package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ActivityType
import com.example.model.LocalPromotion
import com.example.model.RecentActivityItem
import com.example.model.ServiceCategory
import com.example.ui.ButemboUiState
import com.example.ui.components.ButemboSearchBar
import com.example.ui.theme.BorderHairline
import com.example.ui.theme.CoralRed
import com.example.ui.theme.DarkCard
import com.example.ui.theme.DarkElevated
import com.example.ui.theme.ElectricTurquoise
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.OnlineGreen
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TurquoiseContainer
import com.example.ui.theme.WarmAmber

@Composable
fun HomeScreen(
    uiState: ButemboUiState,
    onSearchQueryChange: (String) -> Unit,
    onSearchSubmit: (String) -> Unit,
    onServiceShortcutClick: (ServiceCategory?) -> Unit,
    onOpenOffering: (String) -> Unit,
    onOpenChat: (String) -> Unit,
    onOpenDiscussions: () -> Unit,
    onOpenProfile: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PureBlack)
            .testTag("home_screen"),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Welcome Header
        item {
            WelcomeHeader(
                userName = uiState.userProfile.name.substringBefore(" "),
                quartier = uiState.userProfile.quartier,
                unreadCount = uiState.totalUnreadMessages,
                onAvatarClick = onOpenProfile,
                onNotificationClick = onOpenDiscussions,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // 2. Search Bar
        item {
            ButemboSearchBar(
                query = uiState.homeSearchQuery,
                onQueryChange = onSearchQueryChange,
                placeholder = "Search Butembo market, moto, jobs, housing...",
                testTag = "home_search_input",
                onSearchAction = { onSearchSubmit(uiState.homeSearchQuery) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // 3. Service Shortcuts Grid (7 services + All Offers = clean 4x2 grid)
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Butembo Services",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                    Text(
                        text = "Explore all",
                        style = MaterialTheme.typography.labelLarge,
                        color = ElectricTurquoise,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onServiceShortcutClick(null) }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .testTag("home_explore_all_btn")
                    )
                }

                ServiceShortcutsGrid(
                    onCategoryClick = onServiceShortcutClick
                )
            }
        }

        // 4. Local Promotions
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Local Promotions",
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.promotions, key = { it.id }) { promo ->
                        PromotionCard(
                            promotion = promo,
                            onClick = { onOpenOffering(promo.targetOfferingId) }
                        )
                    }
                }
            }
        }

        // 5. Recent Activity
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Recent Activity",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                    Text(
                        text = "${uiState.recentActivities.size} updates",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                }

                uiState.recentActivities.forEach { activity ->
                    RecentActivityCard(
                        item = activity,
                        onClick = {
                            when {
                                activity.targetChatId != null -> onOpenChat(activity.targetChatId)
                                activity.targetOfferingId != null -> onOpenOffering(activity.targetOfferingId)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun WelcomeHeader(
    userName: String,
    quartier: String,
    unreadCount: Int,
    onAvatarClick: () -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onAvatarClick)
                    .testTag("home_avatar_btn")
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_avatar_user),
                    contentDescription = "User profile",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "Mbote, $userName",
                    style = MaterialTheme.typography.headlineSmall,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(OnlineGreen)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = ElectricTurquoise,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = "Butembo • $quartier",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }

        Surface(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .clickable(onClick = onNotificationClick)
                .testTag("home_notifications_btn"),
            shape = CircleShape,
            color = DarkCard,
            border = BorderStroke(1.dp, BorderHairline)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.Notifications,
                    contentDescription = "Unread discussions",
                    tint = TextPrimary,
                    modifier = Modifier.size(22.dp)
                )
                if (unreadCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(ElectricTurquoise)
                    )
                }
            }
        }
    }
}

private data class ShortcutItem(
    val label: String,
    val icon: ImageVector,
    val category: ServiceCategory?
)

@Composable
private fun ServiceShortcutsGrid(
    onCategoryClick: (ServiceCategory?) -> Unit
) {
    val shortcuts = ServiceCategory.entries.map {
        ShortcutItem(it.shortLabel, it.icon, it)
    } + ShortcutItem("All", Icons.Rounded.Apps, null)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        shortcuts.chunked(4).forEach { rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowItems.forEach { item ->
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onCategoryClick(item.category) }
                            .testTag("shortcut_${item.label.lowercase()}"),
                        shape = RoundedCornerShape(18.dp),
                        color = DarkCard,
                        border = BorderStroke(1.dp, BorderHairline)
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 14.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(TurquoiseContainer.copy(alpha = 0.65f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.label,
                                    tint = ElectricTurquoise,
                                    modifier = Modifier.size(21.dp)
                                )
                            }
                            Text(
                                text = item.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PromotionCard(
    promotion: LocalPromotion,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(304.dp)
            .height(164.dp)
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag("promo_card_${promotion.id}"),
        shape = RoundedCornerShape(22.dp),
        color = DarkCard,
        border = BorderStroke(1.dp, ElectricTurquoise.copy(alpha = 0.35f))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = promotion.imageRes),
                contentDescription = promotion.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                PureBlack.copy(alpha = 0.92f),
                                PureBlack.copy(alpha = 0.68f),
                                Color.Transparent
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = ElectricTurquoise
                ) {
                    Text(
                        text = promotion.badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = PureBlack,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = promotion.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = promotion.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 2.dp)
                    ) {
                        Text(
                            text = "View offer",
                            style = MaterialTheme.typography.labelMedium,
                            color = ElectricTurquoise,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = ElectricTurquoise,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RecentActivityCard(
    item: RecentActivityItem,
    onClick: () -> Unit
) {
    val (icon, tint) = when (item.type) {
        ActivityType.DELIVERY -> Icons.Rounded.LocalShipping to ElectricTurquoise
        ActivityType.MESSAGE -> Icons.Rounded.ChatBubble to EmeraldAccent
        ActivityType.FAVORITE -> Icons.Rounded.Favorite to CoralRed
        ActivityType.ORDER -> Icons.Rounded.ShoppingBag to WarmAmber
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("activity_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        color = DarkCard,
        border = BorderStroke(1.dp, BorderHairline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(DarkElevated),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = item.timeAgo,
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
        }
    }
}
