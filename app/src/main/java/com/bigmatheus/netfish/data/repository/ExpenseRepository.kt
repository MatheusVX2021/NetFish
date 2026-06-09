package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.ExpenseDao
import com.bigmatheus.netfish.data.local.entity.Expense

class ExpenseRepository(private val expenseDao: ExpenseDao) {
    suspend fun insert(expense: Expense) = expenseDao.insert(expense)
    suspend fun update(expense: Expense) = expenseDao.update(expense)
    suspend fun delete(expense: Expense) = expenseDao.delete(expense)
    suspend fun getExpenseById(id: Int) = expenseDao.getExpenseById(id)
    suspend fun getAllExpenses() = expenseDao.getAllExpenses()
    suspend fun getExpensesByCategory(categoryId: Int) = expenseDao.getExpensesByCategory(categoryId)
}
