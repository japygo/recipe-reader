package com.japygo.recipereader.presentation.recipe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.japygo.recipereader.domain.usecase.GetSavedRecipesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecipeListViewModel @Inject constructor(
    private val getSavedRecipesUseCase: GetSavedRecipesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(RecipeListState())
    val state: StateFlow<RecipeListState> = _state.asStateFlow()

    init {
        onEvent(RecipeListEvent.OnFetchRecipes)
    }

    fun onEvent(event: RecipeListEvent) {
        when (event) {
            RecipeListEvent.OnFetchRecipes -> fetchRecipes()
        }
    }

    private fun fetchRecipes() {
        viewModelScope.launch {
            getSavedRecipesUseCase()
                .onStart { 
                    _state.update { it.copy(isLoading = true, error = null) }
                }
                .catch { e ->
                    _state.update { 
                        it.copy(
                            isLoading = false,
                            error = "Failed to load recipes: ${e.message}"
                        )
                    }
                }
                .collect { recipeList ->
                    _state.update { 
                        it.copy(
                            isLoading = false,
                            recipes = recipeList
                        )
                    }
                }
        }
    }
}
