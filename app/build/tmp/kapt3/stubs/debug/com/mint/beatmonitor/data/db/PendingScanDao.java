package com.mint.beatmonitor.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\'J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0014\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0015"}, d2 = {"Lcom/mint/beatmonitor/data/db/PendingScanDao;", "", "deleteSynced", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingCount", "Landroidx/lifecycle/LiveData;", "", "getPendingScans", "", "Lcom/mint/beatmonitor/data/db/PendingScan;", "insert", "", "scan", "(Lcom/mint/beatmonitor/data/db/PendingScan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markFailed", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markPermanentlyFailed", "markSynced", "resetFailed", "app_debug"})
@androidx.room.Dao()
public abstract interface PendingScanDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.mint.beatmonitor.data.db.PendingScan scan, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM pending_scans WHERE syncStatus IN (\'PENDING\', \'FAILED\')")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPendingScans(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.mint.beatmonitor.data.db.PendingScan>> $completion);
    
    @androidx.room.Query(value = "UPDATE pending_scans SET syncStatus = \'SYNCED\' WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markSynced(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE pending_scans SET syncStatus = \'FAILED\' WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markFailed(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE pending_scans SET syncStatus = \'PERMANENT_FAILURE\' WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markPermanentlyFailed(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE pending_scans SET syncStatus = \'PENDING\' WHERE syncStatus = \'FAILED\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object resetFailed(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM pending_scans WHERE syncStatus IN (\'PENDING\', \'FAILED\')")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.lang.Integer> getPendingCount();
    
    @androidx.room.Query(value = "DELETE FROM pending_scans WHERE syncStatus = \'SYNCED\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteSynced(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}