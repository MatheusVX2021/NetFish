package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "batches",
    foreignKeys = [
        ForeignKey(
            entity = Species::class,
            parentColumns = ["id"],
            childColumns = ["speciesId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Pond::class,
            parentColumns = ["id"],
            childColumns = ["pondId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Contact::class,
            parentColumns = ["id"],
            childColumns = ["supplierId"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Batch::class,
            parentColumns = ["id"],
            childColumns = ["originBatchId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index(value = ["speciesId"]),
        Index(value = ["pondId"]),
        Index(value = ["supplierId"]),
        Index(value = ["originBatchId"])
    ]
)
data class Batch(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val speciesId: Int,
    val pondId: Int,
    val supplierId: Int? = null,
    val originBatchId: Int? = null,
    val expenseId: Int? = null, // Linked to the initial purchase/creation cost if applicable
    val name: String,
    val initialQuantity: Int,
    val currentQuantity: Int,
    val sacrificedQuantity: Int = 0,
    val soldQuantity: Int = 0,
    val createdAt: Long, // Timestamp
    val age: Int, // months
    val averageWeight: Double
)
