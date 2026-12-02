package com.eangly.khmer_calture.di

import android.content.Context
import coil.ImageLoader
import coil.disk.DiskCache
import coil.memory.MemoryCache
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ImageModule {

    /** Identifies the app to image servers (YouTube thumbnails, Google profile photos). */
    private const val USER_AGENT = "KhmerCultureApp/1.0 (Android; educational app)"

    /**
     * One image loader for the whole app (Coil works best with a single instance: shared memory
     * and disk caches). Item photos are built into the app (file:///android_asset/photos/); the
     * disk cache holds online images such as YouTube thumbnails.
     */
    @Provides
    @Singleton
    fun provideImageLoader(@ApplicationContext context: Context): ImageLoader =
        ImageLoader.Builder(context)
            .okHttpClient {
                OkHttpClient.Builder()
                    .addInterceptor { chain ->
                        chain.proceed(chain.request().newBuilder().header("User-Agent", USER_AGENT).build())
                    }
                    .build()
            }
            .memoryCache { MemoryCache.Builder(context).maxSizePercent(0.20).build() }
            .diskCache {
                DiskCache.Builder()
                    .directory(context.cacheDir.resolve("photos"))
                    .maxSizeBytes(100L * 1024 * 1024)
                    .build()
            }
            .crossfade(true)
            .build()
}
