package com.gigpulse.app.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Hotspot(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val lat: Double,
    val lng: Double
)
