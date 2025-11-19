package com.stressbuddy.app.data

import com.stressbuddy.app.data.local.entity.MinuteLedgerEntity
import com.stressbuddy.app.data.local.entity.ReferralRewardEntity
import com.stressbuddy.app.data.local.entity.SessionEntryEntity
import kotlinx.coroutines.flow.Flow

data class MinutePlan(
    val id: String,
    val label: String,
    val minutes: Int,
    val priceInInr: Int,
    val type: PlanType,
    val description: String
)

enum class PlanType { SAMPLE, ONE_TIME, SUBSCRIPTION }

interface StressBuddyRepository {
    suspend fun authenticate(identifier: String, password: String): Boolean
    fun observeLedger(): Flow<MinuteLedgerEntity?>
    fun observeSessions(): Flow<List<SessionEntryEntity>>
    fun observeReferralRewards(): Flow<List<ReferralRewardEntity>>
    suspend fun addSession(transcript: String, reflection: String, mood: String, minutesSpent: Int)
    suspend fun updateLedgerConsumption(minutesSpent: Int)
    suspend fun grantReferralMinutes(minutes: Int, code: String)
    suspend fun refreshSeedData()
    fun getMinutePlans(): List<MinutePlan>
}


