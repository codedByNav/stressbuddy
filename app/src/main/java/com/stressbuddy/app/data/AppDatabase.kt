package com.stressbuddy.app.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.stressbuddy.app.data.dao.UserDao
import com.stressbuddy.app.data.model.User

@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
