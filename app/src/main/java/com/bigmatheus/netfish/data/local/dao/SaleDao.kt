package com.bigmatheus.netfish.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bigmatheus.netfish.data.local.entity.Sale

@Dao
interface SaleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(sale: Sale)

    @Update
    suspend fun update(sale: Sale)

    @Delete
    suspend fun delete(sale: Sale)

    @Query("SELECT * FROM sales WHERE id = :id")
    suspend fun getSaleById(id: Int): Sale?

    @Query("SELECT * FROM sales ORDER BY saleDate DESC")
    suspend fun getAllSales(): List<Sale>

    @Query("SELECT * FROM sales WHERE batchId = :batchId")
    suspend fun getSalesByBatch(batchId: Int): List<Sale>

    @Query("SELECT * FROM sales WHERE customerId = :customerId")
    suspend fun getSalesByCustomer(customerId: Int): List<Sale>
}
