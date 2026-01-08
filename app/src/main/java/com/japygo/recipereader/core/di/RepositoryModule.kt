package com.japygo.recipereader.core.di

import com.japygo.recipereader.data.repository.ContactRepositoryImpl
import com.japygo.recipereader.data.repository.GalleryRepositoryImpl
import com.japygo.recipereader.data.repository.RecipeRepositoryImpl
import com.japygo.recipereader.domain.repository.ContactRepository
import com.japygo.recipereader.domain.repository.GalleryRepository
import com.japygo.recipereader.domain.repository.RecipeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    @Singleton
    fun bindRecipeRepository(
        recipeRepositoryImpl: RecipeRepositoryImpl,
    ): RecipeRepository

    @Binds
    @Singleton
    fun bindContactRepository(
        contactRepositoryImpl: ContactRepositoryImpl,
    ): ContactRepository

    @Binds
    @Singleton
    fun bindGalleryRepository(
        galleryRepositoryImpl: GalleryRepositoryImpl,
    ): GalleryRepository
}
