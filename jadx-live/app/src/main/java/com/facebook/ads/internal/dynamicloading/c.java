package com.facebook.ads.internal.dynamicloading;

import com.facebook.ads.AudienceNetworkAds;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AudienceNetworkAds.InitListener f1038j;
    public final /* synthetic */ Throwable k;

    public c(AudienceNetworkAds.InitListener initListener, Throwable th) {
        this.f1038j = initListener;
        this.k = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1038j.onInitialized(DynamicLoaderFactory.createErrorInitResult(this.k));
    }
}
