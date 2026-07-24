package com.stockscanner;

import androidx.hilt.work.HiltWorkerFactory;
import com.stockscanner.notification.StockNotificationManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class StockScannerApp_MembersInjector implements MembersInjector<StockScannerApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  private final Provider<StockNotificationManager> notificationManagerProvider;

  public StockScannerApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider,
      Provider<StockNotificationManager> notificationManagerProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
    this.notificationManagerProvider = notificationManagerProvider;
  }

  public static MembersInjector<StockScannerApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider,
      Provider<StockNotificationManager> notificationManagerProvider) {
    return new StockScannerApp_MembersInjector(workerFactoryProvider, notificationManagerProvider);
  }

  @Override
  public void injectMembers(StockScannerApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
    injectNotificationManager(instance, notificationManagerProvider.get());
  }

  @InjectedFieldSignature("com.stockscanner.StockScannerApp.workerFactory")
  public static void injectWorkerFactory(StockScannerApp instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }

  @InjectedFieldSignature("com.stockscanner.StockScannerApp.notificationManager")
  public static void injectNotificationManager(StockScannerApp instance,
      StockNotificationManager notificationManager) {
    instance.notificationManager = notificationManager;
  }
}
