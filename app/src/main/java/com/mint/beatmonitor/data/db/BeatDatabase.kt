package com.mint.beatmonitor.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PendingScan::class], version = 2, exportSchema = false)
abstract class BeatDatabase : RoomDatabase() {
    abstract fun pendingScanDao(): PendingScanDao

    companion object {
        @Volatile private var INSTANCE: BeatDatabase? = null

        fun getInstance(context: Context): BeatDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    BeatDatabase::class.java,
                    "beat_monitor_db"
                )
                    // W5: Wipe and recreate DB on schema version bump — pending scans are
                    // transient data so data loss here is acceptable over a hard crash
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
