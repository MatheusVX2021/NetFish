package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ponds")
data class Pond(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val volume: Double,
    val depth: Double,
    val image: String? = null,
    val status: String // e.g., "ACTIVE", "INACTIVE", "MAINTENANCE"
)
