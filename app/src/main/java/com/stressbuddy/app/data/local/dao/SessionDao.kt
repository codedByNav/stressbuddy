package com.stressbuddy.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.stressbuddy.app.data.local.entity.SessionEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {

    @Query("SELECT * FROM session_entries ORDER BY timestamp DESC")
    fun observeSessions(): Flow<List<SessionEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(entry: SessionEntryEntity)
}


