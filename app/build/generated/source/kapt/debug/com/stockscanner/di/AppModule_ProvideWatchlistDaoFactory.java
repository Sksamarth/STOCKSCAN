package com.stockscanner.di;

import com.stockscanner.dao.WatchlistDao;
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
public final class AppModule_ProvideWatchlistDaoFactory implements Factory<WatchlistDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideWatchlistDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public WatchlistDao get() {
    return provideWatchlistDao(dbProvider.get());
  }

  public static AppModule_ProvideWatchlistDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideWatchlistDaoFactory(dbProvider);
  }

  public static WatchlistDao provideWatchlistDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideWatchlistDao(db));
  }
}
