package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1482j;
    public final /* synthetic */ DelegatingScheduledExecutorService k;
    public final /* synthetic */ Runnable l;
    public final /* synthetic */ DelegatingScheduledFuture.Completer m;

    public /* synthetic */ d(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer, int i10) {
        this.f1482j = i10;
        this.k = delegatingScheduledExecutorService;
        this.l = runnable;
        this.m = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1482j) {
            case 0:
                this.k.lambda$scheduleWithFixedDelay$10(this.l, this.m);
                break;
            case 1:
                this.k.lambda$scheduleAtFixedRate$7(this.l, this.m);
                break;
            default:
                this.k.lambda$schedule$1(this.l, this.m);
                break;
        }
    }
}
