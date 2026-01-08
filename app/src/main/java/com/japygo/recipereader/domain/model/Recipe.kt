package com.japygo.recipereader.domain.model

data class Recipe(
    val id: String,
    val name: String,
    val imageUrl: String,
    val chef: String,
    val time: String,
    val rating: String,
    val isSaved: Boolean
)
