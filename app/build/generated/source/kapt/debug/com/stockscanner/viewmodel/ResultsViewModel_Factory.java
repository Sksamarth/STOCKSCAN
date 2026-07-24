package com.stockscanner.viewmodel;

import com.stockscanner.repository.ScanRepository;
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
public final class ResultsViewModel_Factory implements Factory<ResultsViewModel> {
  private final Provider<ScanRepository> repositoryProvider;

  public ResultsViewModel_Factory(Provider<ScanRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ResultsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ResultsViewModel_Factory create(Provider<ScanRepository> repositoryProvider) {
    return new ResultsViewModel_Factory(repositoryProvider);
  }

  public static ResultsViewModel newInstance(ScanRepository repository) {
    return new ResultsViewModel(repository);
  }
}
