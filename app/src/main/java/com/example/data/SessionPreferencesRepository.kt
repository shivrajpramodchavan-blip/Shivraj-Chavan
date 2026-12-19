package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.UserSession
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.fraudScannerDataStore: DataStore<Preferences> by preferencesDataStore(name = "fraud_scanner_prefs")

class SessionPreferencesRepository(private val context: Context) {

    private object Keys {
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val FULL_NAME = stringPreferencesKey("full_name")
        val MOBILE_NUMBER = stringPreferencesKey("mobile_number")
        val LANGUAGE_CODE = stringPreferencesKey("language_code")
    }

    val userSession: Flow<UserSession> = context.fraudScannerDataStore.data.map { prefs ->
        val loggedIn = prefs[Keys.IS_LOGGED_IN] ?: false
        val name = prefs[Keys.FULL_NAME].orEmpty()
        val mobile = prefs[Keys.MOBILE_NUMBER].orEmpty()
        UserSession(isLoggedIn = loggedIn, fullName = name, mobileNumber = mobile)
    }

    val appLanguage: Flow<AppLanguage> = context.fraudScannerDataStore.data.map { prefs ->
        AppLanguage.fromCode(prefs[Keys.LANGUAGE_CODE])
    }

    suspend fun saveSession(fullName: String, mobileNumber: String) {
        context.fraudScannerDataStore.edit { prefs ->
            prefs[Keys.IS_LOGGED_IN] = true
            prefs[Keys.FULL_NAME] = fullName.trim()
            prefs[Keys.MOBILE_NUMBER] = mobileNumber.trim()
        }
    }

    suspend fun clearSession() {
        context.fraudScannerDataStore.edit { prefs ->
            prefs[Keys.IS_LOGGED_IN] = false
            prefs[Keys.FULL_NAME] = ""
            prefs[Keys.MOBILE_NUMBER] = ""
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.fraudScannerDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE_CODE] = language.code
        }
    }
}
