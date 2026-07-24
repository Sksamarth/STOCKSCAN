package com.stockscanner.di;

import com.stockscanner.network.YahooFinanceApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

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
public final class AppModule_ProvideYahooFinanceApiFactory implements Factory<YahooFinanceApi> {
  private final Provider<OkHttpClient> clientProvider;

  public AppModule_ProvideYahooFinanceApiFactory(Provider<OkHttpClient> clientProvider) {
    this.clientProvider = clientProvider;
  }

  @Override
  public YahooFinanceApi get() {
    return provideYahooFinanceApi(clientProvider.get());
  }

  public static AppModule_ProvideYahooFinanceApiFactory create(
      Provider<OkHttpClient> clientProvider) {
    return new AppModule_ProvideYahooFinanceApiFactory(clientProvider);
  }

  public static YahooFinanceApi provideYahooFinanceApi(OkHttpClient client) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideYahooFinanceApi(client));
  }
}
