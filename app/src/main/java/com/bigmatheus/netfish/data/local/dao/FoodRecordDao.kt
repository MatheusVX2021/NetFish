package com.bigmatheus.netfish.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bigmatheus.netfish.data.local.entity.FoodRecord

@Dao
interface FoodRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(foodRecord: FoodRecord)

    @Update
    suspend fun update(foodRecord: FoodRecord)

    @Delete
    suspend fun delete(foodRecord: FoodRecord)

    @Query("SELECT * FROM food_records WHERE id = :id")
    suspend fun getFoodRecordById(id: Int): FoodRecord?

    @Query("SELECT * FROM food_records ORDER BY date DESC")
    suspend fun getAllFoodRecords(): List<FoodRecord>

    @Query("SELECT * FROM food_records WHERE pondId = :pondId ORDER BY date DESC")
    suspend fun getFoodRecordsByPond(pondId: Int): List<FoodRecord>
}
