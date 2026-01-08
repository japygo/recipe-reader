package com.japygo.recipereader.domain.usecase

import com.japygo.recipereader.domain.model.Contact
import com.japygo.recipereader.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetContactsUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    operator fun invoke(): Flow<List<Contact>> {
        return repository.getContacts()
    }
}
