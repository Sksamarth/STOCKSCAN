package com.stockscanner.viewmodel;

import com.stockscanner.repository.AuthRepository;
import com.stockscanner.repository.ScanRepository;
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

  public DashboardViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<ScanRepository> scanRepositoryProvider,
      Provider<ScannerWorkScheduler> schedulerProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.scanRepositoryProvider = scanRepositoryProvider;
    this.schedulerProvider = schedulerProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(authRepositoryProvider.get(), scanRepositoryProvider.get(), schedulerProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<ScanRepository> scanRepositoryProvider,
      Provider<ScannerWorkScheduler> schedulerProvider) {
    return new DashboardViewModel_Factory(authRepositoryProvider, scanRepositoryProvider, schedulerProvider);
  }

  public static DashboardViewModel newInstance(AuthRepository authRepository,
      ScanRepository scanRepository, ScannerWorkScheduler scheduler) {
    return new DashboardViewModel(authRepository, scanRepository, scheduler);
  }
}
