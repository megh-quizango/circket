package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1481j;
    public final /* synthetic */ Runnable k;
    public final /* synthetic */ DelegatingScheduledFuture.Completer l;

    public /* synthetic */ c(Runnable runnable, DelegatingScheduledFuture.Completer completer, int i10) {
        this.f1481j = i10;
        this.k = runnable;
        this.l = completer;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f1481j) {
            case 0:
                DelegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$9(this.k, this.l);
                break;
            case 1:
                DelegatingScheduledExecutorService.lambda$schedule$0(this.k, this.l);
                break;
            default:
                DelegatingScheduledExecutorService.lambda$scheduleAtFixedRate$6(this.k, this.l);
                break;
        }
    }
}
