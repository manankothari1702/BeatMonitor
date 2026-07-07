package com.mint.beatmonitor.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/mint/beatmonitor/utils/Constants;", "", "()V", "BASE_URL", "", "BASE_URL_DEV", "BASE_URL_PROD", "DUPLICATE_SCAN_MINUTES", "", "GPS_ACQUIRE_TIMEOUT_MS", "", "GPS_BEST_FIX_MAX_AGE_MS", "GPS_GOOD_ACCURACY_M", "", "GPS_TIMEOUT_MS", "GPS_UPDATE_INTERVAL_MS", "OFFLINE_SYNC_INTERVAL_MINUTES", "PHOTO_JPEG_QUALITY", "PHOTO_MAX_DIMENSION_PX", "PREF_ACCESS_TOKEN", "PREF_OFFICER_BADGE", "PREF_OFFICER_ID", "PREF_OFFICER_NAME", "PREF_OFFICER_ZONE", "PREF_REFRESH_TOKEN", "app_debug"})
public final class Constants {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String BASE_URL_DEV = "http://192.168.1.14:8000/api/";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String BASE_URL_PROD = "https://beatmonitor.mint.gov.in/api/";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String BASE_URL = "http://192.168.1.14:8000/api/";
    public static final long GPS_TIMEOUT_MS = 8000L;
    public static final int DUPLICATE_SCAN_MINUTES = 20;
    public static final long OFFLINE_SYNC_INTERVAL_MINUTES = 15L;
    public static final long GPS_UPDATE_INTERVAL_MS = 2000L;
    public static final float GPS_GOOD_ACCURACY_M = 35.0F;
    public static final long GPS_ACQUIRE_TIMEOUT_MS = 20000L;
    public static final long GPS_BEST_FIX_MAX_AGE_MS = 10000L;
    public static final int PHOTO_MAX_DIMENSION_PX = 1024;
    public static final int PHOTO_JPEG_QUALITY = 70;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_ACCESS_TOKEN = "access_token";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_REFRESH_TOKEN = "refresh_token";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_OFFICER_ID = "officer_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_OFFICER_NAME = "officer_name";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_OFFICER_ZONE = "officer_zone";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_OFFICER_BADGE = "officer_badge";
    @org.jetbrains.annotations.NotNull()
    public static final com.mint.beatmonitor.utils.Constants INSTANCE = null;
    
    private Constants() {
        super();
    }
}