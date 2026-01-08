package com.japygo.recipereader.presentation.gallery

import androidx.paging.PagingData
import com.japygo.recipereader.domain.model.GalleryImage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

data class GalleryState(
    val images: Flow<PagingData<GalleryImage>> = emptyFlow(),
    val isPermissionGranted: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed interface GalleryEvent {
    data object OnPermissionGranted : GalleryEvent
}
