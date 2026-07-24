package com.stockscanner.worker

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScannerWorkScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun scheduleDefaultWorkers() {
        val workManager = WorkManager.getInstance(context)
        enqueueFiveMinuteLoop(workManager)
        enqueuePeriodic(workManager, "scanner_15m", 15, TimeUnit.MINUTES)
        enqueuePeriodic(workManager, "scanner_30m", 30, TimeUnit.MINUTES)
        enqueuePeriodic(workManager, "scanner_1h", 1, TimeUnit.HOURS)
        enqueuePeriodic(workManager, "scanner_daily", 24, TimeUnit.HOURS)
    }

    fun scheduleNextFiveMinuteRun() {
        enqueueFiveMinuteLoop(WorkManager.getInstance(context))
    }

    private fun enqueuePeriodic(
        workManager: WorkManager,
        uniqueName: String,
        repeat: Long,
        unit: TimeUnit
    ) {
        val request = PeriodicWorkRequestBuilder<ScannerWorker>(repeat, unit).build()
        workManager.enqueueUniquePeriodicWork(
            uniqueName,
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }

    private fun enqueueFiveMinuteLoop(workManager: WorkManager) {
        val request = OneTimeWorkRequestBuilder<ScannerWorker>()
            .setInitialDelay(5, TimeUnit.MINUTES)
            .setInputData(workDataOf(ScannerWorker.KEY_FIVE_MINUTE_LOOP to true))
            .build()
        workManager.enqueueUniqueWork(
            "scanner_5m_loop",
            ExistingWorkPolicy.REPLACE,
            request
        )
    }
}
