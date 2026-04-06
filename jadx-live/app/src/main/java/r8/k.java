package r8;

import ea.f0;
import g8.r;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends AtomicInteger implements r, i8.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final j f3105r = new j(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f3106j;
    public final k8.n k;
    public final boolean l;
    public final x8.c m = new x8.c();
    public final AtomicReference n = new AtomicReference();
    public i8.b o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3107q;

    public k(r rVar, k8.n nVar, boolean z10) {
        this.f3106j = rVar;
        this.k = nVar;
        this.l = z10;
    }

    public final void a() {
        AtomicReference atomicReference = this.n;
        j jVar = f3105r;
        j jVar2 = (j) atomicReference.getAndSet(jVar);
        if (jVar2 == null || jVar2 == jVar) {
            return;
        }
        l8.c.a(jVar2);
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        r rVar = this.f3106j;
        x8.c cVar = this.m;
        AtomicReference atomicReference = this.n;
        int iAddAndGet = 1;
        while (!this.f3107q) {
            if (cVar.get() != null && !this.l) {
                rVar.onError(x8.h.b(cVar));
                return;
            }
            boolean z10 = this.p;
            j jVar = (j) atomicReference.get();
            boolean z11 = jVar == null;
            if (z10 && z11) {
                Throwable thB = x8.h.b(cVar);
                if (thB != null) {
                    rVar.onError(thB);
                    return;
                } else {
                    rVar.onComplete();
                    return;
                }
            }
            if (z11 || jVar.k == null) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                while (!atomicReference.compareAndSet(jVar, null) && atomicReference.get() == jVar) {
                }
                rVar.onNext(jVar.k);
            }
        }
    }

    @Override // i8.b
    public final void dispose() {
        this.f3107q = true;
        this.o.dispose();
        a();
    }

    @Override // g8.r
    public final void onComplete() {
        this.p = true;
        b();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        x8.c cVar = this.m;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        if (!this.l) {
            a();
        }
        this.p = true;
        b();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        j jVar = f3105r;
        AtomicReference atomicReference = this.n;
        j jVar2 = (j) atomicReference.get();
        if (jVar2 != null) {
            l8.c.a(jVar2);
        }
        try {
            Object objApply = this.k.apply(obj);
            m8.i.b(objApply, "The mapper returned a null MaybeSource");
            g8.j jVar3 = (g8.j) objApply;
            j jVar4 = new j(this);
            while (true) {
                j jVar5 = (j) atomicReference.get();
                if (jVar5 == jVar) {
                    return;
                }
                while (!atomicReference.compareAndSet(jVar5, jVar4)) {
                    if (atomicReference.get() != jVar5) {
                        break;
                    }
                }
                ((g8.h) jVar3).b(jVar4);
                return;
            }
        } catch (Throwable th) {
            f0.b0(th);
            this.o.dispose();
            atomicReference.getAndSet(jVar);
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            this.f3106j.onSubscribe(this);
        }
    }
}
