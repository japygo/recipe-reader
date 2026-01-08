package com.japygo.recipereader.data.repository

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.core.net.toUri
import com.japygo.recipereader.domain.model.Recipe
import com.japygo.recipereader.domain.repository.RecipeRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class RecipeRepositoryImpl @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : RecipeRepository {

    companion object {
        const val AUTHORITY = "com.survivalcoding.gangnam2kiandroidstudy.provider"
        const val TABLE_NAME = "bookmark"
        val URI: Uri = "content://$AUTHORITY/$TABLE_NAME".toUri()
    }

    override fun getSavedRecipes(): Flow<List<Recipe>> = flow {
        val recipeList = mutableListOf<Recipe>()
        try {
            val cursor = context.contentResolver.query(
                URI,
                null,
                null,
                null,
                null,
            )

            cursor?.use {
                while (it.moveToNext()) {
                    val id = it.getString(it.getColumnIndexOrThrow("id"))
                    val name = it.getString(it.getColumnIndexOrThrow("name"))
                    val imageUrl = it.getString(it.getColumnIndexOrThrow("image_url"))
                    val chef = it.getString(it.getColumnIndexOrThrow("chef"))
                    val time = it.getString(it.getColumnIndexOrThrow("time"))
                    val rating = it.getString(it.getColumnIndexOrThrow("rating"))
                    val isSaved = it.getInt(it.getColumnIndexOrThrow("is_saved")) == 1

                    recipeList.add(
                        Recipe(
                            id = id,
                            name = name,
                            imageUrl = imageUrl,
                            chef = chef,
                            time = time,
                            rating = rating,
                            isSaved = isSaved,
                        ),
                    )
                }
            }
        } catch (e: Exception) {
            Log.e("RecipeRepository", "Error fetching recipes", e)
        }
        emit(recipeList)
    }.flowOn(Dispatchers.IO)
}
