package com.japygo.recipereader.domain.usecase

import com.japygo.recipereader.domain.model.Recipe
import com.japygo.recipereader.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSavedRecipesUseCase @Inject constructor(
    private val repository: RecipeRepository
) {
    operator fun invoke(): Flow<List<Recipe>> {
        return repository.getSavedRecipes()
    }
}
