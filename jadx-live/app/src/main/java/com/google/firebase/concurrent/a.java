package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1479j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f1479j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1479j) {
            case 0:
                ((CustomThreadFactory) this.k).lambda$newThread$0((Runnable) this.l);
                break;
            case 1:
                DelegatingScheduledExecutorService.lambda$schedule$3((Callable) this.k, (DelegatingScheduledFuture.Completer) this.l);
                break;
            default:
                ((LimitedConcurrencyExecutor) this.k).lambda$decorate$0((Runnable) this.l);
                break;
        }
    }
}
