package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.CurrencyDisplay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "butembo_connect_prefs")

data class StoredSettings(
    val favoriteIds: Set<String> = setOf("off_coffee", "off_solar"),
    val notificationsEnabled: Boolean = true,
    val compactChatMode: Boolean = false,
    val currencyDisplay: CurrencyDisplay = CurrencyDisplay.BOTH,
    val quartier: String = "Kimemi"
)

class ButemboPreferences(private val context: Context) {

    private object Keys {
        val FAVORITE_IDS = stringSetPreferencesKey("favorite_ids")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val COMPACT_CHAT_MODE = booleanPreferencesKey("compact_chat_mode")
        val CURRENCY_DISPLAY = stringPreferencesKey("currency_display")
        val QUARTIER = stringPreferencesKey("user_quartier")
    }

    val settingsFlow: Flow<StoredSettings> = context.dataStore.data.map { prefs ->
        val favorites = prefs[Keys.FAVORITE_IDS] ?: setOf("off_coffee", "off_solar")
        val notifications = prefs[Keys.NOTIFICATIONS_ENABLED] ?: true
        val compact = prefs[Keys.COMPACT_CHAT_MODE] ?: false
        val currency = prefs[Keys.CURRENCY_DISPLAY]?.let {
            runCatching { CurrencyDisplay.valueOf(it) }.getOrNull()
        } ?: CurrencyDisplay.BOTH
        val quartier = prefs[Keys.QUARTIER] ?: "Kimemi"

        StoredSettings(
            favoriteIds = favorites,
            notificationsEnabled = notifications,
            compactChatMode = compact,
            currencyDisplay = currency,
            quartier = quartier
        )
    }

    suspend fun saveFavorites(ids: Set<String>) {
        context.dataStore.edit { prefs ->
            prefs[Keys.FAVORITE_IDS] = ids
        }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.NOTIFICATIONS_ENABLED] = enabled
        }
    }

    suspend fun setCompactChatMode(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.COMPACT_CHAT_MODE] = enabled
        }
    }

    suspend fun setCurrencyDisplay(display: CurrencyDisplay) {
        context.dataStore.edit { prefs ->
            prefs[Keys.CURRENCY_DISPLAY] = display.name
        }
    }

    suspend fun setQuartier(quartier: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.QUARTIER] = quartier
        }
    }
}
