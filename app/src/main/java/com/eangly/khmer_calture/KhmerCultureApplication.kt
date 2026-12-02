package com.eangly.khmer_calture

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import com.eangly.khmer_calture.data.repository.SettingsRepository
import com.eangly.khmer_calture.reminders.FestivalReminders
import com.eangly.khmer_calture.data.sync.SyncManager
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Entry point for Hilt: creates the app-wide (singleton) dependency container.
 * Also hands Coil the Hilt-provided [ImageLoader], so every `AsyncImage` shares it.
 */
@HiltAndroidApp
class KhmerCultureApplication : Application(), ImageLoaderFactory {

    @Inject
    lateinit var imageLoader: dagger.Lazy<ImageLoader>

    @Inject
    lateinit var settingsRepository: SettingsRepository

    @Inject
    lateinit var festivalReminders: FestivalReminders

    @Inject
    lateinit var syncManager: SyncManager

    override fun onCreate() {
        super.onCreate()
        // OpenStreetMap asks apps to identify themselves; keep downloaded map tiles in the app's cache.
        org.osmdroid.config.Configuration.getInstance().apply {
            userAgentValue = "$packageName/${BuildConfig.VERSION_NAME}"
            osmdroidBasePath = cacheDir.resolve("osmdroid")
            osmdroidTileCache = cacheDir.resolve("osmdroid/tiles")
        }
        // If reminders are on, make sure every known festival date is scheduled. This picks up the
        // next year's dates after an app update; already-scheduled reminders are left as they are.
        val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        appScope.launch {
            if (settingsRepository.festivalReminders.first()) festivalReminders.scheduleAll()
        }
        // When signed in, keep the wishlist and progress in step with the user's account.
        syncManager.start(appScope)
    }

    override fun newImageLoader(): ImageLoader = imageLoader.get()
}
