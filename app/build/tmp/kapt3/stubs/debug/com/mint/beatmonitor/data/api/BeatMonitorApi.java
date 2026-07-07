package com.mint.beatmonitor.data.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u001a\b\u0001\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003H\u00a7@\u00a2\u0006\u0002\u0010\bJ \u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001a\u0010\r\u001a\u00020\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u00a7@\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00162\b\b\u0001\u0010\u0017\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\u0019J5\u0010\u001a\u001a\u00020\u001b2\u0019\b\u0001\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\t\u0012\u00070\u001d\u00a2\u0006\u0002\b\u001e0\u00032\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010 H\u00a7@\u00a2\u0006\u0002\u0010!\u00a8\u0006\""}, d2 = {"Lcom/mint/beatmonitor/data/api/BeatMonitorApi;", "", "bulkSubmit", "", "", "body", "", "Lcom/mint/beatmonitor/data/models/BeatLogRequest;", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCheckpoints", "Lcom/mint/beatmonitor/data/models/Checkpoint;", "zone", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyLogs", "Lcom/mint/beatmonitor/data/models/MyLogsResponse;", "date", "getProfile", "Lcom/mint/beatmonitor/data/models/OfficerProfile;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTodaySummary", "Lcom/mint/beatmonitor/data/models/TodaySummaryResponse;", "login", "Lcom/mint/beatmonitor/data/models/LoginResponse;", "request", "Lcom/mint/beatmonitor/data/models/LoginRequest;", "(Lcom/mint/beatmonitor/data/models/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitScan", "Lcom/mint/beatmonitor/data/models/BeatLogResponse;", "fields", "Lokhttp3/RequestBody;", "Lkotlin/jvm/JvmSuppressWildcards;", "photo", "Lokhttp3/MultipartBody$Part;", "(Ljava/util/Map;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface BeatMonitorApi {
    
    @retrofit2.http.POST(value = "officers/login/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.mint.beatmonitor.data.models.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.mint.beatmonitor.data.models.LoginResponse> $completion);
    
    @retrofit2.http.GET(value = "officers/profile/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getProfile(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.mint.beatmonitor.data.models.OfficerProfile> $completion);
    
    @retrofit2.http.GET(value = "checkpoints/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCheckpoints(@retrofit2.http.Query(value = "zone")
    @org.jetbrains.annotations.Nullable()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.mint.beatmonitor.data.models.Checkpoint>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "beat-logs/submit/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object submitScan(@retrofit2.http.PartMap()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, okhttp3.RequestBody> fields, @retrofit2.http.Part()
    @org.jetbrains.annotations.Nullable()
    okhttp3.MultipartBody.Part photo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.mint.beatmonitor.data.models.BeatLogResponse> $completion);
    
    @retrofit2.http.POST(value = "beat-logs/bulk-submit/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object bulkSubmit(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, ? extends java.util.List<com.mint.beatmonitor.data.models.BeatLogRequest>> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> $completion);
    
    @retrofit2.http.GET(value = "beat-logs/today-summary/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTodaySummary(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.mint.beatmonitor.data.models.TodaySummaryResponse> $completion);
    
    @retrofit2.http.GET(value = "beat-logs/my-logs/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMyLogs(@retrofit2.http.Query(value = "date")
    @org.jetbrains.annotations.Nullable()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.mint.beatmonitor.data.models.MyLogsResponse> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}