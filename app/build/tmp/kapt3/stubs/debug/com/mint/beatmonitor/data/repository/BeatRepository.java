package com.mint.beatmonitor.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J8\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0082@\u00a2\u0006\u0002\u0010!JD\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010(\u001a\u00020)H\u0002J>\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u000f2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b,\u0010-J\u000e\u0010.\u001a\u00020/H\u0086@\u00a2\u0006\u0002\u00100J\u0010\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020\u0012H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00063"}, d2 = {"Lcom/mint/beatmonitor/data/repository/BeatRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "api", "Lcom/mint/beatmonitor/data/api/BeatMonitorApi;", "db", "Lcom/mint/beatmonitor/data/db/BeatDatabase;", "prefs", "Lcom/mint/beatmonitor/utils/PrefsManager;", "getPendingCount", "Landroidx/lifecycle/LiveData;", "", "login", "Lkotlin/Result;", "Lcom/mint/beatmonitor/data/models/LoginResponse;", "badgeNumber", "", "password", "login-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photoPart", "Lokhttp3/MultipartBody$Part;", "photoFile", "Ljava/io/File;", "saveOffline", "", "tagUid", "timestamp", "location", "Landroid/location/Location;", "deviceId", "(Ljava/lang/String;Ljava/lang/String;Landroid/location/Location;Ljava/lang/String;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scanFields", "", "Lokhttp3/RequestBody;", "latitude", "", "longitude", "wasOffline", "", "submitScan", "Lcom/mint/beatmonitor/data/models/BeatLogResponse;", "submitScan-yxL6bBk", "(Ljava/lang/String;Ljava/lang/String;Landroid/location/Location;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncPendingScans", "Lcom/mint/beatmonitor/data/repository/SyncResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "textPart", "value", "app_debug"})
public final class BeatRepository {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.mint.beatmonitor.data.api.BeatMonitorApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.mint.beatmonitor.data.db.BeatDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.mint.beatmonitor.utils.PrefsManager prefs = null;
    
    public BeatRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    private final okhttp3.RequestBody textPart(java.lang.String value) {
        return null;
    }
    
    private final java.util.Map<java.lang.String, okhttp3.RequestBody> scanFields(java.lang.String tagUid, java.lang.String timestamp, double latitude, double longitude, java.lang.String deviceId, boolean wasOffline) {
        return null;
    }
    
    private final okhttp3.MultipartBody.Part photoPart(java.io.File photoFile) {
        return null;
    }
    
    private final java.lang.Object saveOffline(java.lang.String tagUid, java.lang.String timestamp, android.location.Location location, java.lang.String deviceId, java.io.File photoFile, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object syncPendingScans(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.mint.beatmonitor.data.repository.SyncResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Integer> getPendingCount() {
        return null;
    }
}