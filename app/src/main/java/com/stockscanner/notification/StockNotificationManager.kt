package com.stockscanner.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.stockscanner.MainActivity
import com.stockscanner.dao.NotificationHistoryDao
import com.stockscanner.entity.NotificationHistoryEntity
import com.stockscanner.model.ScanResult
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StockNotificationManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val historyDao: NotificationHistoryDao
) {
    fun createChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(NotificationManager::class.java)
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Stock Pattern Alerts",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Pattern alerts from stock scanner"
            enableVibration(true)
        }
        manager.createNotificationChannel(channel)
    }

    suspend fun notifyNewResults(results: List<ScanResult>, sound: Boolean, vibration: Boolean) {
        for (result in results) {
            val key = "${result.symbol}-${result.pattern.name}-${result.timeframe.name}-${result.candleTimeMillis}"
            if (historyDao.exists(key)) continue
            val pendingIntent = PendingIntent.getActivity(
                context,
                key.hashCode(),
                Intent(context, MainActivity::class.java).putExtra("open_results", true),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            val builder = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("${result.pattern.label} Detected")
                .setContentText("${result.symbol} • ₹${"%.2f".format(result.currentPrice)} • ${result.timeframe.label}")
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setDefaults(0)
                .setVibrate(if (vibration) longArrayOf(0, 250, 150, 250) else longArrayOf(0))
            if (sound) {
                builder.setDefaults(NotificationCompat.DEFAULT_SOUND)
            }
            NotificationManagerCompat.from(context).notify(key.hashCode(), builder.build())
            historyDao.insert(NotificationHistoryEntity(key, System.currentTimeMillis()))
        }
    }

    companion object {
        const val CHANNEL_ID = "stock_pattern_alerts"
    }
}
