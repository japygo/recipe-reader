package com.japygo.recipereader.presentation.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.japygo.recipereader.core.util.KoreanChosungSearch
import com.japygo.recipereader.domain.model.Contact
import com.japygo.recipereader.domain.usecase.GetContactsUseCase
import com.japygo.recipereader.domain.usecase.ToggleBookmarkUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    private val getContactsUseCase: GetContactsUseCase,
    private val toggleBookmarkUseCase: ToggleBookmarkUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ContactsState())
    val state: StateFlow<ContactsState> = _state.asStateFlow()

    fun onEvent(event: ContactsEvent) {
        when (event) {
            is ContactsEvent.OnFetchContacts -> fetchContacts()
            is ContactsEvent.OnSearchQueryChanged -> {
                _state.update { it.copy(searchQuery = event.query) }
                filterContacts(event.query)
            }
            is ContactsEvent.OnPermissionResult -> {
                _state.update { it.copy(isPermissionGranted = event.isGranted) }
                if (event.isGranted) {
                    fetchContacts()
                }
            }
            is ContactsEvent.OnToggleBookmark -> {
                viewModelScope.launch {
                    toggleBookmarkUseCase(event.contact)
                }
            }
            is ContactsEvent.OnToggleBookmarkFilter -> {
                _state.update { it.copy(isBookmarkFilterEnabled = !it.isBookmarkFilterEnabled) }
                filterContacts(_state.value.searchQuery)
            }
        }
    }

    private fun fetchContacts() {
        viewModelScope.launch {
            getContactsUseCase()
                .onStart {
                    _state.update { it.copy(isLoading = true, error = null) }
                }
                .catch { e ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = "Failed to load contacts: ${e.message}",
                        )
                    }
                }
                .collect { contacts ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            contacts = contacts,
                            filteredContacts = filterList(
                                contacts,
                                it.searchQuery,
                                it.isBookmarkFilterEnabled,
                            ),
                        )
                    }
                }
        }
    }

    private fun filterContacts(query: String) {
        val currentContacts = _state.value.contacts
        val isBookmarkFilterEnabled = _state.value.isBookmarkFilterEnabled
        val filtered = filterList(currentContacts, query, isBookmarkFilterEnabled)
        _state.update { it.copy(filteredContacts = filtered) }
    }

    private fun filterList(
        contacts: List<Contact>,
        query: String,
        isBookmarkFilterEnabled: Boolean,
    ): List<Contact> {
        var filtered = contacts

        if (isBookmarkFilterEnabled) {
            filtered = filtered.filter { it.isBookmarked }
        }

        if (query.isBlank()) return filtered

        return filtered.filter {
            KoreanChosungSearch.match(
                query,
                it.name,
            ) || it.phoneNumber.contains(query)
        }
    }
}
