package com.anydev.floo.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.flooDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "floo_user_preferences",
)

data class FlooUserPreferences(
    val whatsappNumber: String = "0812-3456-7890",
    val payoutBankName: String = "Bank BCA",
    val payoutAccountNumber: String = "8291044821",
    val payoutAccountHolder: String = "Nadia Pratama",
    val notifyRentalDeadline: Boolean = true,
    val notifyOrderStatus: Boolean = true,
    val notifyChatMessages: Boolean = true,
    val notifyPromos: Boolean = false,
    val defaultLocation: String = FlooMockData.locations.first(),
    val appLanguage: String = "Indonesia",
    val passwordLastUpdatedLabel: String = "Terakhir diubah 14 hari lalu",
) {
    val maskedAccountSummary: String
        get() {
            val shortBank = payoutBankName.removePrefix("Bank ").trim()
            val tail = payoutAccountNumber.takeLast(4).ifEmpty { "0000" }
            return "$shortBank •••• $tail"
        }

    val maskedAccountDetail: String
        get() {
            val tail = payoutAccountNumber.takeLast(4).ifEmpty { "0000" }
            return "•••• $tail • a.n. $payoutAccountHolder"
        }
}

class FlooPreferencesStore(private val context: Context) {
    private object Keys {
        val WHATSAPP_NUMBER = stringPreferencesKey("whatsapp_number")
        val PAYOUT_BANK_NAME = stringPreferencesKey("payout_bank_name")
        val PAYOUT_ACCOUNT_NUMBER = stringPreferencesKey("payout_account_number")
        val PAYOUT_ACCOUNT_HOLDER = stringPreferencesKey("payout_account_holder")
        val NOTIFY_RENTAL_DEADLINE = booleanPreferencesKey("notify_rental_deadline")
        val NOTIFY_ORDER_STATUS = booleanPreferencesKey("notify_order_status")
        val NOTIFY_CHAT_MESSAGES = booleanPreferencesKey("notify_chat_messages")
        val NOTIFY_PROMOS = booleanPreferencesKey("notify_promos")
        val DEFAULT_LOCATION = stringPreferencesKey("default_location")
        val APP_LANGUAGE = stringPreferencesKey("app_language")
        val PASSWORD_LAST_UPDATED_LABEL = stringPreferencesKey("password_last_updated_label")
    }

    val preferencesFlow: Flow<FlooUserPreferences> = context.flooDataStore.data.map { prefs ->
        FlooUserPreferences(
            whatsappNumber = prefs[Keys.WHATSAPP_NUMBER] ?: "0812-3456-7890",
            payoutBankName = prefs[Keys.PAYOUT_BANK_NAME] ?: "Bank BCA",
            payoutAccountNumber = prefs[Keys.PAYOUT_ACCOUNT_NUMBER] ?: "8291044821",
            payoutAccountHolder = prefs[Keys.PAYOUT_ACCOUNT_HOLDER] ?: "Nadia Pratama",
            notifyRentalDeadline = prefs[Keys.NOTIFY_RENTAL_DEADLINE] ?: true,
            notifyOrderStatus = prefs[Keys.NOTIFY_ORDER_STATUS] ?: true,
            notifyChatMessages = prefs[Keys.NOTIFY_CHAT_MESSAGES] ?: true,
            notifyPromos = prefs[Keys.NOTIFY_PROMOS] ?: false,
            defaultLocation = prefs[Keys.DEFAULT_LOCATION] ?: FlooMockData.locations.first(),
            appLanguage = prefs[Keys.APP_LANGUAGE] ?: "Indonesia",
            passwordLastUpdatedLabel = prefs[Keys.PASSWORD_LAST_UPDATED_LABEL]
                ?: "Terakhir diubah 14 hari lalu",
        )
    }

    suspend fun updateWhatsAppNumber(number: String) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.WHATSAPP_NUMBER] = number
        }
    }

    suspend fun updatePayoutAccount(
        bankName: String,
        accountNumber: String,
        accountHolder: String,
    ) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.PAYOUT_BANK_NAME] = bankName
            prefs[Keys.PAYOUT_ACCOUNT_NUMBER] = accountNumber
            prefs[Keys.PAYOUT_ACCOUNT_HOLDER] = accountHolder
        }
    }

    suspend fun setNotifyRentalDeadline(enabled: Boolean) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.NOTIFY_RENTAL_DEADLINE] = enabled
        }
    }

    suspend fun setNotifyOrderStatus(enabled: Boolean) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.NOTIFY_ORDER_STATUS] = enabled
        }
    }

    suspend fun setNotifyChatMessages(enabled: Boolean) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.NOTIFY_CHAT_MESSAGES] = enabled
        }
    }

    suspend fun setNotifyPromos(enabled: Boolean) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.NOTIFY_PROMOS] = enabled
        }
    }

    suspend fun updateDefaultLocation(location: String) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.DEFAULT_LOCATION] = location
        }
    }

    suspend fun updateAppLanguage(language: String) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.APP_LANGUAGE] = language
        }
    }

    suspend fun updatePasswordLastUpdated(label: String) {
        context.flooDataStore.edit { prefs ->
            prefs[Keys.PASSWORD_LAST_UPDATED_LABEL] = label
        }
    }

    suspend fun clearAll() {
        context.flooDataStore.edit { prefs ->
            prefs.clear()
        }
    }
}
