package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t9 extends AtomicInteger implements g8.r, i8.b, Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Object f3479t = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3480j;
    public final int k;
    public final b0 l = new b0(this, 1);
    public final AtomicReference m = new AtomicReference();
    public final AtomicInteger n = new AtomicInteger(1);
    public final u8.b o = new u8.b();
    public final x8.c p = new x8.c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f3481q = new AtomicBoolean();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c9.f f3483s;

    public t9(g8.r rVar, int i10) {
        this.f3480j = rVar;
        this.k = i10;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        g8.r rVar = this.f3480j;
        u8.b bVar = this.o;
        x8.c cVar = this.p;
        int iAddAndGet = 1;
        while (this.n.get() != 0) {
            c9.f fVar = this.f3483s;
            boolean z10 = this.f3482r;
            if (z10 && cVar.get() != null) {
                bVar.clear();
                Throwable thB = x8.h.b(cVar);
                if (fVar != null) {
                    this.f3483s = null;
                    fVar.onError(thB);
                }
                rVar.onError(thB);
                return;
            }
            Object objPoll = bVar.poll();
            boolean z11 = objPoll == null;
            if (z10 && z11) {
                cVar.getClass();
                Throwable thB2 = x8.h.b(cVar);
                if (thB2 == null) {
                    if (fVar != null) {
                        this.f3483s = null;
                        fVar.onComplete();
                    }
                    rVar.onComplete();
                    return;
                }
                if (fVar != null) {
                    this.f3483s = null;
                    fVar.onError(thB2);
                }
                rVar.onError(thB2);
                return;
            }
            if (z11) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else if (objPoll != f3479t) {
                fVar.onNext(objPoll);
            } else {
                if (fVar != null) {
                    this.f3483s = null;
                    fVar.onComplete();
                }
                if (!this.f3481q.get()) {
                    c9.f fVar2 = new c9.f(this.k, this);
                    this.f3483s = fVar2;
                    this.n.getAndIncrement();
                    rVar.onNext(fVar2);
                }
            }
        }
        bVar.clear();
        this.f3483s = null;
    }

    public final void b() {
        this.o.offer(f3479t);
        a();
    }

    @Override // i8.b
    public final void dispose() {
        if (this.f3481q.compareAndSet(false, true)) {
            this.l.dispose();
            if (this.n.decrementAndGet() == 0) {
                l8.c.a(this.m);
            }
        }
    }

    @Override // g8.r
    public final void onComplete() {
        this.l.dispose();
        this.f3482r = true;
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.l.dispose();
        x8.c cVar = this.p;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.f3482r = true;
            a();
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.o.offer(obj);
        a();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.e(this.m, bVar)) {
            b();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.n.decrementAndGet() == 0) {
            l8.c.a(this.m);
        }
    }
}
