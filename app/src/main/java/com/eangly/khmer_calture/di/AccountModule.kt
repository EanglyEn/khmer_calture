package com.eangly.khmer_calture.di

import com.eangly.khmer_calture.data.account.AuthRepository
import com.eangly.khmer_calture.data.account.FirebaseAuthRepository
import com.eangly.khmer_calture.data.sync.CloudStore
import com.eangly.khmer_calture.data.sync.DataStoreSyncState
import com.eangly.khmer_calture.data.sync.FirestoreCloudStore
import com.eangly.khmer_calture.data.sync.SyncState
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Sign-in and cloud sync: one instance of each for the whole app. */
@Module
@InstallIn(SingletonComponent::class)
abstract class AccountModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: FirebaseAuthRepository): AuthRepository

    @Binds
    @Singleton
    abstract fun bindCloudStore(impl: FirestoreCloudStore): CloudStore

    @Binds
    @Singleton
    abstract fun bindSyncState(impl: DataStoreSyncState): SyncState
}
