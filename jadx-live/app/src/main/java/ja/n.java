package ja;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    public static final a e = new a(null);
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(n.class, "_state$volatile");
    public static final x h = new x("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2433a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(kotlin.jvm.internal.k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2434a;

        public b(int i10) {
            this.f2434a = i10;
        }
    }

    public n(int i10, boolean z10) {
        this.f2433a = i10;
        this.b = z10;
        int i11 = i10 - 1;
        this.c = i11;
        this.d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r18
            r6 = r19
        L4:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r7 = ja.n.g
            long r2 = r7.get(r1)
            r4 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r4 = r4 & r2
            r8 = 0
            int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            ja.n$a r4 = ja.n.e
            r5 = 1
            if (r0 == 0) goto L23
            r4.getClass()
            r6 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r2 = r2 & r6
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 == 0) goto L22
            r0 = 2
            return r0
        L22:
            return r5
        L23:
            r10 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r10 = r10 & r2
            int r0 = (int) r10
            r10 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r10 = r10 & r2
            r12 = 30
            long r10 = r10 >> r12
            int r10 = (int) r10
            int r11 = r10 + 2
            int r13 = r1.c
            r11 = r11 & r13
            r14 = r0 & r13
            if (r11 != r14) goto L3c
            return r5
        L3c:
            boolean r11 = r1.b
            r14 = 1073741823(0x3fffffff, float:1.9999999)
            java.util.concurrent.atomic.AtomicReferenceArray r15 = r1.d
            if (r11 != 0) goto L5b
            r11 = r10 & r13
            java.lang.Object r11 = r15.get(r11)
            if (r11 == 0) goto L5b
            r2 = 1024(0x400, float:1.435E-42)
            int r3 = r1.f2433a
            if (r3 < r2) goto L5a
            int r10 = r10 - r0
            r0 = r10 & r14
            int r2 = r3 >> 1
            if (r0 <= r2) goto L4
        L5a:
            return r5
        L5b:
            int r0 = r10 + 1
            r0 = r0 & r14
            r4.getClass()
            r4 = -1152921503533105153(0xf00000003fffffff, double:-3.1050369248997324E231)
            long r4 = r4 & r2
            r16 = r8
            long r8 = (long) r0
            long r8 = r8 << r12
            long r4 = r4 | r8
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = ja.n.g
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto La8
            r0 = r10 & r13
            r15.set(r0, r6)
            r1 = r18
        L7b:
            long r2 = r7.get(r1)
            r4 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r2 = r2 & r4
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto La6
            ja.n r0 = r1.c()
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.d
            int r2 = r0.c
            r2 = r2 & r10
            java.lang.Object r3 = r1.get(r2)
            boolean r4 = r3 instanceof ja.n.b
            if (r4 == 0) goto La2
            ja.n$b r3 = (ja.n.b) r3
            int r3 = r3.f2434a
            if (r3 != r10) goto La2
            r1.set(r2, r6)
        La0:
            r1 = r0
            goto La4
        La2:
            r0 = 0
            goto La0
        La4:
            if (r1 != 0) goto L7b
        La6:
            r0 = 0
            return r0
        La8:
            r1 = r18
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: ja.n.a(java.lang.Object):int");
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        do {
            atomicLongFieldUpdater = g;
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, 2305843009213693952L | j10));
        return true;
    }

    public final n c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j10;
        n nVar;
        while (true) {
            atomicLongFieldUpdater = g;
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                nVar = this;
                break;
            }
            long j11 = 1152921504606846976L | j10;
            nVar = this;
            if (atomicLongFieldUpdater.compareAndSet(nVar, j10, j11)) {
                j10 = j11;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            n nVar2 = (n) atomicReferenceFieldUpdater.get(this);
            if (nVar2 != null) {
                return nVar2;
            }
            n nVar3 = new n(nVar.f2433a * 2, nVar.b);
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            while (true) {
                int i12 = nVar.c;
                int i13 = i10 & i12;
                if (i13 == (i12 & i11)) {
                    break;
                }
                Object bVar = nVar.d.get(i13);
                if (bVar == null) {
                    bVar = new b(i10);
                }
                nVar3.d.set(nVar3.c & i10, bVar);
                i10++;
            }
            e.getClass();
            atomicLongFieldUpdater.set(nVar3, (-1152921504606846977L) & j10);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, nVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d() {
        /*
            r30 = this;
            r1 = r30
        L2:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = ja.n.g
            long r2 = r6.get(r1)
            r7 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r4 = r2 & r7
            r9 = 0
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r0 == 0) goto L15
            ja.x r0 = ja.n.h
            return r0
        L15:
            r11 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r2 & r11
            int r0 = (int) r4
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r13 = 30
            long r4 = r4 >> r13
            int r4 = (int) r4
            int r5 = r1.c
            r4 = r4 & r5
            r13 = r0 & r5
            r14 = 0
            if (r4 != r13) goto L2e
            goto L41
        L2e:
            java.util.concurrent.atomic.AtomicReferenceArray r15 = r1.d
            java.lang.Object r4 = r15.get(r13)
            boolean r5 = r1.b
            if (r4 != 0) goto L3b
            if (r5 == 0) goto L2
            goto L41
        L3b:
            r16 = r7
            boolean r7 = r4 instanceof ja.n.b
            if (r7 == 0) goto L42
        L41:
            return r14
        L42:
            int r0 = r0 + 1
            r7 = 1073741823(0x3fffffff, float:1.9999999)
            r0 = r0 & r7
            ja.n$a r7 = ja.n.e
            r7.getClass()
            r7 = -1073741824(0xffffffffc0000000, double:NaN)
            long r18 = r2 & r7
            r20 = r7
            long r7 = (long) r0
            long r18 = r18 | r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = ja.n.g
            r28 = r18
            r18 = r4
            r19 = r5
            r4 = r28
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L6b
            r15.set(r13, r14)
            return r18
        L6b:
            r1 = r30
            if (r19 == 0) goto L2
        L6f:
            long r24 = r6.get(r1)
            long r2 = r24 & r11
            int r0 = (int) r2
            long r2 = r24 & r16
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 == 0) goto L82
            ja.n r0 = r1.c()
            r1 = r0
            goto L9b
        L82:
            long r2 = r24 & r20
            long r26 = r2 | r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r22 = ja.n.g
            r23 = r1
            boolean r1 = r22.compareAndSet(r23, r24, r26)
            r2 = r23
            if (r1 == 0) goto L9e
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r2.d
            int r2 = r2.c
            r0 = r0 & r2
            r1.set(r0, r14)
            r1 = r14
        L9b:
            if (r1 != 0) goto L6f
            return r18
        L9e:
            r1 = r2
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: ja.n.d():java.lang.Object");
    }
}
