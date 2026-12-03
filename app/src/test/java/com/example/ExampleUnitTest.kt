package com.example

import com.example.model.ChatFilter
import com.example.model.CurrencyDisplay
import com.example.model.ServiceCategory
import com.example.ui.ButemboUiState
import com.example.ui.ButemboViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun allSevenServiceCategoriesHaveOfferings() {
        val state = ButemboUiState()
        ServiceCategory.entries.forEach { category ->
            val count = state.offerings.count { it.category == category }
            assertTrue("Expected offerings for ${category.label}", count > 0)
        }
    }

    @Test
    fun filteringByCategoryAndQueryNarrowsOfferings() {
        val state = ButemboUiState(
            selectedCategory = ServiceCategory.AGRICULTURE,
            exploreSearchQuery = "Arabica"
        )
        assertEquals(1, state.filteredOfferings.size)
        assertEquals("off_coffee", state.filteredOfferings.first().id)
    }

    @Test
    fun favoritesAndUnreadCountsComputeReactively() {
        val initial = ButemboUiState()
        assertEquals(2, initial.favoriteOfferings.size)
        assertEquals(8, initial.totalUnreadMessages)

        val updated = initial.copy(favoriteIds = initial.favoriteIds + "off_delivery_moto")
        assertEquals(3, updated.favoriteOfferings.size)
    }

    @Test
    fun chatFiltersSeparateGroupsPrivateAndUnread() {
        val state = ButemboUiState(selectedChatFilter = ChatFilter.GROUPS)
        assertTrue(state.filteredChats.all { it.isGroup })

        val unreadState = ButemboUiState(selectedChatFilter = ChatFilter.UNREAD)
        assertTrue(unreadState.filteredChats.all { it.unreadCount > 0 })
    }

    @Test
    fun currencyFormattingRespectsUserPreference() {
        val state = ButemboUiState()
        val solar = state.offerings.first { it.id == "off_solar" }
        assertEquals("$85", ButemboViewModel.formatShortPrice(solar, CurrencyDisplay.USD))
        assertEquals("238 000 FC", ButemboViewModel.formatShortPrice(solar, CurrencyDisplay.CDF))
    }
}
