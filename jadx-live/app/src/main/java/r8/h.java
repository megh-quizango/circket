package r8;

import ea.f0;
import g8.r;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements r, i8.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final g f3101q = new g(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.c f3102j;
    public final k8.n k;
    public final boolean l;
    public final x8.c m = new x8.c();
    public final AtomicReference n = new AtomicReference();
    public volatile boolean o;
    public i8.b p;

    public h(g8.c cVar, k8.n nVar, boolean z10) {
        this.f3102j = cVar;
        this.k = nVar;
        this.l = z10;
    }

    @Override // i8.b
    public final void dispose() {
        this.p.dispose();
        AtomicReference atomicReference = this.n;
        g gVar = f3101q;
        g gVar2 = (g) atomicReference.getAndSet(gVar);
        if (gVar2 == null || gVar2 == gVar) {
            return;
        }
        l8.c.a(gVar2);
    }

    @Override // g8.r
    public final void onComplete() {
        this.o = true;
        if (this.n.get() == null) {
            x8.c cVar = this.m;
            cVar.getClass();
            Throwable thB = x8.h.b(cVar);
            if (thB == null) {
                this.f3102j.onComplete();
            } else {
                this.f3102j.onError(thB);
            }
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        x8.c cVar = this.m;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        if (this.l) {
            onComplete();
            return;
        }
        AtomicReference atomicReference = this.n;
        g gVar = f3101q;
        g gVar2 = (g) atomicReference.getAndSet(gVar);
        if (gVar2 != null && gVar2 != gVar) {
            l8.c.a(gVar2);
        }
        Throwable thB = x8.h.b(cVar);
        if (thB != x8.h.f3991a) {
            this.f3102j.onError(thB);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        try {
            Object objApply = this.k.apply(obj);
            m8.i.b(objApply, "The mapper returned a null CompletableSource");
            g8.d dVar = (g8.d) objApply;
            g gVar = new g(this);
            while (true) {
                AtomicReference atomicReference = this.n;
                g gVar2 = (g) atomicReference.get();
                if (gVar2 == f3101q) {
                    return;
                }
                while (!atomicReference.compareAndSet(gVar2, gVar)) {
                    if (atomicReference.get() != gVar2) {
                        break;
                    }
                }
                if (gVar2 != null) {
                    l8.c.a(gVar2);
                }
                ((g8.b) dVar).b(gVar);
                return;
            }
        } catch (Throwable th) {
            f0.b0(th);
            this.p.dispose();
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.p, bVar)) {
            this.p = bVar;
            this.f3102j.onSubscribe(this);
        }
    }
}
