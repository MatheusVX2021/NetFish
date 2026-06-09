package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.FoodRecordDao
import com.bigmatheus.netfish.data.local.entity.FoodRecord

class FoodRecordRepository(private val foodRecordDao: FoodRecordDao) {
    suspend fun insert(foodRecord: FoodRecord) = foodRecordDao.insert(foodRecord)
    suspend fun update(foodRecord: FoodRecord) = foodRecordDao.update(foodRecord)
    suspend fun delete(foodRecord: FoodRecord) = foodRecordDao.delete(foodRecord)
    suspend fun getFoodRecordById(id: Int) = foodRecordDao.getFoodRecordById(id)
    suspend fun getAllFoodRecords() = foodRecordDao.getAllFoodRecords()
    suspend fun getFoodRecordsByPond(pondId: Int) = foodRecordDao.getFoodRecordsByPond(pondId)
}
