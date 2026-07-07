package com.mint.beatmonitor.data.models;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006!"}, d2 = {"Lcom/mint/beatmonitor/data/models/BeatLogRequest;", "", "tag_uid", "", "scan_timestamp", "gps_latitude", "", "gps_longitude", "device_id", "was_offline", "", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Z)V", "getDevice_id", "()Ljava/lang/String;", "getGps_latitude", "()D", "getGps_longitude", "getScan_timestamp", "getTag_uid", "getWas_offline", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class BeatLogRequest {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String tag_uid = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String scan_timestamp = null;
    private final double gps_latitude = 0.0;
    private final double gps_longitude = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String device_id = null;
    private final boolean was_offline = false;
    
    public BeatLogRequest(@org.jetbrains.annotations.NotNull()
    java.lang.String tag_uid, @org.jetbrains.annotations.NotNull()
    java.lang.String scan_timestamp, double gps_latitude, double gps_longitude, @org.jetbrains.annotations.NotNull()
    java.lang.String device_id, boolean was_offline) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTag_uid() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getScan_timestamp() {
        return null;
    }
    
    public final double getGps_latitude() {
        return 0.0;
    }
    
    public final double getGps_longitude() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDevice_id() {
        return null;
    }
    
    public final boolean getWas_offline() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final double component3() {
        return 0.0;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    public final boolean component6() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.mint.beatmonitor.data.models.BeatLogRequest copy(@org.jetbrains.annotations.NotNull()
    java.lang.String tag_uid, @org.jetbrains.annotations.NotNull()
    java.lang.String scan_timestamp, double gps_latitude, double gps_longitude, @org.jetbrains.annotations.NotNull()
    java.lang.String device_id, boolean was_offline) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}