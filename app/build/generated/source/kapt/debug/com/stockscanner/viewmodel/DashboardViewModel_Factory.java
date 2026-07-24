package com.stockscanner.viewmodel;

import com.stockscanner.repository.AuthRepository;
import com.stockscanner.repository.ScanRepository;
import com.stockscanner.utils.UpdateManager;
import com.stockscanner.worker.ScannerWorkScheduler;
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<ScanRepository> scanRepositoryProvider;

  private final Provider<ScannerWorkScheduler> schedulerProvider;

  private final Provider<UpdateManager> updateManagerProvider;

  public DashboardViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<ScanRepository> scanRepositoryProvider,
      Provider<ScannerWorkScheduler> schedulerProvider,
      Provider<UpdateManager> updateManagerProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.scanRepositoryProvider = scanRepositoryProvider;
    this.schedulerProvider = schedulerProvider;
    this.updateManagerProvider = updateManagerProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(authRepositoryProvider.get(), scanRepositoryProvider.get(), schedulerProvider.get(), updateManagerProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<ScanRepository> scanRepositoryProvider,
      Provider<ScannerWorkScheduler> schedulerProvider,
      Provider<UpdateManager> updateManagerProvider) {
    return new DashboardViewModel_Factory(authRepositoryProvider, scanRepositoryProvider, schedulerProvider, updateManagerProvider);
  }

  public static DashboardViewModel newInstance(AuthRepository authRepository,
      ScanRepository scanRepository, ScannerWorkScheduler scheduler, UpdateManager updateManager) {
    return new DashboardViewModel(authRepository, scanRepository, scheduler, updateManager);
  }
}
