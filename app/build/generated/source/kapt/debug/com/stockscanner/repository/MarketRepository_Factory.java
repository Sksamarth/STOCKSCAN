package com.stockscanner.repository;

import com.stockscanner.network.YahooFinanceApi;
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
public final class MarketRepository_Factory implements Factory<MarketRepository> {
  private final Provider<YahooFinanceApi> apiProvider;

  public MarketRepository_Factory(Provider<YahooFinanceApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public MarketRepository get() {
    return newInstance(apiProvider.get());
  }

  public static MarketRepository_Factory create(Provider<YahooFinanceApi> apiProvider) {
    return new MarketRepository_Factory(apiProvider);
  }

  public static MarketRepository newInstance(YahooFinanceApi api) {
    return new MarketRepository(api);
  }
}
