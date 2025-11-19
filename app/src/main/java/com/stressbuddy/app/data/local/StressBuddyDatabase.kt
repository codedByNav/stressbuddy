package com.stressbuddy.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.stressbuddy.app.data.local.dao.MinuteLedgerDao
import com.stressbuddy.app.data.local.dao.ReferralDao
import com.stressbuddy.app.data.local.dao.SessionDao
import com.stressbuddy.app.data.local.dao.UserDao
import com.stressbuddy.app.data.local.entity.MinuteLedgerEntity
import com.stressbuddy.app.data.local.entity.ReferralRewardEntity
import com.stressbuddy.app.data.local.entity.SessionEntryEntity
import com.stressbuddy.app.data.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class,
        MinuteLedgerEntity::class,
        SessionEntryEntity::class,
        ReferralRewardEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class StressBuddyDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun minuteLedgerDao(): MinuteLedgerDao
    abstract fun sessionDao(): SessionDao
    abstract fun referralDao(): ReferralDao
}


