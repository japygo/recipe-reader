package com.japygo.recipereader.domain.repository

import com.japygo.recipereader.domain.model.Contact
import kotlinx.coroutines.flow.Flow

interface ContactRepository {
    fun getContacts(): Flow<List<Contact>>
    suspend fun addBookmark(contact: Contact)
    suspend fun removeBookmark(contactId: String)
}
