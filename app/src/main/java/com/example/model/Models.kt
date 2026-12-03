package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Agriculture
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.HomeWork
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Work
import androidx.compose.ui.graphics.vector.ImageVector

enum class ServiceCategory(
    val label: String,
    val shortLabel: String,
    val icon: ImageVector,
    val description: String
) {
    MARKETPLACE(
        label = "Marketplace",
        shortLabel = "Market",
        icon = Icons.Rounded.Storefront,
        description = "Local goods & electronics"
    ),
    DELIVERY(
        label = "Delivery",
        shortLabel = "Delivery",
        icon = Icons.Rounded.LocalShipping,
        description = "Fast moto & parcel couriers"
    ),
    TRANSPORT(
        label = "Transport",
        shortLabel = "Transport",
        icon = Icons.Rounded.DirectionsCar,
        description = "Moto-taxi & Beni/Goma lines"
    ),
    SERVICES(
        label = "Services",
        shortLabel = "Services",
        icon = Icons.Rounded.Build,
        description = "Technicians, health & repairs"
    ),
    JOBS(
        label = "Jobs",
        shortLabel = "Jobs",
        icon = Icons.Rounded.Work,
        description = "Local hiring & freelance"
    ),
    HOUSING(
        label = "Housing",
        shortLabel = "Housing",
        icon = Icons.Rounded.HomeWork,
        description = "Apartments, studios & plots"
    ),
    AGRICULTURE(
        label = "Agriculture",
        shortLabel = "Agro",
        icon = Icons.Rounded.Agriculture,
        description = "Kivu coffee, produce & tools"
    )
}

data class Offering(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val category: ServiceCategory,
    val priceUsd: Double,
    val priceCdf: Long,
    val priceUnit: String = "",
    val quartier: String,
    val sellerId: String,
    val sellerName: String,
    val sellerVerified: Boolean = true,
    val rating: Double = 4.8,
    @DrawableRes val imageRes: Int? = null,
    val badgeText: String? = null,
    val specs: List<Pair<String, String>> = emptyList()
)

data class LocalPromotion(
    val id: String,
    val title: String,
    val subtitle: String,
    val badge: String,
    val targetOfferingId: String,
    @DrawableRes val imageRes: Int
)

enum class ActivityType {
    DELIVERY,
    MESSAGE,
    FAVORITE,
    ORDER
}

data class RecentActivityItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val timeAgo: String,
    val type: ActivityType,
    val targetOfferingId: String? = null,
    val targetChatId: String? = null
)

data class ChatMessage(
    val id: String,
    val senderName: String,
    val text: String,
    val time: String,
    val isFromMe: Boolean,
    val isRead: Boolean = true
)

data class ChatThread(
    val id: String,
    val title: String,
    val subtitle: String,
    val isGroup: Boolean,
    val memberCount: Int = 0,
    val isOnline: Boolean = false,
    val avatarInitials: String,
    val avatarColorTone: Int = 0,
    val lastMessage: String,
    val timestamp: String,
    val unreadCount: Int = 0,
    val isMuted: Boolean = false,
    val linkedOfferingId: String? = null,
    val messages: List<ChatMessage>
)

enum class ChatFilter(val label: String) {
    ALL("All"),
    UNREAD("Unread"),
    GROUPS("Groups"),
    PRIVATE("Private")
}

enum class OrderStatus(val label: String) {
    CONFIRMED("Confirmed"),
    IN_TRANSIT("In Transit"),
    COMPLETED("Completed")
}

data class LocalOrder(
    val id: String,
    val title: String,
    val sellerName: String,
    val quartier: String,
    val totalUsd: Double,
    val totalCdf: Long,
    val status: OrderStatus,
    val dateLabel: String,
    val offeringId: String
)

enum class CurrencyDisplay(val label: String) {
    BOTH("USD + FC"),
    USD("USD ($)"),
    CDF("CDF (FC)")
}

data class UserProfile(
    val name: String = "Kasereka Mumbere",
    val handle: String = "@kasereka_bbo",
    val phone: String = "+243 998 412 730",
    val quartier: String = "Kimemi",
    val bio: String = "Trader & community builder in Butembo • Coffee & solar tech enthusiast",
    val isVerified: Boolean = true
)
