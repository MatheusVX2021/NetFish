package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notifications")
data class Notification(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val icon: String?,
    val title: String,
    val message: String,
    val type: String, // "MANUAL" or "AUTOMATIC"
    val scheduledDate: Long,
    val clickAction: String, // Activity class name or deep link
    val isRead: Boolean = false,
)
