package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "food",
    foreignKeys = [
        ForeignKey(
            entity = Contact::class,
            parentColumns = ["id"],
            childColumns = ["supplierId"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Expense::class,
            parentColumns = ["id"],
            childColumns = ["expenseId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index(value = ["supplierId"]),
        Index(value = ["expenseId"])
    ]
)
data class Food(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val supplierId: Int? = null,
    val expenseId: Int? = null,
    val weightKg: Double,
    val type: String // "F1", "F2", "F3", "F4"
)
