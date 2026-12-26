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
        org.osmdroid.config.Configuration.getInstance().apply {
            userAgentValue = "$packageName/${BuildConfig.VERSION_NAME}"
            osmdroidBasePath = cacheDir.resolve("osmdroid")
            osmdroidTileCache = cacheDir.resolve("osmdroid/tiles")
        }
        val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        appScope.launch {
            if (settingsRepository.festivalReminders.first()) festivalReminders.scheduleAll()
        }
        syncManager.start(appScope)
    }

    override fun newImageLoader(): ImageLoader = imageLoader.get()
}
