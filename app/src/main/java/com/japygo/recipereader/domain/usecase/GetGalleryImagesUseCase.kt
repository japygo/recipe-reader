package com.japygo.recipereader.domain.usecase

import androidx.paging.PagingData
import com.japygo.recipereader.domain.model.GalleryImage
import com.japygo.recipereader.domain.repository.GalleryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetGalleryImagesUseCase @Inject constructor(
    private val repository: GalleryRepository
) {
    operator fun invoke(): Flow<PagingData<GalleryImage>> {
        return repository.getGalleryImages()
    }
}
