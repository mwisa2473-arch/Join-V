package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CurrencyExchange
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ButemboSeedData
import com.example.model.CurrencyDisplay
import com.example.model.OrderStatus
import com.example.ui.ButemboUiState
import com.example.ui.ButemboViewModel
import com.example.ui.theme.BorderHairline
import com.example.ui.theme.CoralRed
import com.example.ui.theme.DarkCard
import com.example.ui.theme.DarkElevated
import com.example.ui.theme.ElectricTurquoise
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TurquoiseContainer
import com.example.ui.theme.WarmAmber

private enum class ProfileSheetType {
    FAVORITES,
    ORDERS,
    QUARTIER,
    CURRENCY,
    HELP
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    uiState: ButemboUiState,
    onOpenOffering: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onOpenDiscussions: () -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
    onToggleCompactChat: (Boolean) -> Unit,
    onSelectQuartier: (String) -> Unit,
    onSelectCurrency: (CurrencyDisplay) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeSheet by remember { mutableStateOf<ProfileSheetType?>(null) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PureBlack)
            .testTag("profile_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // 1. User Profile Header Card
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = DarkCard,
                border = BorderStroke(1.dp, BorderHairline)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.img_avatar_user),
                            contentDescription = "Profile photo",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(68.dp)
                                .clip(CircleShape)
                                .border(2.dp, ElectricTurquoise, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = uiState.userProfile.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                if (uiState.userProfile.isVerified) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.Rounded.Verified,
                                        contentDescription = "Verified Resident",
                                        tint = ElectricTurquoise,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${uiState.userProfile.handle} • ${uiState.userProfile.phone}",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = TurquoiseContainer.copy(alpha = 0.7f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.LocationOn,
                                        contentDescription = null,
                                        tint = ElectricTurquoise,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${uiState.userProfile.quartier}, Butembo",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ElectricTurquoise
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = uiState.userProfile.bio,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }

