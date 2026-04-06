package ea;

import androidx.media3.common.C;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class k extends n0 implements i, k9.d, l2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater o = AtomicIntegerFieldUpdater.newUpdater(k.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1950q = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final i9.e m;
    public final i9.j n;

    public k(i9.e<Object> eVar, int i10) {
        super(i10);
        this.m = eVar;
        this.n = eVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = b.f1929j;
    }

    public static Object D(v1 v1Var, Object obj, int i10, s9.f fVar) {
        if (obj instanceof v) {
            return obj;
        }
        if (i10 != 1 && i10 != 2) {
            return obj;
        }
        if (fVar != null || (v1Var instanceof h)) {
            return new u(obj, v1Var instanceof h ? (h) v1Var : null, fVar, null, null, 16, null);
        }
        return obj;
    }

    public static void y(v1 v1Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + v1Var + ", already has " + obj).toString());
    }

    public final void A() {
        i9.e eVar = this.m;
        Throwable th = null;
        ja.f fVar = eVar instanceof ja.f ? (ja.f) eVar : null;
        if (fVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ja.f.f2427q;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(fVar);
                ja.x xVar = ja.g.b;
                if (obj == xVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(fVar, xVar, this)) {
                        if (atomicReferenceFieldUpdater.get(fVar) != xVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            l();
            g(th);
        }
    }

    public final void B(Object obj, s9.f fVar) {
        C(obj, this.l, fVar);
    }

    public final void C(Object obj, int i10, s9.f fVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof v1) {
                Object objD = D((v1) obj2, obj, i10, fVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!x()) {
                    l();
                }
                n(i10);
                return;
            }
            if (obj2 instanceof m) {
                m mVar = (m) obj2;
                if (m.c.compareAndSet(mVar, 0, 1)) {
                    if (fVar != null) {
                        j(fVar, mVar.f1969a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    @Override // ea.n0
    public final void a(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof v1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof v) {
                return;
            }
            if (!(obj instanceof u)) {
                cancellationException2 = cancellationException;
                u uVar = new u(obj, null, null, null, cancellationException2, 14, null);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, uVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            u uVar2 = (u) obj;
            if (uVar2.e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            u uVarA = u.a(uVar2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, uVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    cancellationException2 = cancellationException;
                }
            }
            h hVar = uVar2.b;
            if (hVar != null) {
                i(hVar, cancellationException);
            }
            s9.f fVar = uVar2.c;
            if (fVar != null) {
                j(fVar, cancellationException, uVar2.f1966a);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // ea.l2
    public final void b(ja.v vVar, int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = o;
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        w(vVar);
    }

    @Override // ea.n0
    public final i9.e c() {
        return this.m;
    }

    @Override // ea.n0
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // ea.n0
    public final Object e(Object obj) {
        return obj instanceof u ? ((u) obj).f1966a : obj;
    }

    @Override // ea.i
    public final boolean g(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof v1)) {
                return false;
            }
            m mVar = new m(this, th, (obj instanceof h) || (obj instanceof ja.v));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            v1 v1Var = (v1) obj;
            if (v1Var instanceof h) {
                i((h) obj, th);
            } else if (v1Var instanceof ja.v) {
                k((ja.v) obj, th);
            }
            if (!x()) {
                l();
            }
            n(this.l);
            return true;
        }
    }

    @Override // k9.d
    public final k9.d getCallerFrame() {
        i9.e eVar = this.m;
        if (eVar instanceof k9.d) {
            return (k9.d) eVar;
        }
        return null;
    }

    @Override // i9.e
    public final i9.j getContext() {
        return this.n;
    }

    @Override // ea.n0
    public final Object h() {
        return p.get(this);
    }

    public final void i(h hVar, Throwable th) {
        try {
            hVar.a(th);
        } catch (Throwable th2) {
            f0.F(this.n, new w("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // ea.i
    public final boolean isActive() {
        return p.get(this) instanceof v1;
    }

    public final void j(s9.f fVar, Throwable th, Object obj) {
        i9.j jVar = this.n;
        try {
            fVar.invoke(th, obj, jVar);
        } catch (Throwable th2) {
            f0.F(jVar, new w("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void k(ja.v vVar, Throwable th) {
        i9.j jVar = this.n;
        int i10 = o.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            vVar.h(jVar, i10);
        } catch (Throwable th2) {
            f0.F(jVar, new w("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1950q;
        r0 r0Var = (r0) atomicReferenceFieldUpdater.get(this);
        if (r0Var == null) {
            return;
        }
        r0Var.dispose();
        atomicReferenceFieldUpdater.set(this, u1.f1968j);
    }

    @Override // ea.i
    public final void m(y yVar) {
        i9.e eVar = this.m;
        ja.f fVar = eVar instanceof ja.f ? (ja.f) eVar : null;
        C(d9.r0.f1833a, (fVar != null ? fVar.m : null) == yVar ? 4 : this.l, null);
    }

    public final void n(int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = o;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z10 = i10 == 4;
                i9.e eVar = this.m;
                if (!z10 && (eVar instanceof ja.f)) {
                    boolean z11 = i10 == 1 || i10 == 2;
                    int i13 = this.l;
                    if (z11 == (i13 == 1 || i13 == 2)) {
                        ja.f fVar = (ja.f) eVar;
                        y yVar = fVar.m;
                        i9.j context = fVar.n.getContext();
                        if (yVar.isDispatchNeeded(context)) {
                            yVar.dispatch(context, this);
                            return;
                        }
                        v0 v0VarA = d2.a();
                        if (v0VarA.f1970j >= 4294967296L) {
                            v0VarA.h(this);
                            return;
                        }
                        v0VarA.k(true);
                        try {
                            com.bumptech.glide.d.i0(this, eVar, true);
                            do {
                            } while (v0VarA.m());
                        } finally {
                            try {
                            } finally {
                            }
                        }
                        return;
                    }
                }
                com.bumptech.glide.d.i0(this, eVar, z10);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 1073741824 + (536870911 & i11)));
    }

    @Override // ea.i
    public final void o(Object obj, s9.c cVar) {
        C(obj, this.l, cVar != null ? new j(cVar, 0) : null);
    }

    @Override // ea.i
    public final ja.x p(Object obj, s9.f fVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof v1)) {
                return null;
            }
            Object objD = D((v1) obj2, obj, this.l, fVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!x()) {
                l();
            }
            return l.f1952a;
        }
    }

    @Override // ea.i
    public final void q(s9.c cVar) {
        w(new g(cVar));
    }

    public Throwable r(n1 n1Var) {
        return n1Var.d();
    }

    @Override // i9.e
    public final void resumeWith(Object obj) {
        Throwable thA = d9.u.a(obj);
        if (thA != null) {
            obj = new v(thA, false, 2, null);
        }
        C(obj, this.l, null);
    }

    @Override // ea.i
    public final void s(Object obj) {
        n(this.l);
    }

    public final Object t() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        i1 i1Var;
        boolean zX = x();
        do {
            atomicIntegerFieldUpdater = o;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zX) {
                    A();
                }
                Object obj = p.get(this);
                if (obj instanceof v) {
                    throw ((v) obj).f1969a;
                }
                int i12 = this.l;
                if ((i12 != 1 && i12 != 2) || (i1Var = (i1) this.n.get(h1.f1945j)) == null || i1Var.isActive()) {
                    return e(obj);
                }
                CancellationException cancellationExceptionD = i1Var.d();
                a(cancellationExceptionD);
                throw cancellationExceptionD;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, C.BUFFER_FLAG_LAST_SAMPLE + (536870911 & i10)));
        if (((r0) f1950q.get(this)) == null) {
            v();
        }
        if (zX) {
            A();
        }
        return j9.a.f2417j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(z());
        sb.append('(');
        sb.append(f0.c0(this.m));
        sb.append("){");
        Object obj = p.get(this);
        sb.append(obj instanceof v1 ? "Active" : obj instanceof m ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(f0.w(this));
        return sb.toString();
    }

    public final void u() {
        r0 r0VarV = v();
        if (r0VarV == null || (p.get(this) instanceof v1)) {
            return;
        }
        r0VarV.dispose();
        f1950q.set(this, u1.f1968j);
    }

    public final r0 v() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i1 i1Var = (i1) this.n.get(h1.f1945j);
        if (i1Var == null) {
            return null;
        }
        r0 r0VarG = f0.G(i1Var, true, new n(this));
        do {
            atomicReferenceFieldUpdater = f1950q;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, r0VarG)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return r0VarG;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a2, code lost:
    
        y(r10, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a5, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(ea.v1 r10) {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = ea.k.p
            java.lang.Object r2 = r0.get(r9)
            boolean r1 = r2 instanceof ea.b
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r9, r2, r10)
            if (r1 == 0) goto L12
            goto L99
        L12:
            java.lang.Object r1 = r0.get(r9)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof ea.h
            r3 = 0
            if (r1 != 0) goto La2
            boolean r1 = r2 instanceof ja.v
            if (r1 != 0) goto La2
            boolean r1 = r2 instanceof ea.v
            if (r1 == 0) goto L4d
            r0 = r2
            ea.v r0 = (ea.v) r0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = ea.v.b
            r4 = 0
            r5 = 1
            boolean r1 = r1.compareAndSet(r0, r4, r5)
            if (r1 == 0) goto L49
            boolean r1 = r2 instanceof ea.m
            if (r1 == 0) goto L99
            java.lang.Throwable r0 = r0.f1969a
            boolean r1 = r10 instanceof ea.h
            if (r1 == 0) goto L43
            ea.h r10 = (ea.h) r10
            r9.i(r10, r0)
            return
        L43:
            ja.v r10 = (ja.v) r10
            r9.k(r10, r0)
            return
        L49:
            y(r10, r2)
            throw r3
        L4d:
            boolean r1 = r2 instanceof ea.u
            if (r1 == 0) goto L80
            r1 = r2
            ea.u r1 = (ea.u) r1
            ea.h r4 = r1.b
            if (r4 != 0) goto L7c
            boolean r4 = r10 instanceof ja.v
            if (r4 == 0) goto L5d
            goto L99
        L5d:
            r4 = r10
            ea.h r4 = (ea.h) r4
            java.lang.Throwable r5 = r1.e
            if (r5 == 0) goto L68
            r9.i(r4, r5)
            return
        L68:
            r5 = 29
            ea.u r1 = ea.u.a(r1, r4, r3, r5)
        L6e:
            boolean r3 = r0.compareAndSet(r9, r2, r1)
            if (r3 == 0) goto L75
            goto L99
        L75:
            java.lang.Object r3 = r0.get(r9)
            if (r3 == r2) goto L6e
            goto L0
        L7c:
            y(r10, r2)
            throw r3
        L80:
            boolean r1 = r10 instanceof ja.v
            if (r1 == 0) goto L85
            goto L99
        L85:
            r3 = r10
            ea.h r3 = (ea.h) r3
            ea.u r1 = new ea.u
            r7 = 28
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
        L93:
            boolean r3 = r0.compareAndSet(r9, r2, r1)
            if (r3 == 0) goto L9a
        L99:
            return
        L9a:
            java.lang.Object r3 = r0.get(r9)
            if (r3 == r2) goto L93
            goto L0
        La2:
            y(r10, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.k.w(ea.v1):void");
    }

    public final boolean x() {
        if (this.l != 2) {
            return false;
        }
        i9.e eVar = this.m;
        kotlin.jvm.internal.s.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ja.f.f2427q.get((ja.f) eVar) != null;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
