package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.SpeciesDao
import com.bigmatheus.netfish.data.local.entity.Species

class SpeciesRepository(private val speciesDao: SpeciesDao) {
    suspend fun insert(species: Species) = speciesDao.insert(species)
    suspend fun update(species: Species) = speciesDao.update(species)
    suspend fun delete(species: Species) = speciesDao.delete(species)
    suspend fun getSpeciesById(id: Int) = speciesDao.getSpeciesById(id)
    suspend fun getAllSpecies() = speciesDao.getAllSpecies()
}
