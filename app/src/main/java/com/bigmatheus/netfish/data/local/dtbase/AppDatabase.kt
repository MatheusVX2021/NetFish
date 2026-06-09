package com.bigmatheus.netfish.data.local.dtbase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.bigmatheus.netfish.data.local.dao.*
import com.bigmatheus.netfish.data.local.entity.*

@Database(
    entities = [
        User::class,
        Species::class,
        Notification::class,
        Pond::class,
        ExpenseCategory::class,
        Expense::class,
        Contact::class,
        Batch::class,
        Food::class,
        Sale::class,
        FoodRecord::class,
        TransferRecord::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun speciesDao(): SpeciesDao
    abstract fun notificationDao(): NotificationDao
    abstract fun pondDao(): PondDao
    abstract fun expenseCategoryDao(): ExpenseCategoryDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun contactDao(): ContactDao
    abstract fun batchDao(): BatchDao
    abstract fun foodDao(): FoodDao
    abstract fun saleDao(): SaleDao
    abstract fun foodRecordDao(): FoodRecordDao
    abstract fun transferRecordDao(): TransferRecordDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "netfish_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
