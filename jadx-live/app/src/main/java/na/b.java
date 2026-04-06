package na;

import d9.r0;
import ea.f0;
import ea.i;
import ea.k;
import ea.l2;
import ea.y;
import i9.j;
import ja.v;
import ja.x;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends f implements na.a {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class a implements i, l2 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final k f2714j;
        public final Object k;

        public a(k kVar, Object obj) {
            this.f2714j = kVar;
            this.k = obj;
        }

        @Override // ea.l2
        public final void b(v vVar, int i10) {
            this.f2714j.b(vVar, i10);
        }

        @Override // ea.i
        public final boolean g(Throwable th) {
            return this.f2714j.g(th);
        }

        @Override // i9.e
        public final j getContext() {
            return this.f2714j.n;
        }

        @Override // ea.i
        public final boolean isActive() {
            return this.f2714j.isActive();
        }

        @Override // ea.i
        public final void m(y yVar) {
            this.f2714j.m(yVar);
        }

        @Override // ea.i
        public final void o(Object obj, s9.c cVar) {
            this.f2714j.o((r0) obj, cVar);
        }

        @Override // ea.i
        public final x p(Object obj, s9.f fVar) {
            b bVar = b.this;
            ga.b bVar2 = new ga.b(2, bVar, this);
            x xVarP = this.f2714j.p((r0) obj, bVar2);
            if (xVarP != null) {
                b.h.set(bVar, this.k);
            }
            return xVarP;
        }

        @Override // ea.i
        public final void q(s9.c cVar) {
            this.f2714j.q(cVar);
        }

        @Override // i9.e
        public final void resumeWith(Object obj) {
            this.f2714j.resumeWith(obj);
        }

        @Override // ea.i
        public final void s(Object obj) {
            this.f2714j.s(obj);
        }
    }

    public b(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : c.f2715a;
    }

    public final boolean c() {
        return Math.max(f.g.get(this), 0) == 0;
    }

    public final Object d(i9.e eVar) {
        boolean zE = e(null);
        r0 r0Var = r0.f1833a;
        if (!zE) {
            k kVarO = com.bumptech.glide.d.O(j9.f.b(eVar));
            try {
                a(new a(kVarO, null));
                Object objT = kVarO.t();
                j9.a aVar = j9.a.f2417j;
                if (objT != aVar) {
                    objT = r0Var;
                }
                if (objT == aVar) {
                    return objT;
                }
            } catch (Throwable th) {
                kVarO.A();
                throw th;
            }
        }
        return r0Var;
    }

    public final boolean e(Object obj) {
        int i10;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f.g;
            int i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = this.f2718a;
            if (i11 > i12) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 > i12) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i12));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                if (i11 <= 0) {
                    if (obj == null) {
                        return false;
                    }
                    while (c()) {
                        Object obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 != c.f2715a) {
                            if (obj2 != obj) {
                                return false;
                            }
                            throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
                        }
                    }
                } else if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    return true;
                }
            }
        }
    }

    public final void f(Object obj) {
        while (c()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            x xVar = c.f2715a;
            if (obj2 != xVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, xVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    b();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + f0.w(this) + "[isLocked=" + c() + ",owner=" + h.get(this) + ']';
    }
}
