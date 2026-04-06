package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1496j;
    public final /* synthetic */ CrashlyticsCore k;
    public final /* synthetic */ String l;
    public final /* synthetic */ String m;

    public /* synthetic */ f(CrashlyticsCore crashlyticsCore, String str, String str2, int i10) {
        this.f1496j = i10;
        this.k = crashlyticsCore;
        this.l = str;
        this.m = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1496j) {
            case 0:
                this.k.lambda$setCustomKey$5(this.l, this.m);
                break;
            default:
                this.k.lambda$setInternalKey$7(this.l, this.m);
                break;
        }
    }
}
