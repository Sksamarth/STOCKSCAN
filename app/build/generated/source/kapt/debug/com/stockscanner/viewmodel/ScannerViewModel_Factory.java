package com.stockscanner.viewmodel;

import com.stockscanner.notification.StockNotificationManager;
import com.stockscanner.repository.ScanRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ScannerViewModel_Factory implements Factory<ScannerViewModel> {
  private final Provider<ScanRepository> repositoryProvider;

  private final Provider<StockNotificationManager> notificationManagerProvider;

  public ScannerViewModel_Factory(Provider<ScanRepository> repositoryProvider,
      Provider<StockNotificationManager> notificationManagerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.notificationManagerProvider = notificationManagerProvider;
  }

  @Override
  public ScannerViewModel get() {
    return newInstance(repositoryProvider.get(), notificationManagerProvider.get());
  }

  public static ScannerViewModel_Factory create(Provider<ScanRepository> repositoryProvider,
      Provider<StockNotificationManager> notificationManagerProvider) {
    return new ScannerViewModel_Factory(repositoryProvider, notificationManagerProvider);
  }

  public static ScannerViewModel newInstance(ScanRepository repository,
      StockNotificationManager notificationManager) {
    return new ScannerViewModel(repository, notificationManager);
  }
}
