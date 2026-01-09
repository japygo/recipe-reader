package com.japygo.recipereader.data.repository

import com.japygo.recipereader.data.dao.ContactDao
import com.japygo.recipereader.data.datasource.ContactDataSource
import com.japygo.recipereader.data.entity.ContactEntity
import com.japygo.recipereader.domain.model.Contact
import com.japygo.recipereader.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ContactRepositoryImpl @Inject constructor(
    private val contactDataSource: ContactDataSource,
    private val contactDao: ContactDao,
) : ContactRepository {

    override fun getContacts(): Flow<List<Contact>> {
        val systemContactsFlow = flow { emit(contactDataSource.getContacts()) }
        val bookmarkedContactsFlow = contactDao.getBookmarkedContacts()

        return kotlinx.coroutines.flow.combine(
            systemContactsFlow,
            bookmarkedContactsFlow,
        ) { systemContacts, bookmarkedEntities ->
            val bookmarkedIds = bookmarkedEntities.map { it.id }.toSet()

            systemContacts.map { contact ->
                contact.copy(isBookmarked = bookmarkedIds.contains(contact.id))
            }.sortedBy { it.name }
        }
    }

    override suspend fun addBookmark(contact: Contact) {
        contactDao.insertContact(
            ContactEntity(
                id = contact.id,
                name = contact.name,
                phoneNumber = contact.phoneNumber,
            ),
        )
    }

    override suspend fun removeBookmark(contactId: String) {
        contactDao.deleteContactById(contactId)
    }
}
