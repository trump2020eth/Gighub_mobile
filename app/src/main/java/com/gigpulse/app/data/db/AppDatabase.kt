package com.gigpulse.app.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.gigpulse.app.data.dao.*
import com.gigpulse.app.data.entities.*

@Database(
    entities = [Earning::class, Expense::class, Hotspot::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun earningDao(): EarningDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun hotspotDao(): HotspotDao
}
