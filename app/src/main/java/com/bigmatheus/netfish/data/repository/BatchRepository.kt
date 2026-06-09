package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.BatchDao
import com.bigmatheus.netfish.data.local.entity.Batch

class BatchRepository(private val batchDao: BatchDao) {
    suspend fun insert(batch: Batch) = batchDao.insert(batch)
    suspend fun update(batch: Batch) = batchDao.update(batch)
    suspend fun delete(batch: Batch) = batchDao.delete(batch)
    suspend fun getBatchById(id: Int) = batchDao.getBatchById(id)
    suspend fun getAllBatches() = batchDao.getAllBatches()
    suspend fun getBatchesByPond(pondId: Int) = batchDao.getBatchesByPond(pondId)
    suspend fun getDerivedBatches(originBatchId: Int) = batchDao.getDerivedBatches(originBatchId)
}
