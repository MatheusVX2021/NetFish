package com.bigmatheus.netfish.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bigmatheus.netfish.data.local.entity.TransferRecord

@Dao
interface TransferRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transferRecord: TransferRecord)

    @Update
    suspend fun update(transferRecord: TransferRecord)

    @Delete
    suspend fun delete(transferRecord: TransferRecord)

    @Query("SELECT * FROM transfer_records WHERE id = :id")
    suspend fun getTransferRecordById(id: Int): TransferRecord?

    @Query("SELECT * FROM transfer_records ORDER BY date DESC")
    suspend fun getAllTransferRecords(): List<TransferRecord>

    @Query("SELECT * FROM transfer_records WHERE originBatchId = :batchId OR createdBatchId = :batchId")
    suspend fun getTransferRecordsByBatch(batchId: Int): List<TransferRecord>
}
