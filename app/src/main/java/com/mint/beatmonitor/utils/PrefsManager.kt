package com.mint.beatmonitor.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.mint.beatmonitor.data.models.OfficerProfile
import kotlinx.coroutines.flow.first

// Top-level singleton — one DataStore instance for the entire app lifetime
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "beat_prefs")

class PrefsManager(private val context: Context) {

    private val safeContext = context.applicationContext

    suspend fun saveTokens(accessToken: String, refreshToken: String) {
        safeContext.dataStore.edit { prefs ->
            prefs[stringPreferencesKey(Constants.PREF_ACCESS_TOKEN)] = accessToken
            prefs[stringPreferencesKey(Constants.PREF_REFRESH_TOKEN)] = refreshToken
        }
    }

    // Sync-1: Update only the access token after a refresh — the refresh token
    // stays valid for 7 days and must survive
    suspend fun saveAccessToken(accessToken: String) {
        safeContext.dataStore.edit { prefs ->
            prefs[stringPreferencesKey(Constants.PREF_ACCESS_TOKEN)] = accessToken
        }
    }

    // Sync-1: Remove tokens only; officer profile survives so the login screen
    // can pre-fill and pending scans keep their context
    suspend fun clearTokens() {
        safeContext.dataStore.edit { prefs ->
            prefs.remove(stringPreferencesKey(Constants.PREF_ACCESS_TOKEN))
            prefs.remove(stringPreferencesKey(Constants.PREF_REFRESH_TOKEN))
        }
    }

    suspend fun getAccessToken(): String? {
        return try {
            safeContext.dataStore.data.first()[stringPreferencesKey(Constants.PREF_ACCESS_TOKEN)]
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getRefreshToken(): String? {
        return try {
            safeContext.dataStore.data.first()[stringPreferencesKey(Constants.PREF_REFRESH_TOKEN)]
        } catch (e: Exception) {
            null
        }
    }

    suspend fun saveOfficerProfile(officer: OfficerProfile) {
        safeContext.dataStore.edit { prefs ->
            prefs[intPreferencesKey(Constants.PREF_OFFICER_ID)] = officer.id
            prefs[stringPreferencesKey(Constants.PREF_OFFICER_NAME)] = officer.fullName
            prefs[stringPreferencesKey(Constants.PREF_OFFICER_ZONE)] = officer.zone
            prefs[stringPreferencesKey(Constants.PREF_OFFICER_BADGE)] = officer.badgeNumber
        }
    }

    suspend fun getOfficerName(): String? =
        try { safeContext.dataStore.data.first()[stringPreferencesKey(Constants.PREF_OFFICER_NAME)] }
        catch (e: Exception) { null }

    suspend fun getOfficerZone(): String? =
        try { safeContext.dataStore.data.first()[stringPreferencesKey(Constants.PREF_OFFICER_ZONE)] }
        catch (e: Exception) { null }

    suspend fun getOfficerId(): Int? =
        try { safeContext.dataStore.data.first()[intPreferencesKey(Constants.PREF_OFFICER_ID)] }
        catch (e: Exception) { null }

    suspend fun isLoggedIn(): Boolean = getAccessToken() != null

    suspend fun clearAll() {
        safeContext.dataStore.edit { it.clear() }
    }
}
