package com.mint.beatmonitor.data.models;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011JV\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001J\t\u0010%\u001a\u00020\u0005H\u00d6\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006&"}, d2 = {"Lcom/mint/beatmonitor/data/models/BeatLogEntry;", "", "id", "", "checkpointName", "", "zone", "scanTimestamp", "isValid", "", "invalidReason", "distanceMeters", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Double;)V", "getCheckpointName", "()Ljava/lang/String;", "getDistanceMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getId", "()I", "getInvalidReason", "()Z", "getScanTimestamp", "getZone", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Double;)Lcom/mint/beatmonitor/data/models/BeatLogEntry;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class BeatLogEntry {
    @com.google.gson.annotations.SerializedName(value = "id")
    private final int id = 0;
    @com.google.gson.annotations.SerializedName(value = "checkpoint_name")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String checkpointName = null;
    @com.google.gson.annotations.SerializedName(value = "zone")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String zone = null;
    @com.google.gson.annotations.SerializedName(value = "scan_timestamp")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String scanTimestamp = null;
    @com.google.gson.annotations.SerializedName(value = "is_valid")
    private final boolean isValid = false;
    @com.google.gson.annotations.SerializedName(value = "invalid_reason")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String invalidReason = null;
    @com.google.gson.annotations.SerializedName(value = "distance_meters")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double distanceMeters = null;
    
    public BeatLogEntry(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String checkpointName, @org.jetbrains.annotations.NotNull()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    java.lang.String scanTimestamp, boolean isValid, @org.jetbrains.annotations.NotNull()
    java.lang.String invalidReason, @org.jetbrains.annotations.Nullable()
    java.lang.Double distanceMeters) {
        super();
    }
    
    public final int getId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCheckpointName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getZone() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getScanTimestamp() {
        return null;
    }
    
    public final boolean isValid() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getInvalidReason() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getDistanceMeters() {
        return null;
    }
    
    public final int component1() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.mint.beatmonitor.data.models.BeatLogEntry copy(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String checkpointName, @org.jetbrains.annotations.NotNull()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    java.lang.String scanTimestamp, boolean isValid, @org.jetbrains.annotations.NotNull()
    java.lang.String invalidReason, @org.jetbrains.annotations.Nullable()
    java.lang.Double distanceMeters) {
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