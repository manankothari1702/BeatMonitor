package com.mint.beatmonitor.data.api

import android.content.Context
import com.mint.beatmonitor.BuildConfig
import com.mint.beatmonitor.utils.Constants
import com.mint.beatmonitor.utils.PrefsManager
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {
    private var prefsManager: PrefsManager? = null

    // C3: Callback invoked when the refresh token is also dead — triggers re-login flow
    private var onUnauthorized: (() -> Unit)? = null

    fun init(context: Context) {
        prefsManager = PrefsManager(context.applicationContext)
    }

    fun setUnauthorizedCallback(callback: () -> Unit) {
        onUnauthorized = callback
    }

    private val tokenStore = object : TokenStore {
        override fun getAccessToken(): String? =
            runBlocking { prefsManager?.getAccessToken() }

        override fun getRefreshToken(): String? =
            runBlocking { prefsManager?.getRefreshToken() }

        override fun saveAccessToken(token: String) {
            runBlocking { prefsManager?.saveAccessToken(token) }
        }

        override fun clearTokens() {
            runBlocking { prefsManager?.clearTokens() }
        }
    }

    private val authInterceptor = Interceptor { chain ->
        val token = runBlocking { prefsManager?.getAccessToken() }
        val request = if (token != null) {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            chain.request()
        }
        chain.proceed(request)
    }

    // Sync-1: On 401, refresh the access token and retry the request instead of
    // wiping credentials. Credentials are only cleared when the SERVER rejects
    // the refresh token itself — never on a transient failure. This is what
    // keeps offline scans syncable after the 8-hour access token expires.
    private val tokenAuthenticator = TokenAuthenticator(
        tokenStore = tokenStore,
        refreshUrl = Constants.BASE_URL + "officers/token/refresh/",
        onSessionExpired = { onUnauthorized?.invoke() }
    )

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .authenticator(tokenAuthenticator)
        .addInterceptor(HttpLoggingInterceptor().apply {
            // BODY logs credentials/JWTs in plaintext and buffers upload bodies —
            // debug builds only; release builds must not log HTTP traffic.
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        })
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(Constants.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: BeatMonitorApi = retrofit.create(BeatMonitorApi::class.java)
}
