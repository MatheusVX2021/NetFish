package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.ExpenseCategoryDao
import com.bigmatheus.netfish.data.local.entity.ExpenseCategory

class ExpenseCategoryRepository(private val expenseCategoryDao: ExpenseCategoryDao) {
    suspend fun insert(category: ExpenseCategory) = expenseCategoryDao.insert(category)
    suspend fun update(category: ExpenseCategory) = expenseCategoryDao.update(category)
    suspend fun delete(category: ExpenseCategory) = expenseCategoryDao.delete(category)
    suspend fun getCategoryById(id: Int) = expenseCategoryDao.getCategoryById(id)
    suspend fun getAllCategories() = expenseCategoryDao.getAllCategories()
}
