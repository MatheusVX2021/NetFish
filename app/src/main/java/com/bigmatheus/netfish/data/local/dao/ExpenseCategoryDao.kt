package com.bigmatheus.netfish.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bigmatheus.netfish.data.local.entity.ExpenseCategory

@Dao
interface ExpenseCategoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(category: ExpenseCategory)

    @Update
    suspend fun update(category: ExpenseCategory)

    @Delete
    suspend fun delete(category: ExpenseCategory)

    @Query("SELECT * FROM expense_categories WHERE id = :id")
    suspend fun getCategoryById(id: Int): ExpenseCategory?

    @Query("SELECT * FROM expense_categories")
    suspend fun getAllCategories(): List<ExpenseCategory>
}
