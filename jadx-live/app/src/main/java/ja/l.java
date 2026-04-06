package ja;

import ea.f0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2431j = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean c(l lVar, int i10) {
        while (true) {
            l lVarD = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
            if (lVarD == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    lVarD = (l) obj;
                    if (!lVarD.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVarD);
                }
            }
            if (lVarD instanceof i) {
                return (((i) lVarD).m & i10) == 0 && lVarD.c(lVar, i10);
            }
            atomicReferenceFieldUpdater.set(lVar, lVarD);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2431j;
            atomicReferenceFieldUpdater2.set(lVar, this);
            while (!atomicReferenceFieldUpdater2.compareAndSet(lVarD, this, lVar)) {
                if (atomicReferenceFieldUpdater2.get(lVarD) != this) {
                    break;
                }
            }
            lVar.e(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        r6 = ((ja.s) r6).f2438a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r5.get(r4) == r3) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ja.l d() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = ja.l.k
            java.lang.Object r1 = r0.get(r9)
            ja.l r1 = (ja.l) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = ja.l.f2431j
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            return r3
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.g()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            boolean r7 = r6 instanceof ja.s
            if (r7 == 0) goto L4b
            if (r4 == 0) goto L44
            ja.s r6 = (ja.s) r6
            ja.l r6 = r6.f2438a
        L35:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L3d
            r3 = r4
            goto La
        L3d:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L35
            goto L0
        L44:
            java.lang.Object r3 = r0.get(r3)
            ja.l r3 = (ja.l) r3
            goto Lb
        L4b:
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.s.e(r6, r4)
            r4 = r6
            ja.l r4 = (ja.l) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: ja.l.d():ja.l");
    }

    public final void e(l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k;
            l lVar2 = (l) atomicReferenceFieldUpdater.get(lVar);
            if (f2431j.get(this) != lVar) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, lVar2, this)) {
                if (atomicReferenceFieldUpdater.get(lVar) != lVar2) {
                    break;
                }
            }
            if (g()) {
                lVar.d();
                return;
            }
            return;
        }
    }

    public final l f() {
        l lVar;
        Object obj = f2431j.get(this);
        s sVar = obj instanceof s ? (s) obj : null;
        if (sVar != null && (lVar = sVar.f2438a) != null) {
            return lVar;
        }
        kotlin.jvm.internal.s.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (l) obj;
    }

    public boolean g() {
        return f2431j.get(this) instanceof s;
    }

    public String toString() {
        return new k(this, f0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + f0.w(this);
    }
}
