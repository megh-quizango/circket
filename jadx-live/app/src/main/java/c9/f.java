package c9;

import g8.r;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import m8.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u8.d f970j;
    public final AtomicReference k;
    public final AtomicReference l;
    public final boolean m;
    public volatile boolean n;
    public volatile boolean o;
    public Throwable p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f971q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f972r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f973s;

    public f(int i10) {
        i.c(i10, "capacityHint");
        this.f970j = new u8.d(i10);
        this.l = new AtomicReference();
        this.m = true;
        this.k = new AtomicReference();
        this.f971q = new AtomicBoolean();
        this.f972r = new e(this);
    }

    public final void d() {
        AtomicReference atomicReference = this.l;
        Runnable runnable = (Runnable) atomicReference.get();
        if (runnable != null) {
            while (!atomicReference.compareAndSet(runnable, null)) {
                if (atomicReference.get() != runnable) {
                    return;
                }
            }
            runnable.run();
        }
    }

    public final void e() {
        Throwable th;
        if (this.f972r.getAndIncrement() != 0) {
            return;
        }
        r rVar = (r) this.k.get();
        int iAddAndGet = 1;
        int iAddAndGet2 = 1;
        while (rVar == null) {
            iAddAndGet2 = this.f972r.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            } else {
                rVar = (r) this.k.get();
            }
        }
        if (this.f973s) {
            u8.d dVar = this.f970j;
            boolean z10 = this.m;
            while (!this.n) {
                boolean z11 = this.o;
                if (!z10 && z11 && (th = this.p) != null) {
                    this.k.lazySet(null);
                    dVar.clear();
                    rVar.onError(th);
                    return;
                }
                rVar.onNext(null);
                if (z11) {
                    this.k.lazySet(null);
                    Throwable th2 = this.p;
                    if (th2 != null) {
                        rVar.onError(th2);
                        return;
                    } else {
                        rVar.onComplete();
                        return;
                    }
                }
                iAddAndGet = this.f972r.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            this.k.lazySet(null);
            return;
        }
        u8.d dVar2 = this.f970j;
        boolean z12 = this.m;
        boolean z13 = true;
        int iAddAndGet3 = 1;
        while (!this.n) {
            boolean z14 = this.o;
            Object objPoll = this.f970j.poll();
            boolean z15 = objPoll == null;
            if (z14) {
                if (!z12 && z13) {
                    Throwable th3 = this.p;
                    if (th3 != null) {
                        this.k.lazySet(null);
                        dVar2.clear();
                        rVar.onError(th3);
                        return;
                    }
                    z13 = false;
                }
                if (z15) {
                    this.k.lazySet(null);
                    Throwable th4 = this.p;
                    if (th4 != null) {
                        rVar.onError(th4);
                        return;
                    } else {
                        rVar.onComplete();
                        return;
                    }
                }
            }
            if (z15) {
                iAddAndGet3 = this.f972r.addAndGet(-iAddAndGet3);
                if (iAddAndGet3 == 0) {
                    return;
                }
            } else {
                rVar.onNext(objPoll);
            }
        }
        this.k.lazySet(null);
        dVar2.clear();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.o || this.n) {
            return;
        }
        this.o = true;
        d();
        e();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        i.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.o || this.n) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.p = th;
        this.o = true;
        d();
        e();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        i.b(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.o || this.n) {
            return;
        }
        this.f970j.offer(obj);
        e();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (this.o || this.n) {
            bVar.dispose();
        }
    }

    @Override // g8.l
    public final void subscribeActual(r rVar) {
        if (this.f971q.get() || !this.f971q.compareAndSet(false, true)) {
            l8.d.c(new IllegalStateException("Only a single observer allowed."), rVar);
            return;
        }
        rVar.onSubscribe(this.f972r);
        this.k.lazySet(rVar);
        if (this.n) {
            this.k.lazySet(null);
        } else {
            e();
        }
    }

    public f(int i10, Runnable runnable) {
        i.c(i10, "capacityHint");
        this.f970j = new u8.d(i10);
        this.l = new AtomicReference(runnable);
        this.m = true;
        this.k = new AtomicReference();
        this.f971q = new AtomicBoolean();
        this.f972r = new e(this);
    }
}
