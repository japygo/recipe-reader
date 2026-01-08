package com.japygo.recipereader.domain.repository

import com.japygo.recipereader.domain.model.Recipe
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {
    fun getSavedRecipes(): Flow<List<Recipe>>
}
