package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.PondDao
import com.bigmatheus.netfish.data.local.entity.Pond

class PondRepository(private val pondDao: PondDao) {
    suspend fun insert(pond: Pond) = pondDao.insert(pond)
    suspend fun update(pond: Pond) = pondDao.update(pond)
    suspend fun delete(pond: Pond) = pondDao.delete(pond)
    suspend fun getPondById(id: Int) = pondDao.getPondById(id)
    suspend fun getAllPonds() = pondDao.getAllPonds()
}
