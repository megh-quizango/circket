package s8;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3491j;
    public final k8.n k;
    public final int l;
    public final x8.c m = new x8.c();
    public final u0 n;
    public final boolean o;
    public n8.f p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i8.b f3492q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3493r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3494s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f3495t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3496u;

    public v0(int i10, g8.r rVar, k8.n nVar, boolean z10) {
        this.f3491j = rVar;
        this.k = nVar;
        this.l = i10;
        this.o = z10;
        this.n = new u0(rVar, this, 0);
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        g8.r rVar = this.f3491j;
        n8.f fVar = this.p;
        x8.c cVar = this.m;
        while (true) {
            if (!this.f3493r) {
                if (this.f3495t) {
                    fVar.clear();
                    return;
                }
                if (!this.o && ((Throwable) cVar.get()) != null) {
                    fVar.clear();
                    this.f3495t = true;
                    rVar.onError(x8.h.b(cVar));
                    return;
                }
                boolean z10 = this.f3494s;
                try {
                    Object objPoll = fVar.poll();
                    boolean z11 = objPoll == null;
                    if (z10 && z11) {
                        this.f3495t = true;
                        cVar.getClass();
                        Throwable thB = x8.h.b(cVar);
                        if (thB != null) {
                            rVar.onError(thB);
                            return;
                        } else {
                            rVar.onComplete();
                            return;
                        }
                    }
                    if (!z11) {
                        try {
                            Object objApply = this.k.apply(objPoll);
                            m8.i.b(objApply, "The mapper returned a null ObservableSource");
                            g8.p pVar = (g8.p) objApply;
                            if (pVar instanceof Callable) {
                                try {
                                    Object objCall = ((Callable) pVar).call();
                                    if (objCall != null && !this.f3495t) {
                                        rVar.onNext(objCall);
                                    }
                                } catch (Throwable th) {
                                    ea.f0.b0(th);
                                    cVar.getClass();
                                    x8.h.a(cVar, th);
                                }
                            } else {
                                this.f3493r = true;
                                pVar.subscribe(this.n);
                            }
                        } catch (Throwable th2) {
                            ea.f0.b0(th2);
                            this.f3495t = true;
                            this.f3492q.dispose();
                            fVar.clear();
                            cVar.getClass();
                            x8.h.a(cVar, th2);
                            rVar.onError(x8.h.b(cVar));
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    ea.f0.b0(th3);
                    this.f3495t = true;
                    this.f3492q.dispose();
                    cVar.getClass();
                    x8.h.a(cVar, th3);
                    rVar.onError(x8.h.b(cVar));
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
    }

    @Override // i8.b
    public final void dispose() {
        this.f3495t = true;
        this.f3492q.dispose();
        u0 u0Var = this.n;
        u0Var.getClass();
        l8.c.a(u0Var);
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3494s = true;
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        x8.c cVar = this.m;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.f3494s = true;
            a();
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.f3496u == 0) {
            this.p.offer(obj);
        }
        a();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3492q, bVar)) {
            this.f3492q = bVar;
            if (bVar instanceof n8.b) {
                n8.b bVar2 = (n8.b) bVar;
                int iB = bVar2.b(3);
                if (iB == 1) {
                    this.f3496u = iB;
                    this.p = bVar2;
                    this.f3494s = true;
                    this.f3491j.onSubscribe(this);
                    a();
                    return;
                }
                if (iB == 2) {
                    this.f3496u = iB;
                    this.p = bVar2;
                    this.f3491j.onSubscribe(this);
                    return;
                }
            }
            this.p = new u8.d(this.l);
            this.f3491j.onSubscribe(this);
        }
    }
}
