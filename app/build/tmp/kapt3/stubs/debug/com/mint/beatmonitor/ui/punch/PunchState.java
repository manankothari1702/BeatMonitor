package com.mint.beatmonitor.ui.punch;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\n\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u00a8\u0006\u0017"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState;", "", "()V", "CapturingSelfie", "CheckedIn", "Failed", "Idle", "ReacquiringGps", "Rejected", "SavedOffline", "Submitting", "TooFar", "WaitingForTag", "Lcom/mint/beatmonitor/ui/punch/PunchState$CapturingSelfie;", "Lcom/mint/beatmonitor/ui/punch/PunchState$CheckedIn;", "Lcom/mint/beatmonitor/ui/punch/PunchState$Failed;", "Lcom/mint/beatmonitor/ui/punch/PunchState$Idle;", "Lcom/mint/beatmonitor/ui/punch/PunchState$ReacquiringGps;", "Lcom/mint/beatmonitor/ui/punch/PunchState$Rejected;", "Lcom/mint/beatmonitor/ui/punch/PunchState$SavedOffline;", "Lcom/mint/beatmonitor/ui/punch/PunchState$Submitting;", "Lcom/mint/beatmonitor/ui/punch/PunchState$TooFar;", "Lcom/mint/beatmonitor/ui/punch/PunchState$WaitingForTag;", "app_debug"})
public abstract class PunchState {
    
    private PunchState() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$CapturingSelfie;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "()V", "app_debug"})
    public static final class CapturingSelfie extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        public static final com.mint.beatmonitor.ui.punch.PunchState.CapturingSelfie INSTANCE = null;
        
        private CapturingSelfie() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t\u00a8\u0006\u0019"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$CheckedIn;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "checkpointName", "", "time", "distanceMeters", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getCheckpointName", "()Ljava/lang/String;", "getDistanceMeters", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTime", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/mint/beatmonitor/ui/punch/PunchState$CheckedIn;", "equals", "", "other", "", "hashCode", "toString", "app_debug"})
    public static final class CheckedIn extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String checkpointName = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String time = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer distanceMeters = null;
        
        public CheckedIn(@org.jetbrains.annotations.NotNull()
        java.lang.String checkpointName, @org.jetbrains.annotations.NotNull()
        java.lang.String time, @org.jetbrains.annotations.Nullable()
        java.lang.Integer distanceMeters) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCheckpointName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTime() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getDistanceMeters() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.mint.beatmonitor.ui.punch.PunchState.CheckedIn copy(@org.jetbrains.annotations.NotNull()
        java.lang.String checkpointName, @org.jetbrains.annotations.NotNull()
        java.lang.String time, @org.jetbrains.annotations.Nullable()
        java.lang.Integer distanceMeters) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$Failed;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class Failed extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String message = null;
        
        public Failed(@org.jetbrains.annotations.NotNull()
        java.lang.String message) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMessage() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.mint.beatmonitor.ui.punch.PunchState.Failed copy(@org.jetbrains.annotations.NotNull()
        java.lang.String message) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$Idle;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "()V", "app_debug"})
    public static final class Idle extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        public static final com.mint.beatmonitor.ui.punch.PunchState.Idle INSTANCE = null;
        
        private Idle() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$ReacquiringGps;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "()V", "app_debug"})
    public static final class ReacquiringGps extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        public static final com.mint.beatmonitor.ui.punch.PunchState.ReacquiringGps INSTANCE = null;
        
        private ReacquiringGps() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$Rejected;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "title", "", "message", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class Rejected extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String title = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String message = null;
        
        public Rejected(@org.jetbrains.annotations.NotNull()
        java.lang.String title, @org.jetbrains.annotations.NotNull()
        java.lang.String message) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTitle() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMessage() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.mint.beatmonitor.ui.punch.PunchState.Rejected copy(@org.jetbrains.annotations.NotNull()
        java.lang.String title, @org.jetbrains.annotations.NotNull()
        java.lang.String message) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$SavedOffline;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "()V", "app_debug"})
    public static final class SavedOffline extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        public static final com.mint.beatmonitor.ui.punch.PunchState.SavedOffline INSTANCE = null;
        
        private SavedOffline() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$Submitting;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "()V", "app_debug"})
    public static final class Submitting extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        public static final com.mint.beatmonitor.ui.punch.PunchState.Submitting INSTANCE = null;
        
        private Submitting() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$TooFar;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "distanceMeters", "", "(Ljava/lang/Integer;)V", "getDistanceMeters", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/mint/beatmonitor/ui/punch/PunchState$TooFar;", "equals", "", "other", "", "hashCode", "toString", "", "app_debug"})
    public static final class TooFar extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer distanceMeters = null;
        
        public TooFar(@org.jetbrains.annotations.Nullable()
        java.lang.Integer distanceMeters) {
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getDistanceMeters() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.mint.beatmonitor.ui.punch.PunchState.TooFar copy(@org.jetbrains.annotations.Nullable()
        java.lang.Integer distanceMeters) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchState$WaitingForTag;", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "()V", "app_debug"})
    public static final class WaitingForTag extends com.mint.beatmonitor.ui.punch.PunchState {
        @org.jetbrains.annotations.NotNull()
        public static final com.mint.beatmonitor.ui.punch.PunchState.WaitingForTag INSTANCE = null;
        
        private WaitingForTag() {
        }
    }
}