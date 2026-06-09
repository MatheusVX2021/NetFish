package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.TransferRecordDao
import com.bigmatheus.netfish.data.local.entity.TransferRecord

class TransferRecordRepository(private val transferRecordDao: TransferRecordDao) {
    suspend fun insert(transferRecord: TransferRecord) = transferRecordDao.insert(transferRecord)
    suspend fun update(transferRecord: TransferRecord) = transferRecordDao.update(transferRecord)
    suspend fun delete(transferRecord: TransferRecord) = transferRecordDao.delete(transferRecord)
    suspend fun getTransferRecordById(id: Int) = transferRecordDao.getTransferRecordById(id)
    suspend fun getAllTransferRecords() = transferRecordDao.getAllTransferRecords()
    suspend fun getTransferRecordsByBatch(batchId: Int) = transferRecordDao.getTransferRecordsByBatch(batchId)
}
