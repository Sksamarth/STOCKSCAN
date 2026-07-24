package com.stockscanner.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class ScannerWorker_AssistedFactory_Impl implements ScannerWorker_AssistedFactory {
  private final ScannerWorker_Factory delegateFactory;

  ScannerWorker_AssistedFactory_Impl(ScannerWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public ScannerWorker create(Context arg0, WorkerParameters arg1) {
    return delegateFactory.get(arg0, arg1);
  }

  public static Provider<ScannerWorker_AssistedFactory> create(
      ScannerWorker_Factory delegateFactory) {
    return InstanceFactory.create(new ScannerWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<ScannerWorker_AssistedFactory> createFactoryProvider(
      ScannerWorker_Factory delegateFactory) {
    return InstanceFactory.create(new ScannerWorker_AssistedFactory_Impl(delegateFactory));
  }
}
