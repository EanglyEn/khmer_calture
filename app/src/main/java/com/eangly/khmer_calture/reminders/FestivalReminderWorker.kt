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
import com.eangly.khmer_calture.data.repository.KhmerCultureRepository
import com.eangly.khmer_calture.domain.FestivalDates
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent

@EntryPoint
@InstallIn(SingletonComponent::class)
interface ReminderEntryPoint {
    fun cultureRepository(): KhmerCultureRepository
}

class FestivalReminderWorker(
    context: Context,
    params: WorkerParameters,
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val itemId = inputData.getString(KEY_ITEM_ID) ?: return Result.failure()
        val repository = EntryPointAccessors
            .fromApplication(applicationContext, ReminderEntryPoint::class.java)
            .cultureRepository()
        if (!repository.load()) return Result.retry()
        val item = repository.getItemById(itemId) ?: return Result.failure()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(applicationContext, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            return Result.success()
        }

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
