package com.japygo.recipereader.presentation.gallery

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.japygo.recipereader.domain.usecase.GetGalleryImagesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class GalleryViewModel @Inject constructor(
    private val getGalleryImagesUseCase: GetGalleryImagesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GalleryState())
    val state: StateFlow<GalleryState> = _state.asStateFlow()

    fun onEvent(event: GalleryEvent) {
        when (event) {
            is GalleryEvent.OnPermissionGranted -> {
                fetchGalleryImages()
                _state.update { it.copy(isPermissionGranted = true) }
            }
        }
    }

    private fun fetchGalleryImages() {
        val pagedImages = getGalleryImagesUseCase()
            .cachedIn(viewModelScope)
        
        _state.update { it.copy(images = pagedImages) }
    }
}
