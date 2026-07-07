package com.mint.beatmonitor.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\nH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010\u000e\u001a\u00020\rJ\u001a\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\u0011J\u0006\u0010\u0013\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/mint/beatmonitor/utils/LocationHelper;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "fusedClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "updatesCallback", "Lcom/google/android/gms/location/LocationCallback;", "getFreshLocation", "Landroid/location/Location;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasPermission", "", "isLocationEnabled", "startUpdates", "onFix", "Lkotlin/Function1;", "", "stopUpdates", "app_debug"})
public final class LocationHelper {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.android.gms.location.FusedLocationProviderClient fusedClient = null;
    @org.jetbrains.annotations.Nullable()
    private com.google.android.gms.location.LocationCallback updatesCallback;
    
    public LocationHelper(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    private final boolean hasPermission() {
        return false;
    }
    
    /**
     * True when the system location toggle is on (any provider enabled).
     */
    public final boolean isLocationEnabled() {
        return false;
    }
    
    /**
     * Continuous high-accuracy updates for the punch screen's live location
     * display. Raw fixes are delivered unfiltered — the ViewModel decides what
     * counts as a "good" fix. Returns false if permission is missing.
     */
    public final boolean startUpdates(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super android.location.Location, kotlin.Unit> onFix) {
        return false;
    }
    
    public final void stopUpdates() {
    }
    
    /**
     * One-shot genuinely fresh fix (no cached locations) for the "Refresh
     * location" button and the GPS_TOO_FAR retry path. No accuracy filter —
     * callers surface poor accuracy to the officer instead of hiding the fix.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getFreshLocation(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super android.location.Location> $completion) {
        return null;
    }
}