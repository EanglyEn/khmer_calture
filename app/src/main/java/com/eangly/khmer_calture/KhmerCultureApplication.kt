package com.eangly.khmer_calture

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

/**
 * Entry point for Hilt: creates the app-wide (singleton) dependency container.
 * Also hands Coil the Hilt-provided [ImageLoader], so every `AsyncImage` shares it.
 */
@HiltAndroidApp
class KhmerCultureApplication : Application(), ImageLoaderFactory {

    @Inject
    lateinit var imageLoader: dagger.Lazy<ImageLoader>

    override fun newImageLoader(): ImageLoader = imageLoader.get()
}
