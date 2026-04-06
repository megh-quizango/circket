package na;

import d9.r0;
import ea.i;
import ea.j;
import ea.k;
import ja.v;
import ja.x;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import na.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(f.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(f.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(f.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2718a;
    public final j b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public f(int i10, int i11) {
        this.f2718a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(a5.a.h(i10, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(a5.a.h(i10, "The number of acquired permits should be in 0..").toString());
        }
        h hVar = new h(0L, null, 2);
        this.head$volatile = hVar;
        this.tail$volatile = hVar;
        this._availablePermits$volatile = i10 - i11;
        this.b = new j(this, 1);
    }

    public final void a(b.a aVar) {
        Object objA;
        long j10;
        h hVar;
        k kVar = aVar.f2714j;
        Object obj = aVar.k;
        b bVar = b.this;
        while (true) {
            int andDecrement = g.getAndDecrement(this);
            if (andDecrement <= this.f2718a) {
                r0 r0Var = r0.f1833a;
                if (andDecrement > 0) {
                    b.h.set(bVar, obj);
                    kVar.o(r0Var, new androidx.compose.runtime.k(9, bVar, aVar));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
                h hVar2 = (h) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f.getAndIncrement(this);
                d dVar = d.f2716j;
                long j11 = andIncrement / ((long) g.f);
                while (true) {
                    objA = ja.a.a(hVar2, j11, dVar);
                    if (!com.bumptech.glide.d.V(objA)) {
                        v vVarR = com.bumptech.glide.d.R(objA);
                        while (true) {
                            v vVar = (v) atomicReferenceFieldUpdater.get(this);
                            hVar = hVar2;
                            j10 = andIncrement;
                            if (vVar.l >= vVarR.l) {
                                break;
                            }
                            if (!vVarR.j()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarR)) {
                                if (atomicReferenceFieldUpdater.get(this) != vVar) {
                                    if (vVarR.f()) {
                                        vVarR.e();
                                    }
                                    hVar2 = hVar;
                                    andIncrement = j10;
                                }
                            }
                            if (vVar.f()) {
                                vVar.e();
                            }
                        }
                    } else {
                        j10 = andIncrement;
                        break;
                    }
                    hVar2 = hVar;
                    andIncrement = j10;
                }
                h hVar3 = (h) com.bumptech.glide.d.R(objA);
                AtomicReferenceArray atomicReferenceArray = hVar3.n;
                int i10 = (int) (j10 % ((long) g.f));
                while (!atomicReferenceArray.compareAndSet(i10, null, aVar)) {
                    if (atomicReferenceArray.get(i10) != null) {
                        x xVar = g.b;
                        x xVar2 = g.c;
                        while (!atomicReferenceArray.compareAndSet(i10, xVar, xVar2)) {
                            if (atomicReferenceArray.get(i10) != xVar) {
                                break;
                            }
                        }
                        b.h.set(bVar, obj);
                        kVar.o(r0Var, new androidx.compose.runtime.k(9, bVar, aVar));
                        return;
                    }
                }
                aVar.b(hVar3, i10);
                return;
            }
        }
    }

    public final void b() {
        int i10;
        Object objA;
        boolean z10;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i11 = this.f2718a;
            if (andIncrement >= i11) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i11).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            h hVar = (h) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = d.getAndIncrement(this);
            long j10 = andIncrement2 / ((long) g.f);
            e eVar = e.f2717j;
            while (true) {
                objA = ja.a.a(hVar, j10, eVar);
                if (com.bumptech.glide.d.V(objA)) {
                    break;
                }
                v vVarR = com.bumptech.glide.d.R(objA);
                while (true) {
                    v vVar = (v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.l >= vVarR.l) {
                        break;
                    }
                    if (!vVarR.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, vVar, vVarR)) {
                        if (atomicReferenceFieldUpdater.get(this) != vVar) {
                            if (vVarR.f()) {
                                vVarR.e();
                            }
                        }
                    }
                    if (vVar.f()) {
                        vVar.e();
                    }
                }
            }
            h hVar2 = (h) com.bumptech.glide.d.R(objA);
            AtomicReferenceArray atomicReferenceArray = hVar2.n;
            hVar2.b();
            z10 = false;
            if (hVar2.l <= j10) {
                int i12 = (int) (andIncrement2 % ((long) g.f));
                Object andSet = atomicReferenceArray.getAndSet(i12, g.b);
                if (andSet == null) {
                    int i13 = g.f2719a;
                    for (int i14 = 0; i14 < i13; i14++) {
                        if (atomicReferenceArray.get(i12) == g.c) {
                            z10 = true;
                            break;
                        }
                    }
                    x xVar = g.b;
                    x xVar2 = g.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i12, xVar, xVar2)) {
                            if (atomicReferenceArray.get(i12) != xVar) {
                                break;
                            }
                        } else {
                            z10 = true;
                            break;
                        }
                    }
                    z10 = !z10;
                } else if (andSet != g.e) {
                    boolean z11 = andSet instanceof i;
                    r0 r0Var = r0.f1833a;
                    if (!z11) {
                        if (!(andSet instanceof ma.b)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((ma.a) ((ma.b) andSet)).c(this, r0Var) == 0) {
                            z10 = true;
                            break;
                            break;
                        }
                    } else {
                        i iVar = (i) andSet;
                        x xVarP = iVar.p(r0Var, this.b);
                        if (xVarP != null) {
                            iVar.s(xVarP);
                            z10 = true;
                            break;
                            break;
                        }
                    }
                }
            }
        } while (!z10);
    }
}
