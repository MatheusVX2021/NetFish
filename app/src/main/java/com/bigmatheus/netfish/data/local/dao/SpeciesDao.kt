package com.bigmatheus.netfish.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.bigmatheus.netfish.data.local.entity.Species

@Dao
interface SpeciesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(species: Species)

    @Update
    suspend fun update(species: Species)

    @Delete
    suspend fun delete(species: Species)

    @Query("SELECT * FROM species WHERE id = :id")
    suspend fun getSpeciesById(id: Int): Species?

    @Query("SELECT * FROM species")
    suspend fun getAllSpecies(): List<Species>
}
