package com.stockscanner.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.stockscanner.notification.StockNotificationManager
import com.stockscanner.repository.ScanRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.io.IOException
import retrofit2.HttpException

@HiltWorker
class ScannerWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val scanRepository: ScanRepository,
    private val authRepository: com.stockscanner.repository.AuthRepository,
    private val notificationManager: StockNotificationManager,
    private val scheduler: ScannerWorkScheduler
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        if (!authRepository.hasValidSession()) return Result.failure()

        val isFiveMinuteLoop = inputData.getBoolean(KEY_FIVE_MINUTE_LOOP, false)
        return try {
            val settings = scanRepository.getSettings()
            val results = scanRepository.runScan()
            if (settings.notificationsEnabled) {
                notificationManager.notifyNewResults(
                    results = results,
                    sound = settings.soundEnabled,
                    vibration = settings.vibrationEnabled
                )
            }
            if (isFiveMinuteLoop) scheduler.scheduleNextFiveMinuteRun()
            Result.success()
        } catch (io: IOException) {
            if (isFiveMinuteLoop) scheduler.scheduleNextFiveMinuteRun()
            Result.retry()
        } catch (http: HttpException) {
            if (http.code() == 429) Result.retry() else Result.failure()
        } catch (_: IllegalStateException) {
            Result.failure()
        } catch (_: IllegalArgumentException) {
            Result.failure()
        }
    }

    companion object {
        const val KEY_FIVE_MINUTE_LOOP = "five_minute_loop"
    }
}
