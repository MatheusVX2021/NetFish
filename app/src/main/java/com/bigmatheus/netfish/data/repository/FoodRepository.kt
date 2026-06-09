package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.FoodDao
import com.bigmatheus.netfish.data.local.entity.Food

class FoodRepository(private val foodDao: FoodDao) {
    suspend fun insert(food: Food) = foodDao.insert(food)
    suspend fun update(food: Food) = foodDao.update(food)
    suspend fun delete(food: Food) = foodDao.delete(food)
    suspend fun getFoodById(id: Int) = foodDao.getFoodById(id)
    suspend fun getAllFood() = foodDao.getAllFood()
    suspend fun getFoodByType(type: String) = foodDao.getFoodByType(type)
}
