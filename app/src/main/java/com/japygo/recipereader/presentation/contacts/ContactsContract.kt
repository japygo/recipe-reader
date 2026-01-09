package com.japygo.recipereader.presentation.contacts

import androidx.compose.runtime.Stable
import com.japygo.recipereader.domain.model.Contact

@Stable
data class ContactsState(
    val contacts: List<Contact> = emptyList(),
    val filteredContacts: List<Contact> = emptyList(), // For search results
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val isPermissionGranted: Boolean = false,
    val isBookmarkFilterEnabled: Boolean = false,
)

sealed interface ContactsEvent {
    data object OnFetchContacts : ContactsEvent
    data class OnSearchQueryChanged(val query: String) : ContactsEvent
    data class OnPermissionResult(val isGranted: Boolean) : ContactsEvent
    data class OnToggleBookmark(val contact: Contact) : ContactsEvent
    data object OnToggleBookmarkFilter : ContactsEvent
}
