package com.gigpulse.app.data.dao

import androidx.room.*
import com.gigpulse.app.data.entities.*
import kotlinx.coroutines.flow.Flow

@Dao
interface EarningDao {
    @Insert suspend fun insert(e: Earning)
    @Query("SELECT * FROM Earning ORDER BY timestamp DESC")
    fun all(): Flow<List<Earning>>
}

@Dao
interface ExpenseDao {
    @Insert suspend fun insert(e: Expense)
    @Query("SELECT * FROM Expense ORDER BY timestamp DESC")
    fun all(): Flow<List<Expense>>
}

@Dao
interface HotspotDao {
    @Insert suspend fun insert(h: Hotspot)
    @Query("SELECT * FROM Hotspot")
    fun all(): Flow<List<Hotspot>>
}
