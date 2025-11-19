package com.stressbuddy.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val email: String? = null,
    val phone: String? = null,
    val password: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "minute_ledger")
data class MinuteLedgerEntity(
    @PrimaryKey val id: Int = 1,
    val trialMinutesRemaining: Int,
    val paidMinutes: Int,
    val referralMinutes: Int,
    val subscriptionTier: String? = null,
    val updatedAt: Long = System.currentTimeMillis()
) {
    val totalMinutes: Int
        get() = trialMinutesRemaining + paidMinutes + referralMinutes
}

@Entity(tableName = "session_entries")
data class SessionEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val transcript: String,
    val reflection: String,
    val moodTag: String,
    val minutesSpent: Int
)

@Entity(tableName = "referral_rewards")
data class ReferralRewardEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val code: String,
    val minutesAwarded: Int,
    val createdAt: Long = System.currentTimeMillis(),
    val redeemed: Boolean = false
)


