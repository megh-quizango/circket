package ga;

import androidx.collection.SieveCacheKt;
import d9.r0;
import ea.f0;
import ea.l2;
import ja.d0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.p0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c implements h {
    public static final /* synthetic */ AtomicLongFieldUpdater l = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater m = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater o = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2187q = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2188r = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2189s = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2190t = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2191j;
    public final s9.c k;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class a implements j, l2 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Object f2192j = f.p;
        public ea.k k;

        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:58:0x0106 A[Catch: all -> 0x008f, TryCatch #0 {all -> 0x008f, blocks: (B:32:0x0080, B:34:0x008a, B:39:0x0095, B:41:0x009d, B:42:0x00a0, B:43:0x00a8, B:45:0x00b4, B:47:0x00c5, B:48:0x00ce, B:49:0x00d9, B:51:0x00ef, B:55:0x00fa, B:57:0x0102, B:58:0x0106, B:60:0x010a, B:62:0x0112, B:63:0x0116, B:65:0x011a, B:67:0x0125, B:73:0x0143, B:68:0x012b, B:69:0x0132, B:70:0x0133, B:72:0x013e), top: B:83:0x0080 }] */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0102 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(k9.c r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 356
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ga.c.a.a(k9.c):java.lang.Object");
        }

        @Override // ea.l2
        public final void b(ja.v vVar, int i10) {
            ea.k kVar = this.k;
            if (kVar != null) {
                kVar.b(vVar, i10);
            }
        }

        public final Object c() throws Throwable {
            Object obj = this.f2192j;
            ja.x xVar = f.p;
            if (obj == xVar) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f2192j = xVar;
            if (obj != f.l) {
                return obj;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.l;
            Throwable thS = c.this.s();
            int i10 = ja.w.f2439a;
            throw thS;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b implements l2 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ ea.k f2193j;
        public final ea.i k;

        public b(ea.i iVar) {
            kotlin.jvm.internal.s.e(iVar, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.f2193j = (ea.k) iVar;
            this.k = iVar;
        }

        @Override // ea.l2
        public final void b(ja.v vVar, int i10) {
            this.f2193j.b(vVar, i10);
        }
    }

    public c(int i10, s9.c cVar) {
        this.f2191j = i10;
        this.k = cVar;
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        o oVar = f.f2196a;
        this.bufferEnd$volatile = i10 != 0 ? i10 != Integer.MAX_VALUE ? i10 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = n.get(this);
        o oVar2 = new o(0L, null, this, 3);
        this.sendSegment$volatile = oVar2;
        this.receiveSegment$volatile = oVar2;
        if (y()) {
            oVar2 = f.f2196a;
            kotlin.jvm.internal.s.e(oVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = oVar2;
        this._closeCause$volatile = f.f2201s;
    }

    public static final o a(c cVar, long j10, o oVar) {
        Object objA;
        c cVar2;
        o oVar2 = f.f2196a;
        e eVar = e.f2195j;
        loop0: while (true) {
            objA = ja.a.a(oVar, j10, eVar);
            if (!com.bumptech.glide.d.V(objA)) {
                ja.v vVarR = com.bumptech.glide.d.R(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
                    ja.v vVar = (ja.v) atomicReferenceFieldUpdater.get(cVar);
                    if (vVar.l >= vVarR.l) {
                        break loop0;
                    }
                    if (!vVarR.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(cVar, vVar, vVarR)) {
                        if (atomicReferenceFieldUpdater.get(cVar) != vVar) {
                            if (vVarR.f()) {
                                vVarR.e();
                            }
                        }
                    }
                    if (vVar.f()) {
                        vVar.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zV = com.bumptech.glide.d.V(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater = m;
        if (zV) {
            cVar.r();
            if (oVar.l * ((long) f.b) < atomicLongFieldUpdater.get(cVar)) {
                oVar.b();
                return null;
            }
        } else {
            o oVar3 = (o) com.bumptech.glide.d.R(objA);
            long j11 = oVar3.l;
            if (j11 <= j10) {
                return oVar3;
            }
            long j12 = ((long) f.b) * j11;
            while (true) {
                long j13 = l.get(cVar);
                long j14 = 1152921504606846975L & j13;
                if (j14 >= j12) {
                    cVar2 = cVar;
                    break;
                }
                cVar2 = cVar;
                if (l.compareAndSet(cVar2, j13, (((long) ((int) (j13 >> 60))) << 60) + j14)) {
                    break;
                }
                cVar = cVar2;
            }
            if (j11 * ((long) f.b) < atomicLongFieldUpdater.get(cVar2)) {
                oVar3.b();
            }
        }
        return null;
    }

    public static final void b(c cVar, Object obj, ea.k kVar) {
        s9.c cVar2 = cVar.k;
        if (cVar2 != null) {
            f0.i(cVar2, obj, kVar.n);
        }
        Throwable thT = cVar.t();
        int i10 = d9.u.f1836j;
        kVar.resumeWith(com.bumptech.glide.d.D(thT));
    }

    public static final int c(c cVar, o oVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        oVar.n(i10, obj);
        if (z10) {
            return cVar.F(oVar, i10, obj, j10, obj2, z10);
        }
        Object objL = oVar.l(i10);
        if (objL == null) {
            if (cVar.g(j10)) {
                if (oVar.k(i10, null, f.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (oVar.k(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof l2) {
            oVar.n(i10, null);
            if (cVar.C(objL, obj)) {
                oVar.o(i10, f.f2197i);
                return 0;
            }
            ja.x xVar = f.k;
            if (oVar.o.getAndSet((i10 * 2) + 1, xVar) == xVar) {
                return 5;
            }
            oVar.m(i10, true);
            return 5;
        }
        return cVar.F(oVar, i10, obj, j10, obj2, z10);
    }

    public static void v(c cVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = o;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & SieveCacheKt.NodeVisitedBit) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & SieveCacheKt.NodeVisitedBit) != 0) {
            }
        }
    }

    public final Object A(i9.e eVar, Object obj) {
        d0 d0VarJ;
        ea.k kVar = new ea.k(j9.f.b(eVar), 1);
        kVar.u();
        s9.c cVar = this.k;
        if (cVar == null || (d0VarJ = f0.j(cVar, obj, null)) == null) {
            Throwable thT = t();
            int i10 = d9.u.f1836j;
            kVar.resumeWith(com.bumptech.glide.d.D(thT));
        } else {
            d9.g.a(d0VarJ, t());
            int i11 = d9.u.f1836j;
            kVar.resumeWith(com.bumptech.glide.d.D(d0VarJ));
        }
        Object objT = kVar.t();
        return objT == j9.a.f2417j ? objT : r0.f1833a;
    }

    public final void B(l2 l2Var, boolean z10) {
        if (l2Var instanceof b) {
            ea.i iVar = ((b) l2Var).k;
            int i10 = d9.u.f1836j;
            iVar.resumeWith(Boolean.FALSE);
            return;
        }
        if (l2Var instanceof ea.i) {
            i9.e eVar = (i9.e) l2Var;
            int i11 = d9.u.f1836j;
            eVar.resumeWith(com.bumptech.glide.d.D(z10 ? s() : t()));
            return;
        }
        if (l2Var instanceof x) {
            ea.k kVar = ((x) l2Var).f2210j;
            int i12 = d9.u.f1836j;
            l lVar = n.b;
            Throwable thQ = q();
            lVar.getClass();
            kVar.resumeWith(new n(l.a(thQ)));
            return;
        }
        if (!(l2Var instanceof a)) {
            if (l2Var instanceof ma.b) {
                ((ma.a) ((ma.b) l2Var)).c(this, f.l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + l2Var).toString());
            }
        }
        a aVar = (a) l2Var;
        ea.k kVar2 = aVar.k;
        kotlin.jvm.internal.s.d(kVar2);
        aVar.k = null;
        aVar.f2192j = f.l;
        Throwable thQ2 = c.this.q();
        if (thQ2 == null) {
            int i13 = d9.u.f1836j;
            kVar2.resumeWith(Boolean.FALSE);
        } else {
            int i14 = d9.u.f1836j;
            kVar2.resumeWith(com.bumptech.glide.d.D(thQ2));
        }
    }

    public final boolean C(Object obj, Object obj2) {
        if (obj instanceof ma.b) {
            return ((ma.a) ((ma.b) obj)).c(this, obj2) == 0;
        }
        boolean z10 = obj instanceof x;
        s9.c cVar = this.k;
        if (z10) {
            ea.k kVar = ((x) obj).f2210j;
            n.b.getClass();
            return f.a(kVar, new n(obj2), cVar != null ? new d(3, this, c.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, 1) : null);
        }
        if (!(obj instanceof a)) {
            if (obj instanceof ea.i) {
                return f.a((ea.i) obj, obj2, cVar != null ? d() : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        a aVar = (a) obj;
        ea.k kVar2 = aVar.k;
        kotlin.jvm.internal.s.d(kVar2);
        aVar.k = null;
        aVar.f2192j = obj2;
        Boolean bool = Boolean.TRUE;
        s9.c cVar2 = c.this.k;
        return f.a(kVar2, bool, cVar2 != null ? new ga.b(0, cVar2, obj2) : null);
    }

    public final boolean D(Object obj, o oVar, int i10) {
        ma.d dVar;
        boolean z10 = obj instanceof ea.i;
        r0 r0Var = r0.f1833a;
        if (z10) {
            return f.a((ea.i) obj, r0Var, null);
        }
        if (!(obj instanceof ma.b)) {
            if (obj instanceof b) {
                return f.a(((b) obj).k, Boolean.TRUE, null);
            }
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int iC = ((ma.a) obj).c(this, r0Var);
        ja.x xVar = ma.c.f2654a;
        if (iC == 0) {
            dVar = ma.d.f2655j;
        } else if (iC == 1) {
            dVar = ma.d.k;
        } else if (iC == 2) {
            dVar = ma.d.l;
        } else {
            if (iC != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iC).toString());
            }
            dVar = ma.d.m;
        }
        if (dVar == ma.d.k) {
            oVar.n(i10, null);
        }
        return dVar == ma.d.f2655j;
    }

    public final Object E(o oVar, int i10, long j10, Object obj) {
        AtomicReferenceArray atomicReferenceArray = oVar.o;
        Object objL = oVar.l(i10);
        AtomicLongFieldUpdater atomicLongFieldUpdater = l;
        if (objL == null) {
            if (j10 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return f.n;
                }
                if (oVar.k(i10, objL, obj)) {
                    o();
                    return f.m;
                }
            }
        } else if (objL == f.d && oVar.k(i10, objL, f.f2197i)) {
            o();
            Object obj2 = atomicReferenceArray.get(i10 * 2);
            oVar.n(i10, null);
            return obj2;
        }
        while (true) {
            Object objL2 = oVar.l(i10);
            if (objL2 == null || objL2 == f.e) {
                if (j10 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (oVar.k(i10, objL2, f.h)) {
                        o();
                        return f.o;
                    }
                } else {
                    if (obj == null) {
                        return f.n;
                    }
                    if (oVar.k(i10, objL2, obj)) {
                        o();
                        return f.m;
                    }
                }
            } else if (objL2 != f.d) {
                ja.x xVar = f.f2198j;
                if (objL2 == xVar) {
                    return f.o;
                }
                if (objL2 == f.h) {
                    return f.o;
                }
                if (objL2 == f.l) {
                    o();
                    return f.o;
                }
                if (objL2 != f.g && oVar.k(i10, objL2, f.f)) {
                    boolean z10 = objL2 instanceof a0;
                    if (z10) {
                        objL2 = ((a0) objL2).f2185a;
                    }
                    if (D(objL2, oVar, i10)) {
                        oVar.o(i10, f.f2197i);
                        o();
                        Object obj3 = atomicReferenceArray.get(i10 * 2);
                        oVar.n(i10, null);
                        return obj3;
                    }
                    oVar.o(i10, xVar);
                    oVar.i();
                    if (z10) {
                        o();
                    }
                    return f.o;
                }
            } else if (oVar.k(i10, objL2, f.f2197i)) {
                o();
                Object obj4 = atomicReferenceArray.get(i10 * 2);
                oVar.n(i10, null);
                return obj4;
            }
        }
    }

    public final int F(o oVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        while (true) {
            Object objL = oVar.l(i10);
            if (objL == null) {
                if (!g(j10) || z10) {
                    if (z10) {
                        if (oVar.k(i10, null, f.f2198j)) {
                            oVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (oVar.k(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (oVar.k(i10, null, f.d)) {
                    break;
                }
            } else {
                if (objL != f.e) {
                    ja.x xVar = f.k;
                    if (objL == xVar) {
                        oVar.n(i10, null);
                        return 5;
                    }
                    if (objL == f.h) {
                        oVar.n(i10, null);
                        return 5;
                    }
                    if (objL == f.l) {
                        oVar.n(i10, null);
                        r();
                        return 4;
                    }
                    oVar.n(i10, null);
                    if (objL instanceof a0) {
                        objL = ((a0) objL).f2185a;
                    }
                    if (C(objL, obj)) {
                        oVar.o(i10, f.f2197i);
                        return 0;
                    }
                    if (oVar.o.getAndSet((i10 * 2) + 1, xVar) != xVar) {
                        oVar.m(i10, true);
                    }
                    return 5;
                }
                if (oVar.k(i10, objL, f.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void G(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        c cVar = this;
        if (cVar.y()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = n;
            if (atomicLongFieldUpdater.get(cVar) > j10) {
                break;
            } else {
                cVar = this;
            }
        }
        int i10 = f.c;
        int i11 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = o;
            if (i11 < i10) {
                long j11 = atomicLongFieldUpdater.get(cVar);
                if (j11 == (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) && j11 == atomicLongFieldUpdater.get(cVar)) {
                    return;
                } else {
                    i11++;
                }
            } else {
                while (true) {
                    long j12 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j12, (j12 & 4611686018427387903L) + SieveCacheKt.NodeVisitedBit)) {
                        break;
                    } else {
                        cVar = this;
                    }
                }
                while (true) {
                    long j13 = atomicLongFieldUpdater.get(cVar);
                    long j14 = atomicLongFieldUpdater2.get(cVar);
                    long j15 = j14 & 4611686018427387903L;
                    boolean z10 = (j14 & SieveCacheKt.NodeVisitedBit) != 0;
                    if (j13 == j15 && j13 == atomicLongFieldUpdater.get(cVar)) {
                        break;
                    }
                    if (z10) {
                        cVar = this;
                    } else {
                        cVar = this;
                        atomicLongFieldUpdater2.compareAndSet(cVar, j14, SieveCacheKt.NodeVisitedBit + j15);
                    }
                }
                while (true) {
                    long j16 = atomicLongFieldUpdater2.get(cVar);
                    if (atomicLongFieldUpdater2.compareAndSet(cVar, j16, j16 & 4611686018427387903L)) {
                        return;
                    } else {
                        cVar = this;
                    }
                }
            }
        }
    }

    @Override // ga.y
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        i(cancellationException, true);
    }

    public final d d() {
        return new d(3, this, c.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x018a, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        b(r1, r4, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0174 A[RETURN] */
    @Override // ga.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(i9.e r24, java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.c.e(i9.e, java.lang.Object):java.lang.Object");
    }

    @Override // ga.y
    public final Object f(i9.e eVar) throws Throwable {
        o oVarP;
        c cVar = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2187q;
        o oVar = (o) atomicReferenceFieldUpdater.get(cVar);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = l;
            boolean z10 = true;
            if (cVar.w(atomicLongFieldUpdater.get(cVar), true)) {
                Throwable thS = s();
                int i10 = ja.w.f2439a;
                throw thS;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = m;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(cVar);
            long j10 = f.b;
            long j11 = andIncrement / j10;
            int i11 = (int) (andIncrement % j10);
            if (oVar.l != j11) {
                o oVarP2 = cVar.p(j11, oVar);
                if (oVarP2 == null) {
                    continue;
                } else {
                    oVar = oVarP2;
                }
            }
            Object objE = cVar.E(oVar, i11, andIncrement, null);
            ja.x xVar = f.m;
            if (objE == xVar) {
                throw new IllegalStateException("unexpected");
            }
            ja.x xVar2 = f.o;
            if (objE != xVar2) {
                if (objE != f.n) {
                    oVar.b();
                    return objE;
                }
                ea.k kVarO = com.bumptech.glide.d.O(j9.f.b(eVar));
                c cVar2 = this;
                try {
                    Object objE2 = cVar2.E(oVar, i11, andIncrement, kVarO);
                    if (objE2 == xVar) {
                        kVarO.b(oVar, i11);
                    } else {
                        s9.c cVar3 = cVar2.k;
                        if (objE2 == xVar2) {
                            if (andIncrement < cVar2.u()) {
                                oVar.b();
                            }
                            o oVar2 = (o) atomicReferenceFieldUpdater.get(cVar2);
                            while (true) {
                                if (cVar2.w(atomicLongFieldUpdater.get(cVar2), z10)) {
                                    int i12 = d9.u.f1836j;
                                    kVarO.resumeWith(com.bumptech.glide.d.D(cVar2.s()));
                                    break;
                                }
                                long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(cVar2);
                                long j12 = f.b;
                                long j13 = andIncrement2 / j12;
                                int i13 = (int) (andIncrement2 % j12);
                                AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                if (oVar2.l != j13) {
                                    oVarP = cVar2.p(j13, oVar2);
                                    if (oVarP == null) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        z10 = true;
                                    }
                                } else {
                                    oVarP = oVar2;
                                }
                                Object objE3 = cVar2.E(oVarP, i13, andIncrement2, kVarO);
                                if (objE3 == f.m) {
                                    kVarO.b(oVarP, i13);
                                    break;
                                }
                                if (objE3 == f.o) {
                                    if (andIncrement2 < u()) {
                                        oVarP.b();
                                    }
                                    z10 = true;
                                    cVar2 = this;
                                    oVar2 = oVarP;
                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                } else {
                                    if (objE3 == f.n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    oVarP.b();
                                    kVarO.B(objE3, cVar3 != null ? d() : null);
                                }
                            }
                        } else {
                            oVar.b();
                            kVarO.B(objE2, cVar3 != null ? d() : null);
                        }
                    }
                    Object objT = kVarO.t();
                    j9.a aVar = j9.a.f2417j;
                    return objT;
                } catch (Throwable th) {
                    kVarO.A();
                    throw th;
                }
            }
            if (andIncrement < u()) {
                oVar.b();
            }
            cVar = this;
        }
    }

    public final boolean g(long j10) {
        return j10 < n.get(this) || j10 < m.get(this) + ((long) this.f2191j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d2, code lost:
    
        ga.n.b.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d7, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d8 A[SYNTHETIC] */
    @Override // ga.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.c.h(java.lang.Object):java.lang.Object");
    }

    public final boolean i(Throwable th, boolean z10) {
        c cVar;
        boolean z11;
        long j10;
        long j11;
        long j12;
        Object obj;
        long j13;
        long j14;
        AtomicLongFieldUpdater atomicLongFieldUpdater = l;
        if (!z10) {
            cVar = this;
            break;
        }
        do {
            j14 = atomicLongFieldUpdater.get(this);
            if (((int) (j14 >> 60)) != 0) {
                cVar = this;
                break;
            }
            o oVar = f.f2196a;
            cVar = this;
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j14, (j14 & 1152921504606846975L) + (((long) 1) << 60)));
        ja.x xVar = f.f2201s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2189s;
            if (atomicReferenceFieldUpdater.compareAndSet(this, xVar, th)) {
                z11 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != xVar) {
                z11 = false;
                break;
            }
        }
        if (z10) {
            do {
                j13 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j13, (((long) 3) << 60) + (j13 & 1152921504606846975L)));
        } else {
            do {
                j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 >> 60);
                if (i10 == 0) {
                    j11 = j10 & 1152921504606846975L;
                    j12 = 2;
                } else {
                    if (i10 != 1) {
                        break;
                    }
                    j11 = j10 & 1152921504606846975L;
                    j12 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j10, (j12 << 60) + j11));
        }
        r();
        if (z11) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2190t;
                obj = atomicReferenceFieldUpdater2.get(this);
                ja.x xVar2 = obj == null ? f.f2199q : f.f2200r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, xVar2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                p0.d(1, obj);
                ((s9.c) obj).invoke(q());
                return z11;
            }
        }
        return z11;
    }

    @Override // ga.y
    public final j iterator() {
        return new a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        r1 = (ga.o) ((ja.b) ja.b.k.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ga.o j(long r13) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.c.j(long):ga.o");
    }

    @Override // ga.y
    public final Object k() {
        o oVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = m;
        long j10 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = l;
        long j11 = atomicLongFieldUpdater2.get(this);
        if (w(j11, true)) {
            l lVar = n.b;
            Throwable thQ = q();
            lVar.getClass();
            return l.a(thQ);
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            n.b.getClass();
            return n.c;
        }
        Object obj = f.k;
        o oVar2 = (o) f2187q.get(this);
        while (!w(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j12 = f.b;
            long j13 = andIncrement / j12;
            int i10 = (int) (andIncrement % j12);
            if (oVar2.l != j13) {
                o oVarP = p(j13, oVar2);
                if (oVarP == null) {
                    continue;
                } else {
                    oVar = oVarP;
                }
            } else {
                oVar = oVar2;
            }
            Object objE = E(oVar, i10, andIncrement, obj);
            o oVar3 = oVar;
            if (objE == f.m) {
                l2 l2Var = obj instanceof l2 ? (l2) obj : null;
                if (l2Var != null) {
                    l2Var.b(oVar3, i10);
                }
                G(andIncrement);
                oVar3.i();
                n.b.getClass();
                return n.c;
            }
            if (objE != f.o) {
                if (objE == f.n) {
                    throw new IllegalStateException("unexpected");
                }
                oVar3.b();
                n.b.getClass();
                return objE;
            }
            if (andIncrement < u()) {
                oVar3.b();
            }
            oVar2 = oVar3;
        }
        l lVar2 = n.b;
        Throwable thQ2 = q();
        lVar2.getClass();
        return l.a(thQ2);
    }

    @Override // ga.z
    public final void l(u uVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f2190t;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, uVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            ja.x xVar = f.f2199q;
            if (obj != xVar) {
                if (obj == f.f2200r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            ja.x xVar2 = f.f2200r;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, xVar, xVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != xVar) {
                    break;
                }
            }
            uVar.invoke(q());
            return;
        }
    }

    public final void m(long j10) {
        d0 d0VarJ;
        o oVar = (o) f2187q.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = m;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(((long) this.f2191j) + j11, n.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j11, 1 + j11)) {
                long j12 = f.b;
                long j13 = j11 / j12;
                int i10 = (int) (j11 % j12);
                if (oVar.l != j13) {
                    o oVarP = p(j13, oVar);
                    if (oVarP == null) {
                        continue;
                    } else {
                        oVar = oVarP;
                    }
                }
                o oVar2 = oVar;
                Object objE = E(oVar2, i10, j11, null);
                if (objE != f.o) {
                    oVar2.b();
                    s9.c cVar = this.k;
                    if (cVar != null && (d0VarJ = f0.j(cVar, objE, null)) != null) {
                        throw d0VarJ;
                    }
                } else if (j11 < u()) {
                    oVar2.b();
                }
                oVar = oVar2;
            }
        }
    }

    @Override // ga.z
    public final boolean n(Throwable th) {
        return i(th, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x018e, code lost:
    
        v(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0191, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.c.o():void");
    }

    public final o p(long j10, o oVar) {
        Object objA;
        long j11;
        o oVar2 = f.f2196a;
        e eVar = e.f2195j;
        loop0: while (true) {
            objA = ja.a.a(oVar, j10, eVar);
            if (!com.bumptech.glide.d.V(objA)) {
                ja.v vVarR = com.bumptech.glide.d.R(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2187q;
                    ja.v vVar = (ja.v) atomicReferenceFieldUpdater.get(this);
                    if (vVar.l >= vVarR.l) {
                        break loop0;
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
            } else {
                break;
            }
        }
        if (com.bumptech.glide.d.V(objA)) {
            r();
            if (oVar.l * ((long) f.b) < u()) {
                oVar.b();
                return null;
            }
        } else {
            o oVar3 = (o) com.bumptech.glide.d.R(objA);
            long j12 = oVar3.l;
            if (!y() && j10 <= n.get(this) / ((long) f.b)) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2188r;
                    ja.v vVar2 = (ja.v) atomicReferenceFieldUpdater2.get(this);
                    if (vVar2.l >= j12 || !oVar3.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, vVar2, oVar3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != vVar2) {
                            if (oVar3.f()) {
                                oVar3.e();
                            }
                        }
                    }
                    if (vVar2.f()) {
                        vVar2.e();
                    }
                }
            }
            if (j12 <= j10) {
                return oVar3;
            }
            long j13 = j12 * ((long) f.b);
            do {
                j11 = m.get(this);
                if (j11 >= j13) {
                    break;
                }
            } while (!m.compareAndSet(this, j11, j13));
            if (j12 * ((long) f.b) < u()) {
                oVar3.b();
            }
        }
        return null;
    }

    public final Throwable q() {
        return (Throwable) f2189s.get(this);
    }

    @Override // ga.z
    public final boolean r() {
        return w(l.get(this), false);
    }

    public final Throwable s() {
        Throwable thQ = q();
        return thQ == null ? new q("Channel was closed") : thQ;
    }

    public final Throwable t() {
        Throwable thQ = q();
        return thQ == null ? new r("Channel was closed") : thQ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01bf, code lost:
    
        r16 = r7;
        r3 = (ga.o) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c8, code lost:
    
        if (r3 != null) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.c.toString():java.lang.String");
    }

    public final long u() {
        return l.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x01a4, code lost:
    
        ga.c.m.compareAndSet(r1, r3, 1 + r3);
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        r16 = r7 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        r16 = r7 ? 1 : 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(long r19, boolean r21) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.c.w(long, boolean):boolean");
    }

    public boolean x() {
        return false;
    }

    public final boolean y() {
        long j10 = n.get(this);
        return j10 == 0 || j10 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(long r5, ga.o r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.l
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            ja.b r0 = r7.c()
            ga.o r0 = (ga.o) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.d()
            if (r5 == 0) goto L22
            ja.b r5 = r7.c()
            ga.o r5 = (ga.o) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = ga.c.f2188r
            java.lang.Object r6 = r5.get(r4)
            ja.v r6 = (ja.v) r6
            long r0 = r6.l
            long r2 = r7.l
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.j()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.f()
            if (r5 == 0) goto L49
            r6.e()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.f()
            if (r5 == 0) goto L22
            r7.e()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.c.z(long, ga.o):void");
    }

    public /* synthetic */ c(int i10, s9.c cVar, int i11, kotlin.jvm.internal.k kVar) {
        this(i10, (i11 & 2) != 0 ? null : cVar);
    }
}
