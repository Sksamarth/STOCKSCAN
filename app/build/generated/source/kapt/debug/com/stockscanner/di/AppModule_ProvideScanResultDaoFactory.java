package com.stockscanner.di;

import com.stockscanner.dao.ScanResultDao;
import com.stockscanner.database.AppDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideScanResultDaoFactory implements Factory<ScanResultDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideScanResultDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ScanResultDao get() {
    return provideScanResultDao(dbProvider.get());
  }

  public static AppModule_ProvideScanResultDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideScanResultDaoFactory(dbProvider);
  }

  public static ScanResultDao provideScanResultDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideScanResultDao(db));
  }
}
