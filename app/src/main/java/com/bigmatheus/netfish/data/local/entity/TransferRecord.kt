package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "transfer_records",
    foreignKeys = [
        ForeignKey(
            entity = Batch::class,
            parentColumns = ["id"],
            childColumns = ["originBatchId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Batch::class,
            parentColumns = ["id"],
            childColumns = ["createdBatchId"],
            onDelete = ForeignKey.SET_NULL
        ),
        ForeignKey(
            entity = Pond::class,
            parentColumns = ["id"],
            childColumns = ["originPondId"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = Pond::class,
            parentColumns = ["id"],
            childColumns = ["destinationPondId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["originBatchId"]),
        Index(value = ["createdBatchId"]),
        Index(value = ["originPondId"]),
        Index(value = ["destinationPondId"])
    ]
)
data class TransferRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val originBatchId: Int,
    val createdBatchId: Int? = null,
    val originPondId: Int,
    val destinationPondId: Int,
    val units: Int,
    val date: Long // Timestamp
)
