package com.eangly.khmer_calture.reminders

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.eangly.khmer_calture.domain.FestivalDates
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

interface FestivalReminders {
    fun scheduleAll()

    fun cancelAll()
}

@Singleton
class WorkManagerFestivalReminders @Inject constructor(
    @param:ApplicationContext private val context: Context,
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
