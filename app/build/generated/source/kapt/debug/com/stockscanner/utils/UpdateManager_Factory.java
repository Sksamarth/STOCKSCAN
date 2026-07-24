package com.stockscanner.utils;

import android.content.Context;
import com.stockscanner.network.GitHubApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class UpdateManager_Factory implements Factory<UpdateManager> {
  private final Provider<GitHubApi> apiProvider;

  private final Provider<Context> contextProvider;

  public UpdateManager_Factory(Provider<GitHubApi> apiProvider, Provider<Context> contextProvider) {
    this.apiProvider = apiProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public UpdateManager get() {
    return newInstance(apiProvider.get(), contextProvider.get());
  }

  public static UpdateManager_Factory create(Provider<GitHubApi> apiProvider,
      Provider<Context> contextProvider) {
    return new UpdateManager_Factory(apiProvider, contextProvider);
  }

  public static UpdateManager newInstance(GitHubApi api, Context context) {
    return new UpdateManager(api, context);
  }
}
