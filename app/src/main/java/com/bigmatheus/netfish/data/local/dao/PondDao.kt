package com.bigmatheus.netfish.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bigmatheus.netfish.data.local.entity.Pond

@Dao
interface PondDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(pond: Pond)

    @Update
    suspend fun update(pond: Pond)

    @Delete
    suspend fun delete(pond: Pond)

    @Query("SELECT * FROM ponds WHERE id = :id")
    suspend fun getPondById(id: Int): Pond?

    @Query("SELECT * FROM ponds")
    suspend fun getAllPonds(): List<Pond>
}
