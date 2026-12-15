package com.eangly.khmer_calture.reminders

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.eangly.khmer_calture.MainActivity
import com.eangly.khmer_calture.R
import com.eangly.khmer_calture.data.repository.FestivalDates
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent

/** Lets the worker, which WorkManager creates, reach the app's item repository. */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface ReminderEntryPoint {
    fun cultureRepository(): KhmerCultureRepository
}

/** Shows one festival reminder: "Pchum Ben starts in 3 days". Tapping it opens that festival's page. */
class FestivalReminderWorker(
    context: Context,
    params: WorkerParameters,
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val itemId = inputData.getString(KEY_ITEM_ID) ?: return Result.failure()
        // Items come from the API: if it can't be reached now, WorkManager tries again later.
        val repository = EntryPointAccessors
            .fromApplication(applicationContext, ReminderEntryPoint::class.java)
            .cultureRepository()
        if (!repository.load()) return Result.retry()
        val item = repository.getItemById(itemId) ?: return Result.failure()

        // Notifications may have been turned off for the app since the reminder was scheduled.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(applicationContext, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            return Result.success()
        }

        // Write the notification in the app's own language, which can differ from the phone's.
        val appLocales = AppCompatDelegate.getApplicationLocales()
        val localized = if (appLocales.isEmpty) applicationContext else applicationContext.createConfigurationContext(
            Configuration(applicationContext.resources.configuration).apply {
                setLocales(LocaleList.forLanguageTags(appLocales.toLanguageTags()))
            }
        )
        val context = localized
        createChannel(context)
        val khmer = context.resources.configuration.locales[0].language == "km"
        val name = if (khmer) item.khmerTitle else item.title
        val shortText = if (khmer) item.khmer?.shortDescription ?: item.shortDescription else item.shortDescription

        val open = Intent(context, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            .putExtra(MainActivity.EXTRA_ITEM_ID, item.id)
        val pendingIntent = PendingIntent.getActivity(
            context,
            item.id.hashCode(),
            open,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification_lotus)
            .setContentTitle(context.getString(R.string.festival_reminder_title, name, FestivalDates.DAYS_BEFORE))
            .setContentText(shortText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(shortText))
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()
        NotificationManagerCompat.from(context).notify(item.id.hashCode(), notification)
        // Keep the chain going: schedule the festivals of the coming year, even if the app
        // isn't opened again for a long time.
        WorkManagerFestivalReminders(applicationContext).scheduleAll()
        return Result.success()
    }

    companion object {
        const val KEY_ITEM_ID = "item_id"
        const val CHANNEL_ID = "festival_reminders"

        fun createChannel(context: Context) {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
            val channel = NotificationChannel(
                CHANNEL_ID,
                context.getString(R.string.festival_reminders),
                NotificationManager.IMPORTANCE_DEFAULT,
            ).apply { description = context.getString(R.string.festival_reminders_description) }
            context.getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }
}
