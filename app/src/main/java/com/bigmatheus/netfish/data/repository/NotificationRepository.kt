package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.NotificationDao
import com.bigmatheus.netfish.data.local.entity.Notification

class NotificationRepository(private val notificationDao: NotificationDao) {
    suspend fun insert(notification: Notification) = notificationDao.insert(notification)
    suspend fun update(notification: Notification) = notificationDao.update(notification)
    suspend fun delete(notification: Notification) = notificationDao.delete(notification)
    suspend fun getNotificationById(id: Int) = notificationDao.getNotificationById(id)
    suspend fun getAllNotifications() = notificationDao.getAllNotifications()
}
