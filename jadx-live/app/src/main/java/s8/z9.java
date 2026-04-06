package s8;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z9 extends AtomicInteger implements g8.r, i8.b, Runnable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b0 f3584u = new b0(null, 2);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Object f3585v = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3586j;
    public final int k;
    public final AtomicReference l = new AtomicReference();
    public final AtomicInteger m = new AtomicInteger(1);
    public final u8.b n = new u8.b();
    public final x8.c o = new x8.c();
    public final AtomicBoolean p = new AtomicBoolean();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Callable f3587q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i8.b f3588r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3589s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c9.f f3590t;

    public z9(g8.r rVar, int i10, Callable callable) {
        this.f3586j = rVar;
        this.k = i10;
        this.f3587q = callable;
    }

    public final void a() {
        AtomicReference atomicReference = this.l;
        b0 b0Var = f3584u;
        i8.b bVar = (i8.b) atomicReference.getAndSet(b0Var);
        if (bVar == null || bVar == b0Var) {
            return;
        }
        bVar.dispose();
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        g8.r rVar = this.f3586j;
        u8.b bVar = this.n;
        x8.c cVar = this.o;
        int iAddAndGet = 1;
        while (this.m.get() != 0) {
            c9.f fVar = this.f3590t;
            boolean z10 = this.f3589s;
            if (z10 && cVar.get() != null) {
                bVar.clear();
                Throwable thB = x8.h.b(cVar);
                if (fVar != null) {
                    this.f3590t = null;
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
                        this.f3590t = null;
                        fVar.onComplete();
                    }
                    rVar.onComplete();
                    return;
                }
                if (fVar != null) {
                    this.f3590t = null;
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
            } else if (objPoll != f3585v) {
                fVar.onNext(objPoll);
            } else {
                if (fVar != null) {
                    this.f3590t = null;
                    fVar.onComplete();
                }
                if (!this.p.get()) {
                    c9.f fVar2 = new c9.f(this.k, this);
                    this.f3590t = fVar2;
                    this.m.getAndIncrement();
                    try {
                        Object objCall = this.f3587q.call();
                        m8.i.b(objCall, "The other Callable returned a null ObservableSource");
                        g8.p pVar = (g8.p) objCall;
                        b0 b0Var = new b0(this, 2);
                        AtomicReference atomicReference = this.l;
                        while (true) {
                            if (atomicReference.compareAndSet(null, b0Var)) {
                                pVar.subscribe(b0Var);
                                rVar.onNext(fVar2);
                                break;
                            } else if (atomicReference.get() != null) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        ea.f0.b0(th);
                        cVar.getClass();
                        x8.h.a(cVar, th);
                        this.f3589s = true;
                    }
                }
            }
        }
        bVar.clear();
        this.f3590t = null;
    }

    @Override // i8.b
    public final void dispose() {
        if (this.p.compareAndSet(false, true)) {
            a();
            if (this.m.decrementAndGet() == 0) {
                this.f3588r.dispose();
            }
        }
    }

    @Override // g8.r
    public final void onComplete() {
        a();
        this.f3589s = true;
        b();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        a();
        x8.c cVar = this.o;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.f3589s = true;
            b();
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.n.offer(obj);
        b();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3588r, bVar)) {
            this.f3588r = bVar;
            this.f3586j.onSubscribe(this);
            this.n.offer(f3585v);
            b();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.m.decrementAndGet() == 0) {
            this.f3588r.dispose();
        }
    }
}
