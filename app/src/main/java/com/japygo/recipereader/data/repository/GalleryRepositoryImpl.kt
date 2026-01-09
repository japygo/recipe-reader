package com.japygo.recipereader.data.repository

import android.content.Context
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.japygo.recipereader.data.datasource.GalleryPagingSource
import com.japygo.recipereader.domain.model.GalleryImage
import com.japygo.recipereader.domain.repository.GalleryRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GalleryRepositoryImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : GalleryRepository {

    override fun getGalleryImages(): Flow<PagingData<GalleryImage>> {
        return Pager(
            config = PagingConfig(
                pageSize = 60,
                enablePlaceholders = false,
                initialLoadSize = 60,
            ),
            pagingSourceFactory = { GalleryPagingSource(context) },
        ).flow
    }
}
