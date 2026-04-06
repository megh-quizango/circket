package androidx.compose.runtime.snapshots;

import aa.j;
import aa.l;
import androidx.compose.runtime.Immutable;
import d9.r0;
import e9.e0;
import java.util.ArrayList;
import java.util.Iterator;
import k9.i;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class SnapshotIdSet implements Iterable<Long>, t9.a {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final SnapshotIdSet EMPTY = new SnapshotIdSet(0, 0, 0, null);
    private final long[] belowBound;
    private final long lowerBound;
    private final long lowerSet;
    private final long upperSet;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final SnapshotIdSet getEMPTY() {
            return SnapshotIdSet.EMPTY;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", l = {252, 256, 263}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements s9.e {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = SnapshotIdSet.this.new AnonymousClass1(eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // s9.e
        public final Object invoke(j jVar, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(jVar, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008b -> B:26:0x00a8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00e2 -> B:37:0x00e3). Please report as a decompilation issue!!! */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 233
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotIdSet.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private SnapshotIdSet(long j10, long j11, long j12, long[] jArr) {
        this.upperSet = j10;
        this.lowerSet = j11;
        this.lowerBound = j12;
        this.belowBound = jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.compose.runtime.snapshots.SnapshotIdSet] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [s9.e] */
    private final SnapshotIdSet fastFold(SnapshotIdSet snapshotIdSet, s9.e eVar) {
        long[] jArr = this.belowBound;
        int i10 = 0;
        if (jArr != null) {
            int length = jArr.length;
            int i11 = 0;
            snapshotIdSet = snapshotIdSet;
            while (i11 < length) {
                Object objInvoke = eVar.invoke(snapshotIdSet, Long.valueOf(jArr[i11]));
                i11++;
                snapshotIdSet = objInvoke;
            }
        }
        if (this.lowerSet != 0) {
            int i12 = 0;
            snapshotIdSet = snapshotIdSet;
            while (i12 < 64) {
                if ((this.lowerSet & (1 << i12)) != 0) {
                    snapshotIdSet = eVar.invoke(snapshotIdSet, Long.valueOf(this.lowerBound + ((long) i12)));
                }
                i12++;
                snapshotIdSet = snapshotIdSet;
            }
        }
        snapshotIdSet = snapshotIdSet;
        if (this.upperSet != 0) {
            while (i10 < 64) {
                if ((this.upperSet & (1 << i10)) != 0) {
                    snapshotIdSet = eVar.invoke(snapshotIdSet, Long.valueOf(this.lowerBound + ((long) i10) + ((long) 64)));
                }
                i10++;
                snapshotIdSet = snapshotIdSet;
            }
        }
        return (SnapshotIdSet) snapshotIdSet;
    }

    public final SnapshotIdSet and(SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2 = EMPTY;
        if (s.b(snapshotIdSet, snapshotIdSet2) || equals(snapshotIdSet2)) {
            return snapshotIdSet2;
        }
        long j10 = snapshotIdSet.lowerBound;
        long j11 = this.lowerBound;
        if (j10 == j11) {
            long[] jArr = snapshotIdSet.belowBound;
            long[] jArr2 = this.belowBound;
            if (jArr == jArr2) {
                long j12 = this.upperSet;
                long j13 = snapshotIdSet.upperSet;
                long j14 = j12 & j13;
                long j15 = this.lowerSet;
                long j16 = snapshotIdSet.lowerSet;
                return (j14 == 0 && (j15 & j16) == 0 && jArr2 == null) ? snapshotIdSet2 : new SnapshotIdSet(j12 & j13, j15 & j16, j11, jArr2);
            }
        }
        SnapshotIdSet snapshotIdSet3 = snapshotIdSet2;
        int i10 = 0;
        if (this.belowBound == null) {
            long[] jArr3 = this.belowBound;
            if (jArr3 != null) {
                for (long j17 : jArr3) {
                    if (snapshotIdSet.get(j17)) {
                        snapshotIdSet3 = snapshotIdSet3.set(j17);
                    }
                }
            }
            SnapshotIdSet snapshotIdSet4 = snapshotIdSet3;
            if (this.lowerSet != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if ((this.lowerSet & (1 << i11)) != 0) {
                        long j18 = this.lowerBound + ((long) i11);
                        if (snapshotIdSet.get(j18)) {
                            snapshotIdSet4 = snapshotIdSet4.set(j18);
                        }
                    }
                }
            }
            if (this.upperSet != 0) {
                while (i10 < 64) {
                    if ((this.upperSet & (1 << i10)) != 0) {
                        long j19 = this.lowerBound + ((long) i10) + ((long) 64);
                        if (snapshotIdSet.get(j19)) {
                            snapshotIdSet4 = snapshotIdSet4.set(j19);
                        }
                    }
                    i10++;
                }
            }
            return snapshotIdSet4;
        }
        long[] jArr4 = snapshotIdSet.belowBound;
        if (jArr4 != null) {
            for (long j20 : jArr4) {
                if (get(j20)) {
                    snapshotIdSet3 = snapshotIdSet3.set(j20);
                }
            }
        }
        SnapshotIdSet snapshotIdSet5 = snapshotIdSet3;
        if (snapshotIdSet.lowerSet != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if ((snapshotIdSet.lowerSet & (1 << i12)) != 0) {
                    long j21 = snapshotIdSet.lowerBound + ((long) i12);
                    if (get(j21)) {
                        snapshotIdSet5 = snapshotIdSet5.set(j21);
                    }
                }
            }
        }
        if (snapshotIdSet.upperSet != 0) {
            while (i10 < 64) {
                if ((snapshotIdSet.upperSet & (1 << i10)) != 0) {
                    long j22 = snapshotIdSet.lowerBound + ((long) i10) + ((long) 64);
                    if (get(j22)) {
                        snapshotIdSet5 = snapshotIdSet5.set(j22);
                    }
                }
                i10++;
            }
        }
        return snapshotIdSet5;
    }

    public final SnapshotIdSet andNot(SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSetClear;
        SnapshotIdSet snapshotIdSet2 = EMPTY;
        if (snapshotIdSet == snapshotIdSet2) {
            return this;
        }
        if (this == snapshotIdSet2) {
            return snapshotIdSet2;
        }
        long j10 = snapshotIdSet.lowerBound;
        long j11 = this.lowerBound;
        if (j10 == j11) {
            long[] jArr = snapshotIdSet.belowBound;
            long[] jArr2 = this.belowBound;
            if (jArr == jArr2) {
                return new SnapshotIdSet((~snapshotIdSet.upperSet) & this.upperSet, (~snapshotIdSet.lowerSet) & this.lowerSet, j11, jArr2);
            }
        }
        long[] jArr3 = snapshotIdSet.belowBound;
        if (jArr3 != null) {
            snapshotIdSetClear = this;
            for (long j12 : jArr3) {
                snapshotIdSetClear = snapshotIdSetClear.clear(j12);
            }
        } else {
            snapshotIdSetClear = this;
        }
        if (snapshotIdSet.lowerSet != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if ((snapshotIdSet.lowerSet & (1 << i10)) != 0) {
                    snapshotIdSetClear = snapshotIdSetClear.clear(snapshotIdSet.lowerBound + ((long) i10));
                }
            }
        }
        if (snapshotIdSet.upperSet != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((snapshotIdSet.upperSet & (1 << i11)) != 0) {
                    snapshotIdSetClear = snapshotIdSetClear.clear(snapshotIdSet.lowerBound + ((long) i11) + ((long) 64));
                }
            }
        }
        return snapshotIdSetClear;
    }

    public final SnapshotIdSet clear(long j10) {
        long[] jArr;
        int iBinarySearch;
        long j11 = j10 - this.lowerBound;
        long j12 = 0;
        if (s.j(j11, j12) >= 0 && s.j(j11, 64) < 0) {
            long j13 = 1 << ((int) j11);
            long j14 = this.lowerSet;
            if ((j14 & j13) != 0) {
                return new SnapshotIdSet(this.upperSet, j14 & (~j13), this.lowerBound, this.belowBound);
            }
        } else if (s.j(j11, 64) >= 0 && s.j(j11, 128) < 0) {
            long j15 = 1 << (((int) j11) - 64);
            long j16 = this.upperSet;
            if ((j16 & j15) != 0) {
                return new SnapshotIdSet(j16 & (~j15), this.lowerSet, this.lowerBound, this.belowBound);
            }
        } else if (s.j(j11, j12) < 0 && (jArr = this.belowBound) != null && (iBinarySearch = SnapshotId_jvmKt.binarySearch(jArr, j10)) >= 0) {
            return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, SnapshotId_jvmKt.withIdRemovedAt(jArr, iBinarySearch));
        }
        return this;
    }

    public final void fastForEach(s9.c cVar) {
        long[] jArr = this.belowBound;
        if (jArr != null) {
            for (long j10 : jArr) {
                cVar.invoke(Long.valueOf(j10));
            }
        }
        if (this.lowerSet != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if ((this.lowerSet & (1 << i10)) != 0) {
                    cVar.invoke(Long.valueOf(this.lowerBound + ((long) i10)));
                }
            }
        }
        if (this.upperSet != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if ((this.upperSet & (1 << i11)) != 0) {
                    cVar.invoke(Long.valueOf(this.lowerBound + ((long) i11) + ((long) 64)));
                }
            }
        }
    }

    public final boolean get(long j10) {
        long[] jArr;
        long j11 = j10 - this.lowerBound;
        long j12 = 0;
        return (s.j(j11, j12) < 0 || s.j(j11, (long) 64) >= 0) ? (s.j(j11, (long) 64) < 0 || s.j(j11, (long) 128) >= 0) ? s.j(j11, j12) <= 0 && (jArr = this.belowBound) != null && SnapshotId_jvmKt.binarySearch(jArr, j10) >= 0 : ((1 << (((int) j11) - 64)) & this.upperSet) != 0 : ((1 << ((int) j11)) & this.lowerSet) != 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Long> iterator() {
        return l.a(new aa.k(new AnonymousClass1(null)).f156a);
    }

    public final long lowest(long j10) {
        long[] jArr = this.belowBound;
        if (jArr != null) {
            return jArr[0];
        }
        long j11 = this.lowerSet;
        if (j11 != 0) {
            return this.lowerBound + ((long) Long.numberOfTrailingZeros(j11));
        }
        long j12 = this.upperSet;
        return j12 != 0 ? this.lowerBound + ((long) 64) + ((long) Long.numberOfTrailingZeros(j12)) : j10;
    }

    public final SnapshotIdSet or(SnapshotIdSet snapshotIdSet) {
        SnapshotIdSet snapshotIdSet2;
        SnapshotIdSet snapshotIdSet3 = EMPTY;
        if (snapshotIdSet == snapshotIdSet3) {
            return this;
        }
        if (this == snapshotIdSet3) {
            return snapshotIdSet;
        }
        long j10 = snapshotIdSet.lowerBound;
        long j11 = this.lowerBound;
        if (j10 == j11) {
            long[] jArr = snapshotIdSet.belowBound;
            long[] jArr2 = this.belowBound;
            if (jArr == jArr2) {
                return new SnapshotIdSet(snapshotIdSet.upperSet | this.upperSet, snapshotIdSet.lowerSet | this.lowerSet, j11, jArr2);
            }
        }
        int i10 = 0;
        if (this.belowBound == null) {
            long[] jArr3 = this.belowBound;
            if (jArr3 != null) {
                for (long j12 : jArr3) {
                    snapshotIdSet = snapshotIdSet.set(j12);
                }
            }
            if (this.lowerSet != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if ((this.lowerSet & (1 << i11)) != 0) {
                        snapshotIdSet = snapshotIdSet.set(this.lowerBound + ((long) i11));
                    }
                }
            }
            if (this.upperSet != 0) {
                while (i10 < 64) {
                    if ((this.upperSet & (1 << i10)) != 0) {
                        snapshotIdSet = snapshotIdSet.set(this.lowerBound + ((long) i10) + ((long) 64));
                    }
                    i10++;
                }
            }
            return snapshotIdSet;
        }
        long[] jArr4 = snapshotIdSet.belowBound;
        if (jArr4 != null) {
            snapshotIdSet2 = this;
            for (long j13 : jArr4) {
                snapshotIdSet2 = snapshotIdSet2.set(j13);
            }
        } else {
            snapshotIdSet2 = this;
        }
        if (snapshotIdSet.lowerSet != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if ((snapshotIdSet.lowerSet & (1 << i12)) != 0) {
                    snapshotIdSet2 = snapshotIdSet2.set(snapshotIdSet.lowerBound + ((long) i12));
                }
            }
        }
        if (snapshotIdSet.upperSet != 0) {
            while (i10 < 64) {
                if ((snapshotIdSet.upperSet & (1 << i10)) != 0) {
                    snapshotIdSet2 = snapshotIdSet2.set(snapshotIdSet.lowerBound + ((long) i10) + ((long) 64));
                }
                i10++;
            }
        }
        return snapshotIdSet2;
    }

    public final SnapshotIdSet set(long j10) {
        long j11;
        long j12;
        long[] array;
        long j13 = j10 - this.lowerBound;
        long j14 = 0;
        if (s.j(j13, j14) < 0 || s.j(j13, 64) >= 0) {
            long j15 = 64;
            if (s.j(j13, j15) < 0 || s.j(j13, 128) >= 0) {
                long j16 = 128;
                if (s.j(j13, j16) < 0) {
                    long[] jArr = this.belowBound;
                    if (jArr == null) {
                        return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, new long[]{j10});
                    }
                    int iBinarySearch = SnapshotId_jvmKt.binarySearch(jArr, j10);
                    if (iBinarySearch < 0) {
                        return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, SnapshotId_jvmKt.withIdInsertedAt(jArr, -(iBinarySearch + 1), j10));
                    }
                } else if (!get(j10)) {
                    long j17 = this.upperSet;
                    long j18 = this.lowerSet;
                    long j19 = this.lowerBound;
                    long j20 = 1;
                    long j21 = ((j10 + j20) / j15) * j15;
                    if (s.j(j21, j14) < 0) {
                        j21 = (Long.MAX_VALUE - j16) + j20;
                    }
                    SnapshotIdArrayBuilder snapshotIdArrayBuilder = null;
                    long j22 = j17;
                    while (true) {
                        if (s.j(j19, j21) >= 0) {
                            j11 = j18;
                            j12 = j19;
                            break;
                        }
                        if (j18 != 0) {
                            if (snapshotIdArrayBuilder == null) {
                                snapshotIdArrayBuilder = new SnapshotIdArrayBuilder(this.belowBound);
                            }
                            int i10 = 0;
                            while (i10 < 64) {
                                long j23 = j18;
                                if ((j18 & (1 << i10)) != 0) {
                                    snapshotIdArrayBuilder.add(((long) i10) + j19);
                                }
                                i10++;
                                j18 = j23;
                            }
                        }
                        if (j22 == 0) {
                            j12 = j21;
                            j11 = 0;
                            break;
                        }
                        j19 += j15;
                        j18 = j22;
                        j22 = 0;
                    }
                    if (snapshotIdArrayBuilder == null || (array = snapshotIdArrayBuilder.toArray()) == null) {
                        array = this.belowBound;
                    }
                    return new SnapshotIdSet(j22, j11, j12, array).set(j10);
                }
            } else {
                long j24 = 1 << (((int) j13) - 64);
                long j25 = this.upperSet;
                if ((j25 & j24) == 0) {
                    return new SnapshotIdSet(j25 | j24, this.lowerSet, this.lowerBound, this.belowBound);
                }
            }
        } else {
            long j26 = 1 << ((int) j13);
            long j27 = this.lowerSet;
            if ((j27 & j26) == 0) {
                return new SnapshotIdSet(this.upperSet, j27 | j26, this.lowerBound, this.belowBound);
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(e0.n(this, 10));
        Iterator<Long> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().longValue()));
        }
        return androidx.compose.foundation.b.n(']', ListUtilsKt.fastJoinToString$default(arrayList, null, null, null, 0, null, null, 63, null), sb);
    }
}
