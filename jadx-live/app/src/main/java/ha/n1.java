package ha;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 extends ia.b implements v0, j, ia.o {
    public static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(n1.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int n;

    public n1(Object obj) {
        this._state$volatile = obj;
    }

    @Override // ha.u0
    public final boolean a(Object obj) {
        i(obj);
        return true;
    }

    @Override // ia.o
    public final j b(i9.j jVar, int i10, ga.a aVar) {
        ja.x xVar = o1.f2271a;
        if (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != ga.a.k) {
            ja.x xVar2 = a1.f2239a;
            if ((i10 != 0 && i10 != -3) || aVar != ga.a.f2184j) {
                return new ia.h(this, jVar, i10, aVar);
            }
        }
        return this;
    }

    @Override // ha.u0
    public final void c() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (((ha.r1) r0).b(r3) == r4) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0096, code lost:
    
        if (r2 != r4) goto L36;
     */
    /* JADX WARN: Path cross not found for [B:44:0x00ac, B:46:0x00b2], limit reached: 74 */
    /* JADX WARN: Path cross not found for [B:46:0x00b2, B:44:0x00ac], limit reached: 74 */
    /* JADX WARN: Path cross not found for [B:46:0x00b2, B:54:0x00cd], limit reached: 74 */
    /* JADX WARN: Path cross not found for [B:66:0x0113, B:67:0x0114], limit reached: 74 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:14:0x0039, B:36:0x0096, B:38:0x009e, B:41:0x00a5, B:42:0x00a9, B:44:0x00ac, B:54:0x00cd, B:57:0x00dd, B:58:0x00f9, B:64:0x010b, B:61:0x0100, B:63:0x0106, B:46:0x00b2, B:50:0x00b9, B:21:0x0052, B:24:0x005d, B:35:0x0087), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:14:0x0039, B:36:0x0096, B:38:0x009e, B:41:0x00a5, B:42:0x00a9, B:44:0x00ac, B:54:0x00cd, B:57:0x00dd, B:58:0x00f9, B:64:0x010b, B:61:0x0100, B:63:0x0106, B:46:0x00b2, B:50:0x00b9, B:21:0x0052, B:24:0x005d, B:35:0x0087), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:14:0x0039, B:36:0x0096, B:38:0x009e, B:41:0x00a5, B:42:0x00a9, B:44:0x00ac, B:54:0x00cd, B:57:0x00dd, B:58:0x00f9, B:64:0x010b, B:61:0x0100, B:63:0x0106, B:46:0x00b2, B:50:0x00b9, B:21:0x0052, B:24:0x005d, B:35:0x0087), top: B:73:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00dc -> B:36:0x0096). Please report as a decompilation issue!!! */
    @Override // ha.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(ha.k r18, i9.e r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.n1.collect(ha.k, i9.e):java.lang.Object");
    }

    @Override // ia.b
    public final ia.d e() {
        return new p1();
    }

    @Override // ha.u0, ha.k
    public final Object emit(Object obj, i9.e eVar) {
        i(obj);
        return d9.r0.f1833a;
    }

    @Override // ia.b
    public final ia.d[] f() {
        return new p1[2];
    }

    @Override // ha.l1
    public final Object getValue() {
        ja.x xVar = ia.r.f2352a;
        Object obj = o.get(this);
        if (obj == xVar) {
            return null;
        }
        return obj;
    }

    public final void i(Object obj) {
        if (obj == null) {
            obj = ia.r.f2352a;
        }
        j(null, obj);
    }

    public final boolean j(Object obj, Object obj2) {
        int i10;
        ia.d[] dVarArr;
        ja.x xVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.s.b(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.s.b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.n;
            if ((i11 & 1) != 0) {
                this.n = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.n = i12;
            ia.d[] dVarArr2 = this.f2342j;
            while (true) {
                p1[] p1VarArr = (p1[]) dVarArr2;
                if (p1VarArr != null) {
                    for (p1 p1Var : p1VarArr) {
                        if (p1Var != null) {
                            AtomicReference atomicReference = p1Var.f2274a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (xVar = o1.b)) {
                                    ja.x xVar2 = o1.f2271a;
                                    if (obj4 != xVar2) {
                                        while (!atomicReference.compareAndSet(obj4, xVar2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        int i13 = d9.u.f1836j;
                                        ((ea.k) obj4).resumeWith(d9.r0.f1833a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, xVar)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.n;
                    if (i10 == i12) {
                        this.n = i12 + 1;
                        return true;
                    }
                    dVarArr = this.f2342j;
                }
                dVarArr2 = dVarArr;
                i12 = i10;
            }
        }
    }
}
