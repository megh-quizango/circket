package com.personal.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class MyFileApp extends Application implements Application.ActivityLifecycleCallbacks, LifecycleObserver {
    public static AppOpenAd appOpenAd = null;
    public static boolean isActivityPausedAfter = false;
    public static boolean isInterstitialAdsShowing = false;
    public static boolean isShowDeviceSetting = false;
    public static boolean isSplashAppOpenIsShowing = true;
    public static boolean visibleCustomView;
    private r0 appOpenAdManager;
    private Activity currentActivity;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        this.currentActivity = activity;
        isActivityPausedAfter = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        isActivityPausedAfter = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        this.currentActivity = activity;
        this.appOpenAdManager.getClass();
        if (!visibleCustomView && isActivityPausedAfter) {
            r0.a(activity, new l0());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        if (r0.b) {
            return;
        }
        this.currentActivity = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppBackgrounded() {
        isActivityPausedAfter = true;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        d9.w wVar = t4.d.f3663a;
        ((t4.a) wVar.getValue()).getDebug().setLogLevel(s5.c.VERBOSE);
        ((t4.a) wVar.getValue()).initWithContext(this, "f65b6959-9c1b-4f77-9e05-f0083b88a92f");
        Ad_SharedPref.init(this);
        registerActivityLifecycleCallbacks(this);
        MobileAds.initialize(this, new f0());
        AudienceNetworkAds.initialize(this);
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        this.appOpenAdManager = new r0();
    }

    public void showAdIfAvailable(@NonNull Activity activity, @NonNull u0 u0Var) {
        this.appOpenAdManager.getClass();
        r0.a(activity, u0Var);
    }
}
