package com.stockscanner.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.stockscanner.notification.StockNotificationManager;
import com.stockscanner.repository.ScanRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class ScannerWorker_Factory {
  private final Provider<ScanRepository> scanRepositoryProvider;

  private final Provider<StockNotificationManager> notificationManagerProvider;

  private final Provider<ScannerWorkScheduler> schedulerProvider;

  public ScannerWorker_Factory(Provider<ScanRepository> scanRepositoryProvider,
      Provider<StockNotificationManager> notificationManagerProvider,
      Provider<ScannerWorkScheduler> schedulerProvider) {
    this.scanRepositoryProvider = scanRepositoryProvider;
    this.notificationManagerProvider = notificationManagerProvider;
    this.schedulerProvider = schedulerProvider;
  }

  public ScannerWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, scanRepositoryProvider.get(), notificationManagerProvider.get(), schedulerProvider.get());
  }

  public static ScannerWorker_Factory create(Provider<ScanRepository> scanRepositoryProvider,
      Provider<StockNotificationManager> notificationManagerProvider,
      Provider<ScannerWorkScheduler> schedulerProvider) {
    return new ScannerWorker_Factory(scanRepositoryProvider, notificationManagerProvider, schedulerProvider);
  }

  public static ScannerWorker newInstance(Context context, WorkerParameters params,
      ScanRepository scanRepository, StockNotificationManager notificationManager,
      ScannerWorkScheduler scheduler) {
    return new ScannerWorker(context, params, scanRepository, notificationManager, scheduler);
  }
}