        // 2. Live Stat Cards (Favorites, Orders, Unread Chats)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ProfileStatCard(
                    label = "Favorites",
                    value = uiState.favoriteIds.size.toString(),
                    icon = Icons.Rounded.Favorite,
                    tint = CoralRed,
                    onClick = { activeSheet = ProfileSheetType.FAVORITES },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("profile_favorites_stat")
                )
                ProfileStatCard(
                    label = "Orders",
                    value = uiState.orders.size.toString(),
                    icon = Icons.Rounded.ShoppingBag,
                    tint = ElectricTurquoise,
                    onClick = { activeSheet = ProfileSheetType.ORDERS },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("profile_orders_stat")
                )
                ProfileStatCard(
                    label = "Unread",
                    value = uiState.totalUnreadMessages.toString(),
                    icon = Icons.Rounded.Forum,
                    tint = EmeraldAccent,
                    onClick = onOpenDiscussions,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("profile_unread_stat")
                )
            }
        }

        // 3. Favorites & Orders Section
        item {
            ProfileSectionCard(title = "Favorites & Orders") {
                ProfileMenuRow(
                    icon = Icons.Rounded.Favorite,
                    iconTint = CoralRed,
                    title = "Saved Favorites",
                    subtitle = "${uiState.favoriteIds.size} saved items in Butembo",
                    badgeText = uiState.favoriteIds.size.toString(),
                    onClick = { activeSheet = ProfileSheetType.FAVORITES },
                    testTag = "profile_menu_favorites"
                )
                HorizontalDivider(color = BorderHairline, modifier = Modifier.padding(start = 54.dp))
                ProfileMenuRow(
                    icon = Icons.Rounded.ShoppingBag,
                    iconTint = ElectricTurquoise,
                    title = "Orders & Requests",
                    subtitle = "${uiState.orders.size} active and past orders",
                    badgeText = uiState.orders.size.toString(),
                    onClick = { activeSheet = ProfileSheetType.ORDERS },
                    testTag = "profile_menu_orders"
                )
            }
        }

        // 4. Account Information Section
        item {
            ProfileSectionCard(title = "Account Information") {
                ProfileMenuRow(
                    icon = Icons.Rounded.Phone,
                    iconTint = ElectricTurquoise,
                    title = "Phone Number",
                    subtitle = uiState.userProfile.phone,
                    onClick = { activeSheet = ProfileSheetType.HELP },
                    testTag = "profile_menu_phone"
                )
                HorizontalDivider(color = BorderHairline, modifier = Modifier.padding(start = 54.dp))
                ProfileMenuRow(
                    icon = Icons.Rounded.LocationOn,
                    iconTint = EmeraldAccent,
                    title = "Butembo Quartier",
                    subtitle = "${uiState.userProfile.quartier} • Tap to change",
                    onClick = { activeSheet = ProfileSheetType.QUARTIER },
                    testTag = "profile_menu_quartier"
                )
                HorizontalDivider(color = BorderHairline, modifier = Modifier.padding(start = 54.dp))
                ProfileMenuRow(
                    icon = Icons.Rounded.AccountCircle,
                    iconTint = WarmAmber,
                    title = "Verification Status",
                    subtitle = "Verified Local Account (ID & Phone)",
                    onClick = { activeSheet = ProfileSheetType.HELP },
                    testTag = "profile_menu_verification"
                )
            }
        }

        // 5. Settings Section
        item {
            ProfileSectionCard(title = "Settings") {
                ProfileSwitchRow(
                    icon = Icons.Rounded.Notifications,
                    title = "Push Notifications",
                    subtitle = "Chat alerts, delivery updates & promos",
                    checked = uiState.notificationsEnabled,
                    onCheckedChange = onToggleNotifications,
                    testTag = "profile_switch_notifications"
                )
                HorizontalDivider(color = BorderHairline, modifier = Modifier.padding(start = 54.dp))
                ProfileSwitchRow(
                    icon = Icons.Rounded.Forum,
                    title = "Compact Discussions",
                    subtitle = "Show more chats per screen",
                    checked = uiState.compactChatMode,
                    onCheckedChange = onToggleCompactChat,
                    testTag = "profile_switch_compact"
                )
                HorizontalDivider(color = BorderHairline, modifier = Modifier.padding(start = 54.dp))
                ProfileMenuRow(
                    icon = Icons.Rounded.CurrencyExchange,
                    iconTint = ElectricTurquoise,
                    title = "Currency Display",
                    subtitle = uiState.currencyDisplay.label,
                    onClick = { activeSheet = ProfileSheetType.CURRENCY },
                    testTag = "profile_menu_currency"
                )
            }
        }

        // 6. Help Section
        item {
            ProfileSectionCard(title = "Help & Support") {
                ProfileMenuRow(
                    icon = Icons.AutoMirrored.Rounded.HelpOutline,
                    iconTint = ElectricTurquoise,
                    title = "Butembo Connect Help Center",
                    subtitle = "Delivery zones, Mobile Money & safety tips",
                    onClick = { activeSheet = ProfileSheetType.HELP },
                    testTag = "profile_menu_help"
                )
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }

    // Interactive Modal Bottom Sheets
    if (activeSheet != null) {
        ModalBottomSheet(
            onDismissRequest = { activeSheet = null },
            containerColor = DarkCard,
            contentColor = TextPrimary
        ) {
            when (activeSheet) {
                ProfileSheetType.FAVORITES -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Saved Favorites (${uiState.favoriteIds.size})",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        if (uiState.favoriteOfferings.isEmpty()) {
                            Text(
                                text = "You have no saved favorites yet. Tap the heart icon on any offering in Explore to save it here.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                                modifier = Modifier.padding(vertical = 12.dp)
                            )
                        } else {
                            uiState.favoriteOfferings.forEach { offering ->
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable {
                                            activeSheet = null
                                            onOpenOffering(offering.id)
                                        },
                                    shape = RoundedCornerShape(14.dp),
                                    color = DarkElevated,
                                    border = BorderStroke(1.dp, BorderHairline)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = offering.category.icon,
                                            contentDescription = null,
                                            tint = ElectricTurquoise,
                                            modifier = Modifier.size(24.dp)
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = offering.title,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = TextPrimary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "${offering.quartier} • ${ButemboViewModel.formatShortPrice(offering, uiState.currencyDisplay)}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = ElectricTurquoise
                                            )
                                        }
                                        IconButton(
                                            onClick = { onToggleFavorite(offering.id) },
                                            modifier = Modifier.minimumInteractiveComponentSize()
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.DeleteOutline,
                                                contentDescription = "Remove favorite",
                                                tint = CoralRed
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }

                ProfileSheetType.ORDERS -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Orders & Requests (${uiState.orders.size})",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        uiState.orders.forEach { order ->
                            val statusColor = when (order.status) {
                                OrderStatus.CONFIRMED -> ElectricTurquoise
                                OrderStatus.IN_TRANSIT -> WarmAmber
                                OrderStatus.COMPLETED -> EmeraldAccent
                            }
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        activeSheet = null
                                        onOpenOffering(order.offeringId)
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = DarkElevated,
                                border = BorderStroke(1.dp, BorderHairline)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "#${order.id} • ${order.title}",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = TextPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "${order.sellerName} • ${order.dateLabel}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = TextSecondary
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = statusColor.copy(alpha = 0.16f)
                                    ) {
                                        Text(
                                            text = order.status.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = statusColor,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }

                ProfileSheetType.QUARTIER -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Select Your Butembo Quartier",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        ButemboSeedData.quartiers.forEach { q ->
                            val selected = uiState.userProfile.quartier == q
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        onSelectQuartier(q)
                                        activeSheet = null
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = if (selected) TurquoiseContainer else DarkElevated,
                                border = BorderStroke(1.dp, if (selected) ElectricTurquoise else BorderHairline)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = q,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (selected) ElectricTurquoise else TextPrimary
                                    )
                                    if (selected) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "Selected",
                                            tint = ElectricTurquoise,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }

                ProfileSheetType.CURRENCY -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Preferred Currency Display",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        CurrencyDisplay.entries.forEach { option ->
                            val selected = uiState.currencyDisplay == option
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable {
                                        onSelectCurrency(option)
                                        activeSheet = null
                                    },
                                shape = RoundedCornerShape(14.dp),
                                color = if (selected) TurquoiseContainer else DarkElevated,
                                border = BorderStroke(1.dp, if (selected) ElectricTurquoise else BorderHairline)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = option.label,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (selected) ElectricTurquoise else TextPrimary
                                    )
                                    if (selected) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "Selected",
                                            tint = ElectricTurquoise,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }

                ProfileSheetType.HELP -> {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Butembo Connect Help & Safety",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        Text(
                            text = "• Meet at public pickup hubs such as Rond-Point VGH, Galerie Katwa, or Avenue du Commerce when buying in person.\n• Verify seller badges before sending Mobile Money (M-Pesa / Airtel Money).\n• Use Discussions to confirm moto delivery ETA and exact quartier landmarks.\n• Local support desk: support@butemboconnect.cd",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }

                null -> Unit
            }
        }
    }
}

@Composable
private fun ProfileStatCard(
    label: String,
    value: String,
    icon: ImageVector,
    tint: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = DarkCard,
        border = BorderStroke(1.dp, BorderHairline)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = tint,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun ProfileSectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = ElectricTurquoise,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = DarkCard,
            border = BorderStroke(1.dp, BorderHairline)
        ) {
            Column {
                content()
            }
        }
    }
}

@Composable
private fun ProfileMenuRow(
    icon: ImageVector,
    iconTint: androidx.compose.ui.graphics.Color,
    title: String,
    subtitle: String,
    badgeText: String? = null,
    onClick: () -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 13.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(DarkElevated),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (badgeText != null) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = TurquoiseContainer
            ) {
                Text(
                    text = badgeText,
                    style = MaterialTheme.typography.labelSmall,
                    color = ElectricTurquoise,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = TextMuted
        )
    }
}

@Composable
private fun ProfileSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 14.dp, vertical = 10.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(DarkElevated),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = ElectricTurquoise,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = PureBlack,
                checkedTrackColor = ElectricTurquoise,
                uncheckedThumbColor = TextSecondary,
                uncheckedTrackColor = DarkElevated,
                uncheckedBorderColor = BorderHairline
            )
        )
    }
}
