package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ButemboPreferences
import com.example.data.ButemboSeedData
import com.example.model.ActivityType
import com.example.model.ChatFilter
import com.example.model.ChatMessage
import com.example.model.ChatThread
import com.example.model.CurrencyDisplay
import com.example.model.LocalOrder
import com.example.model.LocalPromotion
import com.example.model.Offering
import com.example.model.OrderStatus
import com.example.model.RecentActivityItem
import com.example.model.ServiceCategory
import com.example.model.UserProfile
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ButemboUiState(
    val userProfile: UserProfile = UserProfile(),
    val offerings: List<Offering> = ButemboSeedData.offerings,
    val promotions: List<LocalPromotion> = ButemboSeedData.promotions,
    val recentActivities: List<RecentActivityItem> = ButemboSeedData.initialActivities,
    val chats: List<ChatThread> = ButemboSeedData.initialChats,
    val orders: List<LocalOrder> = ButemboSeedData.initialOrders,
    val favoriteIds: Set<String> = setOf("off_coffee", "off_solar"),
    val homeSearchQuery: String = "",
    val exploreSearchQuery: String = "",
    val selectedCategory: ServiceCategory? = null,
    val selectedQuartierFilter: String? = null,
    val chatSearchQuery: String = "",
    val selectedChatFilter: ChatFilter = ChatFilter.ALL,
    val notificationsEnabled: Boolean = true,
    val compactChatMode: Boolean = false,
    val currencyDisplay: CurrencyDisplay = CurrencyDisplay.BOTH,
    val statusMessage: String? = null
) {
    val totalUnreadMessages: Int
        get() = chats.sumOf { it.unreadCount }

    val favoriteOfferings: List<Offering>
        get() = offerings.filter { it.id in favoriteIds }

    val filteredOfferings: List<Offering>
        get() = offerings.filter { item ->
            val matchesCategory = selectedCategory == null || item.category == selectedCategory
            val matchesQuartier = selectedQuartierFilter == null || item.quartier == selectedQuartierFilter
            val query = exploreSearchQuery.trim()
            val matchesQuery = query.isEmpty() ||
                item.title.contains(query, ignoreCase = true) ||
                item.subtitle.contains(query, ignoreCase = true) ||
                item.quartier.contains(query, ignoreCase = true) ||
                item.sellerName.contains(query, ignoreCase = true) ||
                item.category.label.contains(query, ignoreCase = true)
            matchesCategory && matchesQuartier && matchesQuery
        }

    val filteredChats: List<ChatThread>
        get() = chats.filter { chat ->
            val matchesTab = when (selectedChatFilter) {
                ChatFilter.ALL -> true
                ChatFilter.UNREAD -> chat.unreadCount > 0
                ChatFilter.GROUPS -> chat.isGroup
                ChatFilter.PRIVATE -> !chat.isGroup
            }
            val query = chatSearchQuery.trim()
            val matchesQuery = query.isEmpty() ||
                chat.title.contains(query, ignoreCase = true) ||
                chat.lastMessage.contains(query, ignoreCase = true) ||
                chat.subtitle.contains(query, ignoreCase = true)
            matchesTab && matchesQuery
        }
}

class ButemboViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = ButemboPreferences(application.applicationContext)

    private val _uiState = MutableStateFlow(ButemboUiState())
    val uiState: StateFlow<ButemboUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            preferences.settingsFlow.collect { stored ->
                _uiState.update { current ->
                    current.copy(
                        favoriteIds = stored.favoriteIds,
                        notificationsEnabled = stored.notificationsEnabled,
                        compactChatMode = stored.compactChatMode,
                        currencyDisplay = stored.currencyDisplay,
                        userProfile = current.userProfile.copy(quartier = stored.quartier)
                    )
                }
            }
        }
    }

    fun updateHomeSearch(query: String) {
        _uiState.update { it.copy(homeSearchQuery = query) }
    }

    fun updateExploreSearch(query: String) {
        _uiState.update { it.copy(exploreSearchQuery = query) }
    }

    fun selectCategory(category: ServiceCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun selectQuartierFilter(quartier: String?) {
        _uiState.update { it.copy(selectedQuartierFilter = quartier) }
    }

    fun prepareExploreNavigation(category: ServiceCategory? = null, query: String? = null) {
        _uiState.update { current ->
            current.copy(
                selectedCategory = category,
                exploreSearchQuery = query ?: current.exploreSearchQuery
            )
        }
    }

    fun toggleFavorite(offeringId: String) {
        val currentIds = _uiState.value.favoriteIds
        val isAdding = offeringId !in currentIds
        val updatedIds = if (isAdding) currentIds + offeringId else currentIds - offeringId
        val offering = _uiState.value.offerings.find { it.id == offeringId }

        _uiState.update { state ->
            val newActivities = if (isAdding && offering != null) {
                val item = RecentActivityItem(
                    id = "act_fav_${System.currentTimeMillis()}",
                    title = "Saved to Favorites: ${offering.title}",
                    subtitle = "${offering.quartier} • ${formatPrice(offering, state.currencyDisplay)}",
                    timeAgo = "Just now",
                    type = ActivityType.FAVORITE,
                    targetOfferingId = offering.id
                )
                listOf(item) + state.recentActivities.take(5)
            } else {
                state.recentActivities
            }
            state.copy(
                favoriteIds = updatedIds,
                recentActivities = newActivities,
                statusMessage = if (isAdding) "Saved to Favorites" else "Removed from Favorites"
            )
        }

        viewModelScope.launch {
            preferences.saveFavorites(updatedIds)
        }
    }

    fun updateChatSearch(query: String) {
        _uiState.update { it.copy(chatSearchQuery = query) }
    }

    fun selectChatFilter(filter: ChatFilter) {
        _uiState.update { it.copy(selectedChatFilter = filter) }
    }

    fun markChatAsRead(chatId: String) {
        _uiState.update { state ->
            state.copy(
                chats = state.chats.map { chat ->
                    if (chat.id == chatId && chat.unreadCount > 0) {
                        chat.copy(unreadCount = 0)
                    } else {
                        chat
                    }
                }
            )
        }
    }

    fun toggleMuteChat(chatId: String) {
        _uiState.update { state ->
            state.copy(
                chats = state.chats.map { chat ->
                    if (chat.id == chatId) chat.copy(isMuted = !chat.isMuted) else chat
                }
            )
        }
    }

    fun sendMessage(chatId: String, rawText: String) {
        val text = rawText.trim()
        if (text.isEmpty()) return

        val messageId = "msg_${System.currentTimeMillis()}"
        val newMessage = ChatMessage(
            id = messageId,
            senderName = "You",
            text = text,
            time = "Now",
            isFromMe = true,
            isRead = true
        )

        var targetChat: ChatThread? = null
        _uiState.update { state ->
            val updatedChats = state.chats.map { chat ->
                if (chat.id == chatId) {
                    val updated = chat.copy(
                        lastMessage = "You: $text",
                        timestamp = "Now",
                        unreadCount = 0,
                        messages = chat.messages + newMessage
                    )
                    targetChat = updated
                    updated
                } else {
                    chat
                }
            }.sortedByDescending { it.id == chatId }
            state.copy(chats = updatedChats)
        }

        val chatSnapshot = targetChat ?: return
        viewModelScope.launch {
            delay(850)
            val replySender = if (chatSnapshot.isGroup) "Coordinator" else chatSnapshot.title.substringBefore(" •")
            val replyText = buildContextualReply(chatSnapshot, text)
            val replyMessage = ChatMessage(
                id = "msg_reply_${System.currentTimeMillis()}",
                senderName = replySender,
                text = replyText,
                time = "Now",
                isFromMe = false,
                isRead = true
            )
            _uiState.update { state ->
                state.copy(
                    chats = state.chats.map { chat ->
                        if (chat.id == chatId) {
                            chat.copy(
                                lastMessage = replyText,
                                timestamp = "Now",
                                messages = chat.messages + replyMessage
                            )
                        } else {
                            chat
                        }
                    }
                )
            }
        }
    }

    private fun buildContextualReply(chat: ChatThread, userMessage: String): String {
        val lower = userMessage.lowercase()
        return when {
            "price" in lower || "combien" in lower || "cost" in lower ->
                "The listed local price is firm with free pickup in ${chat.subtitle.substringAfter("• ", "Butembo")}. Cash or Mobile Money accepted!"
            "deliver" in lower || "moto" in lower || "kimemi" in lower || "mususa" in lower ->
                "We can dispatch a verified moto courier within 20 minutes to your quartier."
            "available" in lower || "stock" in lower ->
                "Yes, still available today! Let us know when you'd like to confirm."
            chat.isGroup ->
                "Thanks for sharing with the Butembo community! Members nearby are checking your note."
            else ->
                "Mbote! Received your message—I'm available in Butembo today to assist you."
        }
    }

    fun openOrCreateChatForOffering(offering: Offering): String {
        val existing = _uiState.value.chats.find {
            it.linkedOfferingId == offering.id || it.title.contains(offering.sellerName, ignoreCase = true)
        }
        if (existing != null) {
            markChatAsRead(existing.id)
            return existing.id
        }

        val newChatId = "chat_${offering.sellerId}"
        val initials = offering.sellerName
            .split(" ")
            .take(2)
            .mapNotNull { it.firstOrNull()?.uppercaseChar() }
            .joinToString("")
            .ifEmpty { "BC" }

        val greeting = ChatMessage(
            id = "msg_init_${System.currentTimeMillis()}",
            senderName = offering.sellerName,
            text = "Mbote! Ask anything about \"${offering.title}\" in ${offering.quartier}.",
            time = "Now",
            isFromMe = false
        )

        val newThread = ChatThread(
            id = newChatId,
            title = offering.sellerName,
            subtitle = "online • ${offering.quartier}",
            isGroup = false,
            isOnline = true,
            avatarInitials = initials,
            avatarColorTone = 2,
            lastMessage = greeting.text,
            timestamp = "Now",
            unreadCount = 0,
            linkedOfferingId = offering.id,
            messages = listOf(greeting)
        )

        _uiState.update { state ->
            state.copy(chats = listOf(newThread) + state.chats)
        }
        return newChatId
    }

    fun placeOrder(offering: Offering) {
        val orderNumber = "BC-${(410..999).random()}"
        val newOrder = LocalOrder(
            id = orderNumber,
            title = offering.title,
            sellerName = offering.sellerName,
            quartier = _uiState.value.userProfile.quartier,
            totalUsd = offering.priceUsd,
            totalCdf = offering.priceCdf,
            status = OrderStatus.CONFIRMED,
            dateLabel = "Just now",
            offeringId = offering.id
        )
        val newActivity = RecentActivityItem(
            id = "act_order_${System.currentTimeMillis()}",
            title = "Request #$orderNumber confirmed",
            subtitle = "${offering.title} • ${offering.sellerName}",
            timeAgo = "Just now",
            type = ActivityType.ORDER,
            targetOfferingId = offering.id
        )
        _uiState.update { state ->
            state.copy(
                orders = listOf(newOrder) + state.orders,
                recentActivities = listOf(newActivity) + state.recentActivities.take(5),
                statusMessage = "Order #$orderNumber confirmed with ${offering.sellerName}"
            )
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        _uiState.update { it.copy(notificationsEnabled = enabled) }
        viewModelScope.launch { preferences.setNotificationsEnabled(enabled) }
    }

    fun setCompactChatMode(enabled: Boolean) {
        _uiState.update { it.copy(compactChatMode = enabled) }
        viewModelScope.launch { preferences.setCompactChatMode(enabled) }
    }

    fun setCurrencyDisplay(display: CurrencyDisplay) {
        _uiState.update { it.copy(currencyDisplay = display) }
        viewModelScope.launch { preferences.setCurrencyDisplay(display) }
    }

    fun setUserQuartier(quartier: String) {
        _uiState.update { state ->
            state.copy(
                userProfile = state.userProfile.copy(quartier = quartier),
                statusMessage = "Neighborhood updated to $quartier"
            )
        }
        viewModelScope.launch { preferences.setQuartier(quartier) }
    }

    fun clearStatusMessage() {
        _uiState.update { it.copy(statusMessage = null) }
    }

    companion object {
        fun formatPrice(offering: Offering, currencyDisplay: CurrencyDisplay): String {
            val usd = if (offering.priceUsd % 1.0 == 0.0) {
                "$${offering.priceUsd.toInt()}"
            } else {
                "$${String.format("%.2f", offering.priceUsd)}"
            }
            val cdfFormatted = String.format("%,d", offering.priceCdf).replace(',', ' ') + " FC"
            val suffix = if (offering.priceUnit.isNotEmpty()) " ${offering.priceUnit}" else ""
            return when (currencyDisplay) {
                CurrencyDisplay.USD -> "$usd$suffix"
                CurrencyDisplay.CDF -> "$cdfFormatted$suffix"
                CurrencyDisplay.BOTH -> "$usd$suffix • $cdfFormatted"
            }
        }

        fun formatShortPrice(offering: Offering, currencyDisplay: CurrencyDisplay): String {
            val usd = if (offering.priceUsd % 1.0 == 0.0) {
                "$${offering.priceUsd.toInt()}"
            } else {
                "$${String.format("%.2f", offering.priceUsd)}"
            }
            val cdfFormatted = String.format("%,d", offering.priceCdf).replace(',', ' ') + " FC"
            val suffix = if (offering.priceUnit.isNotEmpty()) offering.priceUnit else ""
            return when (currencyDisplay) {
                CurrencyDisplay.CDF -> "$cdfFormatted$suffix"
                else -> "$usd$suffix"
            }
        }
    }
}
