package com.japygo.recipereader.presentation.recipe

import com.japygo.recipereader.domain.model.Recipe

data class RecipeListState(
    val recipes: List<Recipe> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

sealed interface RecipeListEvent {
    data object OnFetchRecipes : RecipeListEvent
}
