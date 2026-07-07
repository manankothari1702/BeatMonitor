package com.mint.beatmonitor.data.api;

/**
 * Regression tests for the offline-sync death spiral: an expired access token
 * used to wipe ALL credentials on the first 401, leaving pending scans stuck
 * forever. The authenticator must refresh-and-retry instead, and only clear
 * tokens when the server rejects the refresh token itself.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0007J\b\u0010\u000f\u001a\u00020\u0007H\u0007J\b\u0010\u0010\u001a\u00020\u0007H\u0007J\b\u0010\u0011\u001a\u00020\u0007H\u0007J\b\u0010\u0012\u001a\u00020\u0007H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0007H\u0007J\b\u0010\u0018\u001a\u00020\u0007H\u0007J\b\u0010\u0019\u001a\u00020\u0007H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/mint/beatmonitor/data/api/TokenAuthenticatorTest;", "", "()V", "apiServer", "Lokhttp3/mockwebserver/MockWebServer;", "refreshServer", "401 with valid refresh token refreshes and retries the request", "", "clientWith", "Lokhttp3/OkHttpClient;", "store", "Lcom/mint/beatmonitor/data/api/TokenStore;", "onSessionExpired", "Lkotlin/Function0;", "concurrent refresh already done reuses the new token without second refresh", "dead refresh token clears tokens and fires session expired", "no refresh token gives up without crashing", "refresh network error keeps tokens so sync can retry later", "refresh response without access token gives up cleanly", "requestWithToken", "Lokhttp3/Request;", "token", "", "second 401 after refresh does not loop forever", "setUp", "tearDown", "FakeTokenStore", "app_debugUnitTest"})
public final class TokenAuthenticatorTest {
    private okhttp3.mockwebserver.MockWebServer apiServer;
    private okhttp3.mockwebserver.MockWebServer refreshServer;
    
    public TokenAuthenticatorTest() {
        super();
    }
    
    @org.junit.Before()
    public final void setUp() {
    }
    
    @org.junit.After()
    public final void tearDown() {
    }
    
    private final okhttp3.OkHttpClient clientWith(com.mint.beatmonitor.data.api.TokenStore store, kotlin.jvm.functions.Function0<kotlin.Unit> onSessionExpired) {
        return null;
    }
    
    private final okhttp3.Request requestWithToken(java.lang.String token) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0003H\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\t\u00a8\u0006\u0018"}, d2 = {"Lcom/mint/beatmonitor/data/api/TokenAuthenticatorTest$FakeTokenStore;", "Lcom/mint/beatmonitor/data/api/TokenStore;", "access", "", "refresh", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccess", "()Ljava/lang/String;", "setAccess", "(Ljava/lang/String;)V", "cleared", "", "getCleared", "()Z", "setCleared", "(Z)V", "getRefresh", "setRefresh", "clearTokens", "", "getAccessToken", "getRefreshToken", "saveAccessToken", "token", "app_debugUnitTest"})
    static final class FakeTokenStore implements com.mint.beatmonitor.data.api.TokenStore {
        @org.jetbrains.annotations.Nullable()
        private java.lang.String access;
        @org.jetbrains.annotations.Nullable()
        private java.lang.String refresh;
        private boolean cleared = false;
        
        public FakeTokenStore(@org.jetbrains.annotations.Nullable()
        java.lang.String access, @org.jetbrains.annotations.Nullable()
        java.lang.String refresh) {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getAccess() {
            return null;
        }
        
        public final void setAccess(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.String getRefresh() {
            return null;
        }
        
        public final void setRefresh(@org.jetbrains.annotations.Nullable()
        java.lang.String p0) {
        }
        
        public final boolean getCleared() {
            return false;
        }
        
        public final void setCleared(boolean p0) {
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.Nullable()
        public java.lang.String getAccessToken() {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.Nullable()
        public java.lang.String getRefreshToken() {
            return null;
        }
        
        @java.lang.Override()
        public void saveAccessToken(@org.jetbrains.annotations.NotNull()
        java.lang.String token) {
        }
        
        @java.lang.Override()
        public void clearTokens() {
        }
        
        public FakeTokenStore() {
            super();
        }
    }
}