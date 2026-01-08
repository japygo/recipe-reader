package com.japygo.recipereader.domain.model

import android.net.Uri
import androidx.compose.runtime.Stable

@Stable
data class GalleryImage(
    val id: Long,
    val uri: Uri,
    val name: String,
    val dateTaken: Long,
    val size: Long,
)
