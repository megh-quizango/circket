package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1487j;
    public final /* synthetic */ Runnable k;

    public /* synthetic */ i(Runnable runnable, int i10) {
        this.f1487j = i10;
        this.k = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f1487j) {
            case 0:
                return LimitedConcurrencyExecutorService.lambda$submit$1(this.k);
            default:
                return PausableExecutorServiceImpl.lambda$submit$1(this.k);
        }
    }
}
