package com.bigmatheus.netfish.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bigmatheus.netfish.data.local.entity.Batch

@Dao
interface BatchDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(batch: Batch)

    @Update
    suspend fun update(batch: Batch)

    @Delete
    suspend fun delete(batch: Batch)

    @Query("SELECT * FROM batches WHERE id = :id")
    suspend fun getBatchById(id: Int): Batch?

    @Query("SELECT * FROM batches ORDER BY createdAt DESC")
    suspend fun getAllBatches(): List<Batch>

    @Query("SELECT * FROM batches WHERE pondId = :pondId")
    suspend fun getBatchesByPond(pondId: Int): List<Batch>

    @Query("SELECT * FROM batches WHERE originBatchId = :originBatchId")
    suspend fun getDerivedBatches(originBatchId: Int): List<Batch>
}
