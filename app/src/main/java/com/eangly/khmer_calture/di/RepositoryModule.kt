package com.eangly.khmer_calture.di

import com.eangly.khmer_calture.data.music.MusicRepository
import com.eangly.khmer_calture.data.music.YouTubeMusicRepository
import com.eangly.khmer_calture.data.repository.CurrentDate
import com.eangly.khmer_calture.data.repository.DataStoreProgressRepository
import com.eangly.khmer_calture.data.repository.ProgressRepository
import com.eangly.khmer_calture.data.repository.DataStoreRecentlyViewedRepository
import com.eangly.khmer_calture.data.repository.RecentlyViewedRepository
import com.eangly.khmer_calture.data.repository.DataStoreSettingsRepository
import com.eangly.khmer_calture.data.repository.DataStoreWishlistRepository
import com.eangly.khmer_calture.data.repository.WishlistRepository
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import com.eangly.khmer_calture.data.repository.OfflineKhmerCultureRepository
import com.eangly.khmer_calture.data.repository.SettingsRepository
import com.eangly.khmer_calture.data.repository.SystemCurrentDate
import com.eangly.khmer_calture.reminders.FestivalReminders
import com.eangly.khmer_calture.reminders.WorkManagerFestivalReminders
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
    abstract fun bindWishlistRepository(impl: DataStoreWishlistRepository): WishlistRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(impl: DataStoreSettingsRepository): SettingsRepository

    @Binds
    @Singleton
    abstract fun bindMusicRepository(impl: YouTubeMusicRepository): MusicRepository

    @Binds
    abstract fun bindCurrentDate(impl: SystemCurrentDate): CurrentDate

    @Binds
    abstract fun bindFestivalReminders(impl: WorkManagerFestivalReminders): FestivalReminders

    @Binds
    @Singleton
    abstract fun bindRecentlyViewedRepository(impl: DataStoreRecentlyViewedRepository): RecentlyViewedRepository

    @Binds
    @Singleton
    abstract fun bindProgressRepository(impl: DataStoreProgressRepository): ProgressRepository
}
