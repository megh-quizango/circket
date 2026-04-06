package com.facebook.ads.internal.dynamicloading;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.ads.internal.util.common.ANActivityLifecycleCallbacksListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f1037j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ MultithreadedBundleWrapper l;
    public final /* synthetic */ AudienceNetworkAds.InitListener m;

    public b(Context context, MultithreadedBundleWrapper multithreadedBundleWrapper, AudienceNetworkAds.InitListener initListener, boolean z10) {
        this.f1037j = context;
        this.k = z10;
        this.l = multithreadedBundleWrapper;
        this.m = initListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        DynamicLoader dynamicLoader;
        int i10;
        ANActivityLifecycleCallbacksListener.registerActivityCallbacks(this.f1037j);
        synchronized (DynamicLoaderFactory.class) {
            DynamicLoader dynamicLoaderDoMakeLoader = null;
            th = null;
            int i11 = 0;
            while (i11 < 3) {
                try {
                    dynamicLoaderDoMakeLoader = DynamicLoaderFactory.doMakeLoader(this.f1037j, false);
                    break;
                } finally {
                    if (i11 == i10) {
                        try {
                        } catch (Throwable th2) {
                        }
                    }
                }
            }
            dynamicLoader = dynamicLoaderDoMakeLoader;
        }
        DynamicLoaderFactory.doCallInitialize(this.f1037j, dynamicLoader, th, this.k, this.l, this.m);
        DynamicLoaderFactory.sInitializing.set(false);
    }
}
