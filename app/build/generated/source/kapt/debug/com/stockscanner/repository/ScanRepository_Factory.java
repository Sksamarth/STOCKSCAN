package com.stockscanner.repository;

import com.stockscanner.dao.ScanResultDao;
import com.stockscanner.dao.UserPreferenceDao;
import com.stockscanner.dao.WatchlistDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ScanRepository_Factory implements Factory<ScanRepository> {
  private final Provider<WatchlistDao> watchlistDaoProvider;

  private final Provider<ScanResultDao> resultDaoProvider;

  private final Provider<UserPreferenceDao> preferenceDaoProvider;

  private final Provider<MarketRepository> marketRepositoryProvider;

  public ScanRepository_Factory(Provider<WatchlistDao> watchlistDaoProvider,
      Provider<ScanResultDao> resultDaoProvider, Provider<UserPreferenceDao> preferenceDaoProvider,
      Provider<MarketRepository> marketRepositoryProvider) {
    this.watchlistDaoProvider = watchlistDaoProvider;
    this.resultDaoProvider = resultDaoProvider;
    this.preferenceDaoProvider = preferenceDaoProvider;
    this.marketRepositoryProvider = marketRepositoryProvider;
  }

  @Override
  public ScanRepository get() {
    return newInstance(watchlistDaoProvider.get(), resultDaoProvider.get(), preferenceDaoProvider.get(), marketRepositoryProvider.get());
  }

  public static ScanRepository_Factory create(Provider<WatchlistDao> watchlistDaoProvider,
      Provider<ScanResultDao> resultDaoProvider, Provider<UserPreferenceDao> preferenceDaoProvider,
      Provider<MarketRepository> marketRepositoryProvider) {
    return new ScanRepository_Factory(watchlistDaoProvider, resultDaoProvider, preferenceDaoProvider, marketRepositoryProvider);
  }

  public static ScanRepository newInstance(WatchlistDao watchlistDao, ScanResultDao resultDao,
      UserPreferenceDao preferenceDao, MarketRepository marketRepository) {
    return new ScanRepository(watchlistDao, resultDao, preferenceDao, marketRepository);
  }
}
