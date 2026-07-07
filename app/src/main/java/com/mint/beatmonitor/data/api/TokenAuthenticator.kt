package com.mint.beatmonitor.data.api

import com.google.gson.Gson
import okhttp3.Authenticator
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okhttp3.Route

// Synchronous token access for OkHttp interceptor/authenticator threads.
// ApiClient adapts the suspend-based PrefsManager to this.
interface TokenStore {
    fun getAccessToken(): String?
    fun getRefreshToken(): String?
    fun saveAccessToken(token: String)
    fun clearTokens()
}

/**
 * Refreshes the JWT and retries the original request when the server returns 401.
 *
 * Outcomes:
 * - Refresh succeeds -> new access token saved, original request retried once.
 * - Refresh rejected by server (401/400 = refresh token expired/invalid) ->
 *   tokens cleared, onSessionExpired fired, original 401 propagates. Pending
 *   scans stay in Room and sync after the officer logs in again.
 * - Refresh fails on network error -> tokens are KEPT and the 401 propagates,
 *   so WorkManager retries the whole sync later. Never clears credentials on
 *   a transient failure.
 */
class TokenAuthenticator(
    private val tokenStore: TokenStore,
    private val refreshUrl: String,
    private val refreshClient: OkHttpClient = OkHttpClient(),
    private val onSessionExpired: () -> Unit = {}
) : Authenticator {

    private data class RefreshRequest(val refresh: String)
    private data class RefreshResponse(val access: String?)

    private val gson = Gson()

    override fun authenticate(route: Route?, response: Response): Request? {
        // One refresh-and-retry per request; give up on the second 401
        if (responseCount(response) >= 2) return null

        synchronized(this) {
            val requestToken = response.request.header("Authorization")
                ?.removePrefix("Bearer ")
            val currentToken = tokenStore.getAccessToken()

            // Another request already refreshed while we waited on the lock
            if (currentToken != null && currentToken != requestToken) {
                return response.request.newBuilder()
                    .header("Authorization", "Bearer $currentToken")
                    .build()
            }

            val refreshToken = tokenStore.getRefreshToken() ?: return null

            val refreshResponse = try {
                refreshClient.newCall(
                    Request.Builder()
                        .url(refreshUrl)
                        .post(
                            gson.toJson(RefreshRequest(refreshToken))
                                .toRequestBody("application/json".toMediaType())
                        )
                        .build()
                ).execute()
            } catch (e: Exception) {
                return null
            }

            refreshResponse.use { res ->
                if (res.isSuccessful) {
                    val access = try {
                        gson.fromJson(res.body?.string(), RefreshResponse::class.java)?.access
                    } catch (e: Exception) {
                        null
                    }
                    if (access.isNullOrEmpty()) return null
                    tokenStore.saveAccessToken(access)
                    return response.request.newBuilder()
                        .header("Authorization", "Bearer $access")
                        .build()
                }
                if (res.code == 401 || res.code == 400) {
                    tokenStore.clearTokens()
                    onSessionExpired()
                }
                return null
            }
        }
    }

    private fun responseCount(response: Response): Int {
        var count = 1
        var prior = response.priorResponse
        while (prior != null) {
            count++
            prior = prior.priorResponse
        }
        return count
    }
}
