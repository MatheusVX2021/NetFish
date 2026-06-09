package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "food_records",
    foreignKeys = [
        ForeignKey(
            entity = Pond::class,
            parentColumns = ["id"],
            childColumns = ["pondId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Food::class,
            parentColumns = ["id"],
            childColumns = ["foodId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["pondId"]),
        Index(value = ["foodId"])
    ]
)
data class FoodRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val pondId: Int,
    val foodId: Int,
    val date: Long, // Timestamp
    val quantity: Double
)
