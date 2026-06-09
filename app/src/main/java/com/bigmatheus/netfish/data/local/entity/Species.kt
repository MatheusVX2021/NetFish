package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "species")
data class Species(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val commercialAge: String,
    val commercialWeight: Double,
    val image: String? = null
)
