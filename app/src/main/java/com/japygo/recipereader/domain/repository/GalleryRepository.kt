package com.japygo.recipereader.domain.repository

import androidx.paging.PagingData
import com.japygo.recipereader.domain.model.GalleryImage
import kotlinx.coroutines.flow.Flow

interface GalleryRepository {
    fun getGalleryImages(): Flow<PagingData<GalleryImage>>
}
