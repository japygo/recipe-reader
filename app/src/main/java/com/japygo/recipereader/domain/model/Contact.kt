package com.japygo.recipereader.domain.model

data class Contact(
    val id: String,
    val name: String,
    val phoneNumber: String,
    val isBookmarked: Boolean = false
)
