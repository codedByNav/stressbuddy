package com.stressbuddy.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.stressbuddy.app.data.local.entity.ReferralRewardEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ReferralDao {

    @Query("SELECT * FROM referral_rewards ORDER BY createdAt DESC")
    fun observeRewards(): Flow<List<ReferralRewardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReward(reward: ReferralRewardEntity)
}


