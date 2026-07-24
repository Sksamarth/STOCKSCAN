package com.stockscanner.worker;

import android.content.Context;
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
public final class ScannerWorkScheduler_Factory implements Factory<ScannerWorkScheduler> {
  private final Provider<Context> contextProvider;

  public ScannerWorkScheduler_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public ScannerWorkScheduler get() {
    return newInstance(contextProvider.get());
  }

  public static ScannerWorkScheduler_Factory create(Provider<Context> contextProvider) {
    return new ScannerWorkScheduler_Factory(contextProvider);
  }

  public static ScannerWorkScheduler newInstance(Context context) {
    return new ScannerWorkScheduler(context);
  }
}
