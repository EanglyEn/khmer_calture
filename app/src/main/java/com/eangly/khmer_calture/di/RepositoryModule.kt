package com.eangly.khmer_calture.di

import com.eangly.khmer_calture.data.repository.CurrentDate
import com.eangly.khmer_calture.data.repository.DataStoreFavoritesRepository
import com.eangly.khmer_calture.data.repository.FavoritesRepository
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.data.repository.SystemCurrentDate
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Tells Hilt which implementation to inject for each repository interface. One instance per app. */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindCultureRepository(impl: OfflineKhmerCultureRepository): KhmerCultureRepository

    @Binds
    @Singleton
    abstract fun bindFavoritesRepository(impl: DataStoreFavoritesRepository): FavoritesRepository

    @Binds
    abstract fun bindCurrentDate(impl: SystemCurrentDate): CurrentDate
}
