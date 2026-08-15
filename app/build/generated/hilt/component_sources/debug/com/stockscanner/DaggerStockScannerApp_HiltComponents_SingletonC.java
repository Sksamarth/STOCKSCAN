package com.stockscanner;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.stockscanner.dao.NotificationHistoryDao;
import com.stockscanner.dao.ScanResultDao;
import com.stockscanner.dao.UserPreferenceDao;
import com.stockscanner.dao.WatchlistDao;
import com.stockscanner.database.AppDatabase;
import com.stockscanner.di.AppModule_ProvideDatabaseFactory;
import com.stockscanner.di.AppModule_ProvideGitHubApiFactory;
import com.stockscanner.di.AppModule_ProvideNotificationHistoryDaoFactory;
import com.stockscanner.di.AppModule_ProvideOkHttpClientFactory;
import com.stockscanner.di.AppModule_ProvideScanResultDaoFactory;
import com.stockscanner.di.AppModule_ProvideUserPreferenceDaoFactory;
import com.stockscanner.di.AppModule_ProvideWatchlistDaoFactory;
import com.stockscanner.di.AppModule_ProvideYahooFinanceApiFactory;
import com.stockscanner.di.SupabaseModule_ProvideSupabaseClientFactory;
import com.stockscanner.network.GitHubApi;
import com.stockscanner.network.YahooFinanceApi;
import com.stockscanner.notification.StockNotificationManager;
import com.stockscanner.repository.AuthRepository;
import com.stockscanner.repository.MarketRepository;
import com.stockscanner.repository.ScanRepository;
import com.stockscanner.utils.SecureSessionStore;
import com.stockscanner.utils.UpdateManager;
import com.stockscanner.viewmodel.AuthViewModel;
import com.stockscanner.viewmodel.AuthViewModel_HiltModules;
import com.stockscanner.viewmodel.DashboardViewModel;
import com.stockscanner.viewmodel.DashboardViewModel_HiltModules;
import com.stockscanner.viewmodel.MainViewModel;
import com.stockscanner.viewmodel.MainViewModel_HiltModules;
import com.stockscanner.viewmodel.ResultsViewModel;
import com.stockscanner.viewmodel.ResultsViewModel_HiltModules;
import com.stockscanner.viewmodel.ScannerViewModel;
import com.stockscanner.viewmodel.ScannerViewModel_HiltModules;
import com.stockscanner.viewmodel.SettingsViewModel;
import com.stockscanner.viewmodel.SettingsViewModel_HiltModules;
import com.stockscanner.viewmodel.SplashViewModel;
import com.stockscanner.viewmodel.SplashViewModel_HiltModules;
import com.stockscanner.worker.ScannerWorkScheduler;
import com.stockscanner.worker.ScannerWorker;
import com.stockscanner.worker.ScannerWorker_AssistedFactory;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import io.github.jan.supabase.SupabaseClient;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;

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
public final class DaggerStockScannerApp_HiltComponents_SingletonC {
  private DaggerStockScannerApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public StockScannerApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements StockScannerApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public StockScannerApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements StockScannerApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public StockScannerApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements StockScannerApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public StockScannerApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements StockScannerApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public StockScannerApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements StockScannerApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public StockScannerApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements StockScannerApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public StockScannerApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements StockScannerApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public StockScannerApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends StockScannerApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends StockScannerApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends StockScannerApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends StockScannerApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(7).put(LazyClassKeyProvider.com_stockscanner_viewmodel_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_stockscanner_viewmodel_DashboardViewModel, DashboardViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_stockscanner_viewmodel_MainViewModel, MainViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_stockscanner_viewmodel_ResultsViewModel, ResultsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_stockscanner_viewmodel_ScannerViewModel, ScannerViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_stockscanner_viewmodel_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_stockscanner_viewmodel_SplashViewModel, SplashViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @CanIgnoreReturnValue
    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectAuthRepository(instance, singletonCImpl.authRepositoryProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_stockscanner_viewmodel_ScannerViewModel = "com.stockscanner.viewmodel.ScannerViewModel";

      static String com_stockscanner_viewmodel_AuthViewModel = "com.stockscanner.viewmodel.AuthViewModel";

      static String com_stockscanner_viewmodel_ResultsViewModel = "com.stockscanner.viewmodel.ResultsViewModel";

      static String com_stockscanner_viewmodel_SettingsViewModel = "com.stockscanner.viewmodel.SettingsViewModel";

      static String com_stockscanner_viewmodel_DashboardViewModel = "com.stockscanner.viewmodel.DashboardViewModel";

      static String com_stockscanner_viewmodel_MainViewModel = "com.stockscanner.viewmodel.MainViewModel";

      static String com_stockscanner_viewmodel_SplashViewModel = "com.stockscanner.viewmodel.SplashViewModel";

      @KeepFieldType
      ScannerViewModel com_stockscanner_viewmodel_ScannerViewModel2;

      @KeepFieldType
      AuthViewModel com_stockscanner_viewmodel_AuthViewModel2;

      @KeepFieldType
      ResultsViewModel com_stockscanner_viewmodel_ResultsViewModel2;

      @KeepFieldType
      SettingsViewModel com_stockscanner_viewmodel_SettingsViewModel2;

      @KeepFieldType
      DashboardViewModel com_stockscanner_viewmodel_DashboardViewModel2;

      @KeepFieldType
      MainViewModel com_stockscanner_viewmodel_MainViewModel2;

      @KeepFieldType
      SplashViewModel com_stockscanner_viewmodel_SplashViewModel2;
    }
  }

