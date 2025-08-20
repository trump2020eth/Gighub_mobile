package com.gigpulse.app.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Earning(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val platform: String,
    val amount: Double,
    val timestamp: Long = System.currentTimeMillis()
)
