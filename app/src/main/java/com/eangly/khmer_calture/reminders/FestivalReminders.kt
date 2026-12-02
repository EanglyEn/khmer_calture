package com.eangly.khmer_calture.reminders

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.eangly.khmer_calture.data.repository.FestivalDates
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/** Turns festival reminder notifications on and off. */
interface FestivalReminders {
    /** Schedules a reminder for every festival in the coming year ([FestivalDates]). Safe to call again. */
    fun scheduleAll()

    fun cancelAll()
}

/**
 * Schedules reminders with WorkManager, which keeps them across app restarts and phone reboots.
 * Each festival and year gets its own uniquely named job, so scheduling twice never doubles up;
 * a rescheduled job replaces the old one, so a corrected official date takes effect.
 */
@Singleton
class WorkManagerFestivalReminders @Inject constructor(
    @ApplicationContext private val context: Context,
) : FestivalReminders {

    override fun scheduleAll() {
        val workManager = WorkManager.getInstance(context)
        val now = System.currentTimeMillis()
        FestivalDates.upcomingReminders(now).forEach { (date, at) ->
            val request = OneTimeWorkRequestBuilder<FestivalReminderWorker>()
                .setInitialDelay(at - now, TimeUnit.MILLISECONDS)
                .setInputData(workDataOf(FestivalReminderWorker.KEY_ITEM_ID to date.itemId))
                .addTag(TAG)
                .build()
            workManager.enqueueUniqueWork("festival_${date.itemId}_${date.year}", ExistingWorkPolicy.REPLACE, request)
        }
    }

    override fun cancelAll() {
        WorkManager.getInstance(context).cancelAllWorkByTag(TAG)
    }

    private companion object {
        const val TAG = "festival_reminder"
    }
}