  private static final class ViewModelCImpl extends StockScannerApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<DashboardViewModel> dashboardViewModelProvider;

    private Provider<MainViewModel> mainViewModelProvider;

    private Provider<ResultsViewModel> resultsViewModelProvider;

    private Provider<ScannerViewModel> scannerViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.dashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.mainViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.resultsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.scannerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(7).put(LazyClassKeyProvider.com_stockscanner_viewmodel_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_stockscanner_viewmodel_DashboardViewModel, ((Provider) dashboardViewModelProvider)).put(LazyClassKeyProvider.com_stockscanner_viewmodel_MainViewModel, ((Provider) mainViewModelProvider)).put(LazyClassKeyProvider.com_stockscanner_viewmodel_ResultsViewModel, ((Provider) resultsViewModelProvider)).put(LazyClassKeyProvider.com_stockscanner_viewmodel_ScannerViewModel, ((Provider) scannerViewModelProvider)).put(LazyClassKeyProvider.com_stockscanner_viewmodel_SettingsViewModel, ((Provider) settingsViewModelProvider)).put(LazyClassKeyProvider.com_stockscanner_viewmodel_SplashViewModel, ((Provider) splashViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_stockscanner_viewmodel_SettingsViewModel = "com.stockscanner.viewmodel.SettingsViewModel";

      static String com_stockscanner_viewmodel_AuthViewModel = "com.stockscanner.viewmodel.AuthViewModel";

      static String com_stockscanner_viewmodel_MainViewModel = "com.stockscanner.viewmodel.MainViewModel";

      static String com_stockscanner_viewmodel_ResultsViewModel = "com.stockscanner.viewmodel.ResultsViewModel";

      static String com_stockscanner_viewmodel_ScannerViewModel = "com.stockscanner.viewmodel.ScannerViewModel";

      static String com_stockscanner_viewmodel_DashboardViewModel = "com.stockscanner.viewmodel.DashboardViewModel";

      static String com_stockscanner_viewmodel_SplashViewModel = "com.stockscanner.viewmodel.SplashViewModel";

      @KeepFieldType
      SettingsViewModel com_stockscanner_viewmodel_SettingsViewModel2;

      @KeepFieldType
      AuthViewModel com_stockscanner_viewmodel_AuthViewModel2;

      @KeepFieldType
      MainViewModel com_stockscanner_viewmodel_MainViewModel2;

      @KeepFieldType
      ResultsViewModel com_stockscanner_viewmodel_ResultsViewModel2;

      @KeepFieldType
      ScannerViewModel com_stockscanner_viewmodel_ScannerViewModel2;

      @KeepFieldType
      DashboardViewModel com_stockscanner_viewmodel_DashboardViewModel2;

      @KeepFieldType
      SplashViewModel com_stockscanner_viewmodel_SplashViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.stockscanner.viewmodel.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.authRepositoryProvider.get());

          case 1: // com.stockscanner.viewmodel.DashboardViewModel 
          return (T) new DashboardViewModel(singletonCImpl.authRepositoryProvider.get(), singletonCImpl.scanRepositoryProvider.get(), singletonCImpl.scannerWorkSchedulerProvider.get(), singletonCImpl.updateManagerProvider.get());

          case 2: // com.stockscanner.viewmodel.MainViewModel 
          return (T) new MainViewModel(singletonCImpl.authRepositoryProvider.get());

          case 3: // com.stockscanner.viewmodel.ResultsViewModel 
          return (T) new ResultsViewModel(singletonCImpl.scanRepositoryProvider.get());

          case 4: // com.stockscanner.viewmodel.ScannerViewModel 
          return (T) new ScannerViewModel(singletonCImpl.scanRepositoryProvider.get(), singletonCImpl.stockNotificationManagerProvider.get());

          case 5: // com.stockscanner.viewmodel.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.scanRepositoryProvider.get());

          case 6: // com.stockscanner.viewmodel.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.authRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends StockScannerApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends StockScannerApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends StockScannerApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<YahooFinanceApi> provideYahooFinanceApiProvider;

    private Provider<MarketRepository> marketRepositoryProvider;

    private Provider<ScanRepository> scanRepositoryProvider;

    private Provider<SecureSessionStore> secureSessionStoreProvider;

    private Provider<SupabaseClient> provideSupabaseClientProvider;

    private Provider<AuthRepository> authRepositoryProvider;

    private Provider<StockNotificationManager> stockNotificationManagerProvider;

    private Provider<ScannerWorkScheduler> scannerWorkSchedulerProvider;

    private Provider<ScannerWorker_AssistedFactory> scannerWorker_AssistedFactoryProvider;

    private Provider<GitHubApi> provideGitHubApiProvider;

    private Provider<UpdateManager> updateManagerProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private WatchlistDao watchlistDao() {
      return AppModule_ProvideWatchlistDaoFactory.provideWatchlistDao(provideDatabaseProvider.get());
    }

    private ScanResultDao scanResultDao() {
      return AppModule_ProvideScanResultDaoFactory.provideScanResultDao(provideDatabaseProvider.get());
    }

    private UserPreferenceDao userPreferenceDao() {
      return AppModule_ProvideUserPreferenceDaoFactory.provideUserPreferenceDao(provideDatabaseProvider.get());
    }

    private NotificationHistoryDao notificationHistoryDao() {
      return AppModule_ProvideNotificationHistoryDaoFactory.provideNotificationHistoryDao(provideDatabaseProvider.get());
    }

    private Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf(
        ) {
      return Collections.<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>>singletonMap("com.stockscanner.worker.ScannerWorker", ((Provider) scannerWorker_AssistedFactoryProvider));
    }

    private HiltWorkerFactory hiltWorkerFactory() {
      return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 2));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 5));
      this.provideYahooFinanceApiProvider = DoubleCheck.provider(new SwitchingProvider<YahooFinanceApi>(singletonCImpl, 4));
      this.marketRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MarketRepository>(singletonCImpl, 3));
      this.scanRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ScanRepository>(singletonCImpl, 1));
      this.secureSessionStoreProvider = DoubleCheck.provider(new SwitchingProvider<SecureSessionStore>(singletonCImpl, 7));
      this.provideSupabaseClientProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseClient>(singletonCImpl, 8));
      this.authRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 6));
      this.stockNotificationManagerProvider = DoubleCheck.provider(new SwitchingProvider<StockNotificationManager>(singletonCImpl, 9));
      this.scannerWorkSchedulerProvider = DoubleCheck.provider(new SwitchingProvider<ScannerWorkScheduler>(singletonCImpl, 10));
      this.scannerWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<ScannerWorker_AssistedFactory>(singletonCImpl, 0));
      this.provideGitHubApiProvider = DoubleCheck.provider(new SwitchingProvider<GitHubApi>(singletonCImpl, 12));
      this.updateManagerProvider = DoubleCheck.provider(new SwitchingProvider<UpdateManager>(singletonCImpl, 11));
    }

    @Override
    public void injectStockScannerApp(StockScannerApp stockScannerApp) {
      injectStockScannerApp2(stockScannerApp);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @CanIgnoreReturnValue
    private StockScannerApp injectStockScannerApp2(StockScannerApp instance) {
      StockScannerApp_MembersInjector.injectWorkerFactory(instance, hiltWorkerFactory());
      StockScannerApp_MembersInjector.injectNotificationManager(instance, stockNotificationManagerProvider.get());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.stockscanner.worker.ScannerWorker_AssistedFactory 
          return (T) new ScannerWorker_AssistedFactory() {
            @Override
            public ScannerWorker create(Context context, WorkerParameters params) {
              return new ScannerWorker(context, params, singletonCImpl.scanRepositoryProvider.get(), singletonCImpl.authRepositoryProvider.get(), singletonCImpl.stockNotificationManagerProvider.get(), singletonCImpl.scannerWorkSchedulerProvider.get());
            }
          };

          case 1: // com.stockscanner.repository.ScanRepository 
          return (T) new ScanRepository(singletonCImpl.watchlistDao(), singletonCImpl.scanResultDao(), singletonCImpl.userPreferenceDao(), singletonCImpl.marketRepositoryProvider.get());

          case 2: // com.stockscanner.database.AppDatabase 
          return (T) AppModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // com.stockscanner.repository.MarketRepository 
          return (T) new MarketRepository(singletonCImpl.provideYahooFinanceApiProvider.get());

          case 4: // com.stockscanner.network.YahooFinanceApi 
          return (T) AppModule_ProvideYahooFinanceApiFactory.provideYahooFinanceApi(singletonCImpl.provideOkHttpClientProvider.get());

          case 5: // okhttp3.OkHttpClient 
          return (T) AppModule_ProvideOkHttpClientFactory.provideOkHttpClient();

          case 6: // com.stockscanner.repository.AuthRepository 
          return (T) new AuthRepository(singletonCImpl.secureSessionStoreProvider.get(), singletonCImpl.provideSupabaseClientProvider.get());

          case 7: // com.stockscanner.utils.SecureSessionStore 
          return (T) new SecureSessionStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // io.github.jan.supabase.SupabaseClient 
          return (T) SupabaseModule_ProvideSupabaseClientFactory.provideSupabaseClient();

          case 9: // com.stockscanner.notification.StockNotificationManager 
          return (T) new StockNotificationManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.notificationHistoryDao());

          case 10: // com.stockscanner.worker.ScannerWorkScheduler 
          return (T) new ScannerWorkScheduler(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 11: // com.stockscanner.utils.UpdateManager 
          return (T) new UpdateManager(singletonCImpl.provideGitHubApiProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 12: // com.stockscanner.network.GitHubApi 
          return (T) AppModule_ProvideGitHubApiFactory.provideGitHubApi(singletonCImpl.provideOkHttpClientProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
