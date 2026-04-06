package com.google.firebase.crashlytics.internal.common;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1493j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f1493j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1493j) {
            case 0:
                ((CrashlyticsController) this.k).lambda$openSession$1((String) this.l);
                break;
            case 1:
                ((CrashlyticsCore) this.k).lambda$setCustomKeys$6((Map) this.l);
                break;
            case 2:
                ((CrashlyticsCore) this.k).lambda$logFatalException$8((Throwable) this.l);
                break;
            default:
                ((CrashlyticsCore) this.k).lambda$setUserId$4((String) this.l);
                break;
        }
    }
}
