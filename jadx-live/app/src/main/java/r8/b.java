package r8;

import ea.f0;
import g8.r;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AtomicInteger implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.c f3086j;
    public final k8.n k;
    public final x8.f l;
    public final x8.c m = new x8.c();
    public final a n = new a(this, 0);
    public final int o;
    public n8.f p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i8.b f3087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3088r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3089s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f3090t;

    public b(g8.c cVar, k8.n nVar, x8.f fVar, int i10) {
        this.f3086j = cVar;
        this.k = nVar;
        this.l = fVar;
        this.o = i10;
    }

    public final void a() {
        g8.d dVar;
        boolean z10;
        if (getAndIncrement() != 0) {
            return;
        }
        x8.c cVar = this.m;
        x8.f fVar = this.l;
        while (!this.f3090t) {
            if (!this.f3088r) {
                if (fVar == x8.f.k && cVar.get() != null) {
                    this.f3090t = true;
                    this.p.clear();
                    this.f3086j.onError(x8.h.b(cVar));
                    return;
                }
                boolean z11 = this.f3089s;
                try {
                    Object objPoll = this.p.poll();
                    if (objPoll != null) {
                        Object objApply = this.k.apply(objPoll);
                        m8.i.b(objApply, "The mapper returned a null CompletableSource");
                        dVar = (g8.d) objApply;
                        z10 = false;
                    } else {
                        dVar = null;
                        z10 = true;
                    }
                    if (z11 && z10) {
                        this.f3090t = true;
                        cVar.getClass();
                        Throwable thB = x8.h.b(cVar);
                        if (thB != null) {
                            this.f3086j.onError(thB);
                            return;
                        } else {
                            this.f3086j.onComplete();
                            return;
                        }
                    }
                    if (!z10) {
                        this.f3088r = true;
                        ((g8.b) dVar).b(this.n);
                    }
                } catch (Throwable th) {
                    f0.b0(th);
                    this.f3090t = true;
                    this.p.clear();
                    this.f3087q.dispose();
                    cVar.getClass();
                    x8.h.a(cVar, th);
                    this.f3086j.onError(x8.h.b(cVar));
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
        this.p.clear();
    }

    @Override // i8.b
    public final void dispose() {
        this.f3090t = true;
        this.f3087q.dispose();
        a aVar = this.n;
        aVar.getClass();
        l8.c.a(aVar);
        if (getAndIncrement() == 0) {
            this.p.clear();
        }
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3089s = true;
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        x8.c cVar = this.m;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        if (this.l != x8.f.f3990j) {
            this.f3089s = true;
            a();
            return;
        }
        this.f3090t = true;
        a aVar = this.n;
        aVar.getClass();
        l8.c.a(aVar);
        x8.c cVar2 = this.m;
        cVar2.getClass();
        Throwable thB = x8.h.b(cVar2);
        if (thB != x8.h.f3991a) {
            this.f3086j.onError(thB);
        }
        if (getAndIncrement() == 0) {
            this.p.clear();
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (obj != null) {
            this.p.offer(obj);
        }
        a();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3087q, bVar)) {
            this.f3087q = bVar;
            if (bVar instanceof n8.b) {
                n8.b bVar2 = (n8.b) bVar;
                int iB = bVar2.b(3);
                if (iB == 1) {
                    this.p = bVar2;
                    this.f3089s = true;
                    this.f3086j.onSubscribe(this);
                    a();
                    return;
                }
                if (iB == 2) {
                    this.p = bVar2;
                    this.f3086j.onSubscribe(this);
                    return;
                }
            }
            this.p = new u8.d(this.o);
            this.f3086j.onSubscribe(this);
        }
    }
}
