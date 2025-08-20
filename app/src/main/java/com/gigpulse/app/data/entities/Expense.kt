package com.gigpulse.app.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val label: String,
    val cost: Double,
    val timestamp: Long = System.currentTimeMillis()
)
