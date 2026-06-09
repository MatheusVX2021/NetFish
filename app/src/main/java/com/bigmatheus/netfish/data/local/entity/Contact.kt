package com.bigmatheus.netfish.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val type: String, // "CUSTOMER" or "SUPPLIER"
    val phoneNumber: String? = null,
    val addressUrl: String? = null
)
