package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.UserDao
import com.bigmatheus.netfish.data.local.entity.User

class UserRepository(private val userDao: UserDao) {
    suspend fun insert(user: User) = userDao.insert(user)
    suspend fun update(user: User) = userDao.update(user)
    suspend fun delete(user: User) = userDao.delete(user)
    suspend fun getUserById(id: Int) = userDao.getUserById(id)
    suspend fun getAllUsers() = userDao.getAllUsers()
}
