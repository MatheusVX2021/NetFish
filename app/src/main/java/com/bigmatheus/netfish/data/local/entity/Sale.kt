package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "sales",
    foreignKeys = [
        ForeignKey(
            entity = Batch::class,
            parentColumns = ["id"],
            childColumns = ["batchId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Contact::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index(value = ["batchId"]),
        Index(value = ["customerId"])
    ]
)
data class Sale(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val batchId: Int,
    val customerId: Int? = null,
    val saleDate: Long, // Timestamp
    val units: Int,
    val totalWeightKg: Double,
    val amount: Double
)
