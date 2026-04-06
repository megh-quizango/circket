package r8;

import ea.f0;
import g8.r;
import g8.w;
import g8.y;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends AtomicInteger implements r, i8.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final m f3110r = new m(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f3111j;
    public final k8.n k;
    public final boolean l;
    public final x8.c m = new x8.c();
    public final AtomicReference n = new AtomicReference();
    public i8.b o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3112q;

    public n(r rVar, k8.n nVar, boolean z10) {
        this.f3111j = rVar;
        this.k = nVar;
        this.l = z10;
    }

    public final void a() {
        AtomicReference atomicReference = this.n;
        m mVar = f3110r;
        m mVar2 = (m) atomicReference.getAndSet(mVar);
        if (mVar2 == null || mVar2 == mVar) {
            return;
        }
        l8.c.a(mVar2);
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        r rVar = this.f3111j;
        x8.c cVar = this.m;
        AtomicReference atomicReference = this.n;
        int iAddAndGet = 1;
        while (!this.f3112q) {
            if (cVar.get() != null && !this.l) {
                rVar.onError(x8.h.b(cVar));
                return;
            }
            boolean z10 = this.p;
            m mVar = (m) atomicReference.get();
            boolean z11 = mVar == null;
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
            if (z11 || mVar.k == null) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                while (!atomicReference.compareAndSet(mVar, null) && atomicReference.get() == mVar) {
                }
                rVar.onNext(mVar.k);
            }
        }
    }

    @Override // i8.b
    public final void dispose() {
        this.f3112q = true;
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
        m mVar = f3110r;
        AtomicReference atomicReference = this.n;
        m mVar2 = (m) atomicReference.get();
        if (mVar2 != null) {
            l8.c.a(mVar2);
        }
        try {
            Object objApply = this.k.apply(obj);
            m8.i.b(objApply, "The mapper returned a null SingleSource");
            y yVar = (y) objApply;
            m mVar3 = new m(this);
            while (true) {
                m mVar4 = (m) atomicReference.get();
                if (mVar4 == mVar) {
                    return;
                }
                while (!atomicReference.compareAndSet(mVar4, mVar3)) {
                    if (atomicReference.get() != mVar4) {
                        break;
                    }
                }
                ((w) yVar).b(mVar3);
                return;
            }
        } catch (Throwable th) {
            f0.b0(th);
            this.o.dispose();
            atomicReference.getAndSet(mVar);
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            this.f3111j.onSubscribe(this);
        }
    }
}
