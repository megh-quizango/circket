package s8;

import g8.v;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t8 extends AtomicReference implements g8.r, i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.e f3478j;
    public final long k;
    public final TimeUnit l;
    public final v.a m;
    public i8.b n;
    public volatile boolean o;
    public boolean p;

    public t8(z8.e eVar, long j10, TimeUnit timeUnit, v.a aVar) {
        this.f3478j = eVar;
        this.k = j10;
        this.l = timeUnit;
        this.m = aVar;
    }

    @Override // i8.b
    public final void dispose() {
        this.n.dispose();
        this.m.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.f3478j.onComplete();
        this.m.dispose();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.p) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.p = true;
        this.f3478j.onError(th);
        this.m.dispose();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.o || this.p) {
            return;
        }
        this.o = true;
        this.f3478j.onNext(obj);
        i8.b bVar = (i8.b) get();
        if (bVar != null) {
            bVar.dispose();
        }
        l8.c.c(this, this.m.a(this, this.k, this.l));
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.n, bVar)) {
            this.n = bVar;
            this.f3478j.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o = false;
    }
}
