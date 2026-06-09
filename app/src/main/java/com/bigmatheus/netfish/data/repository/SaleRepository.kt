package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.SaleDao
import com.bigmatheus.netfish.data.local.entity.Sale

class SaleRepository(private val saleDao: SaleDao) {
    suspend fun insert(sale: Sale) = saleDao.insert(sale)
    suspend fun update(sale: Sale) = saleDao.update(sale)
    suspend fun delete(sale: Sale) = saleDao.delete(sale)
    suspend fun getSaleById(id: Int) = saleDao.getSaleById(id)
    suspend fun getAllSales() = saleDao.getAllSales()
    suspend fun getSalesByBatch(batchId: Int) = saleDao.getSalesByBatch(batchId)
    suspend fun getSalesByCustomer(customerId: Int) = saleDao.getSalesByCustomer(customerId)
}
