package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1488j;
    public final /* synthetic */ Runnable k;
    public final /* synthetic */ Object l;

    public /* synthetic */ j(Runnable runnable, Object obj, int i10) {
        this.f1488j = i10;
        this.k = runnable;
        this.l = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f1488j) {
            case 0:
                return LimitedConcurrencyExecutorService.lambda$submit$0(this.k, this.l);
            default:
                return PausableExecutorServiceImpl.lambda$submit$0(this.k, this.l);
        }
    }
}
