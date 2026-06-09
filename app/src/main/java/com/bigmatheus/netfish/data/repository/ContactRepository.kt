package com.bigmatheus.netfish.data.repository

import com.bigmatheus.netfish.data.local.dao.ContactDao
import com.bigmatheus.netfish.data.local.entity.Contact

class ContactRepository(private val contactDao: ContactDao) {
    suspend fun insert(contact: Contact) = contactDao.insert(contact)
    suspend fun update(contact: Contact) = contactDao.update(contact)
    suspend fun delete(contact: Contact) = contactDao.delete(contact)
    suspend fun getContactById(id: Int) = contactDao.getContactById(id)
    suspend fun getAllContacts() = contactDao.getAllContacts()
    suspend fun getContactsByType(type: String) = contactDao.getContactsByType(type)
}
