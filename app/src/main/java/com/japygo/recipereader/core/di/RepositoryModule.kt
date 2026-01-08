package com.japygo.recipereader.core.di

import com.japygo.recipereader.data.repository.RecipeRepositoryImpl
import com.japygo.recipereader.data.repository.ContactRepositoryImpl
import com.japygo.recipereader.domain.repository.RecipeRepository
import com.japygo.recipereader.domain.repository.ContactRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindRecipeRepository(
        recipeRepositoryImpl: RecipeRepositoryImpl
    ): RecipeRepository

    @Binds
    @Singleton
    abstract fun bindContactRepository(
        contactRepositoryImpl: ContactRepositoryImpl
    ): ContactRepository
}
