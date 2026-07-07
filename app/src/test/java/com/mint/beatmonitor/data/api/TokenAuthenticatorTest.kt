package com.mint.beatmonitor.data.api

import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Regression tests for the offline-sync death spiral: an expired access token
 * used to wipe ALL credentials on the first 401, leaving pending scans stuck
 * forever. The authenticator must refresh-and-retry instead, and only clear
 * tokens when the server rejects the refresh token itself.
 */
class TokenAuthenticatorTest {

    private class FakeTokenStore(
        var access: String? = "expired-access",
        var refresh: String? = "valid-refresh"
    ) : TokenStore {
        var cleared = false
        override fun getAccessToken() = access
        override fun getRefreshToken() = refresh
        override fun saveAccessToken(token: String) { access = token }
        override fun clearTokens() { access = null; refresh = null; cleared = true }
    }

    private lateinit var apiServer: MockWebServer
    private lateinit var refreshServer: MockWebServer

    @Before
    fun setUp() {
        apiServer = MockWebServer().apply { start() }
        refreshServer = MockWebServer().apply { start() }
    }

    @After
    fun tearDown() {
        apiServer.shutdown()
        refreshServer.shutdown()
    }

    private fun clientWith(store: TokenStore, onSessionExpired: () -> Unit = {}) =
        OkHttpClient.Builder()
            .authenticator(
                TokenAuthenticator(
                    tokenStore = store,
                    refreshUrl = refreshServer.url("/api/officers/token/refresh/").toString(),
                    onSessionExpired = onSessionExpired
                )
            )
            .build()

    private fun requestWithToken(token: String) = Request.Builder()
        .url(apiServer.url("/api/beat-logs/submit/"))
        .header("Authorization", "Bearer $token")
        .post(okhttp3.RequestBody.create(null, "{}"))
        .build()

    @Test
    fun `401 with valid refresh token refreshes and retries the request`() {
        val store = FakeTokenStore()
        apiServer.enqueue(MockResponse().setResponseCode(401))
        refreshServer.enqueue(
            MockResponse().setResponseCode(200).setBody("""{"access":"new-access"}""")
        )
        apiServer.enqueue(MockResponse().setResponseCode(200).setBody("""{"ok":true}"""))

        val response = clientWith(store).newCall(requestWithToken("expired-access")).execute()

        assertEquals(200, response.code)
        assertEquals("new-access", store.access)
        assertFalse("tokens must NOT be cleared on a recoverable 401", store.cleared)

        apiServer.takeRequest() // original request
        val retried = apiServer.takeRequest()
        assertEquals("Bearer new-access", retried.getHeader("Authorization"))

        val refreshCall = refreshServer.takeRequest()
        assertTrue(refreshCall.body.readUtf8().contains("valid-refresh"))
    }

    @Test
    fun `dead refresh token clears tokens and fires session expired`() {
        val store = FakeTokenStore()
        var sessionExpired = false
        apiServer.enqueue(MockResponse().setResponseCode(401))
        refreshServer.enqueue(
            MockResponse().setResponseCode(401)
                .setBody("""{"detail":"Token is invalid or expired","code":"token_not_valid"}""")
        )

        val response = clientWith(store) { sessionExpired = true }
            .newCall(requestWithToken("expired-access")).execute()

        assertEquals(401, response.code)
        assertTrue("must clear tokens when the server rejects the refresh token", store.cleared)
        assertTrue("must notify the app so it can route to login", sessionExpired)
    }

    @Test
    fun `refresh network error keeps tokens so sync can retry later`() {
        val store = FakeTokenStore()
        apiServer.enqueue(MockResponse().setResponseCode(401))
        refreshServer.shutdown() // simulate network drop mid-refresh

        val response = clientWith(store).newCall(requestWithToken("expired-access")).execute()

        assertEquals(401, response.code)
        assertFalse("transient refresh failure must NOT wipe credentials", store.cleared)
        assertEquals("valid-refresh", store.refresh)
    }

    @Test
    fun `no refresh token gives up without crashing`() {
        val store = FakeTokenStore(refresh = null)
        apiServer.enqueue(MockResponse().setResponseCode(401))

        val response = clientWith(store).newCall(requestWithToken("expired-access")).execute()

        assertEquals(401, response.code)
        assertFalse(store.cleared)
    }

    @Test
    fun `second 401 after refresh does not loop forever`() {
        val store = FakeTokenStore()
        apiServer.enqueue(MockResponse().setResponseCode(401))
        refreshServer.enqueue(
            MockResponse().setResponseCode(200).setBody("""{"access":"new-access"}""")
        )
        // Server still rejects the refreshed token (e.g. clock skew) — must stop after one retry
        apiServer.enqueue(MockResponse().setResponseCode(401))

        val response = clientWith(store).newCall(requestWithToken("expired-access")).execute()

        assertEquals(401, response.code)
        assertEquals("exactly one retry", 2, apiServer.requestCount)
    }

    @Test
    fun `concurrent refresh already done reuses the new token without second refresh`() {
        // Simulates: another request refreshed while this one was waiting on the lock
        val store = FakeTokenStore(access = "already-refreshed-access")
        apiServer.enqueue(MockResponse().setResponseCode(401))
        apiServer.enqueue(MockResponse().setResponseCode(200).setBody("""{"ok":true}"""))

        // Request went out with the OLD token; store now holds a newer one
        val response = clientWith(store).newCall(requestWithToken("expired-access")).execute()

        assertEquals(200, response.code)
        assertEquals("refresh endpoint must not be called", 0, refreshServer.requestCount)
        val retried = apiServer.takeRequest().let { apiServer.takeRequest() }
        assertEquals("Bearer already-refreshed-access", retried.getHeader("Authorization"))
    }

    @Test
    fun `refresh response without access token gives up cleanly`() {
        val store = FakeTokenStore()
        apiServer.enqueue(MockResponse().setResponseCode(401))
        refreshServer.enqueue(MockResponse().setResponseCode(200).setBody("""{}"""))

        val response = clientWith(store).newCall(requestWithToken("expired-access")).execute()

        assertEquals(401, response.code)
        assertFalse(store.cleared)
    }
}
