package com.japygo.recipereader.domain.usecase

import com.japygo.recipereader.domain.model.Contact
import com.japygo.recipereader.domain.repository.ContactRepository
import javax.inject.Inject

class ToggleBookmarkUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    suspend operator fun invoke(contact: Contact) {
        if (contact.isBookmarked) {
            repository.removeBookmark(contact.id)
        } else {
            repository.addBookmark(contact)
        }
    }
}
