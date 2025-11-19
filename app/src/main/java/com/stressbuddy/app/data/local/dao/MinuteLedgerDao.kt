package com.stressbuddy.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.stressbuddy.app.data.local.entity.MinuteLedgerEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MinuteLedgerDao {

    @Query("SELECT * FROM minute_ledger WHERE id = 1 LIMIT 1")
    fun observeLedger(): Flow<MinuteLedgerEntity?>

    @Query("SELECT * FROM minute_ledger WHERE id = 1 LIMIT 1")
    suspend fun getLedger(): MinuteLedgerEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLedger(ledger: MinuteLedgerEntity)

    @Update
    suspend fun updateLedger(ledger: MinuteLedgerEntity)
}


