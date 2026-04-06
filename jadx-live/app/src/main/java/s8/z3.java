package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z3 extends AtomicReference implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicInteger f3576j;
    public final boolean k;

    /* JADX WARN: Multi-variable type inference failed */
    public z3(x3 x3Var, boolean z10) {
        this.f3576j = (AtomicInteger) x3Var;
        this.k = z10;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.atomic.AtomicInteger, s8.x3] */
    @Override // g8.r
    public final void onComplete() {
        this.f3576j.d(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.atomic.AtomicInteger, s8.x3] */
    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3576j.b(th);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.atomic.AtomicInteger, s8.x3] */
    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3576j.e(obj, this.k);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }
}
