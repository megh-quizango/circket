package u8;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import n8.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f3793r = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f3794s = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicLong f3795j;
    public final int k;
    public long l;
    public final int m;
    public AtomicReferenceArray n;
    public final int o;
    public AtomicReferenceArray p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicLong f3796q;

    public d(int i10) {
        AtomicLong atomicLong = new AtomicLong();
        this.f3795j = atomicLong;
        this.f3796q = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i10) - 1));
        int i11 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iNumberOfLeadingZeros + 1);
        this.n = atomicReferenceArray;
        this.m = i11;
        this.k = Math.min(iNumberOfLeadingZeros / 4, f3793r);
        this.p = atomicReferenceArray;
        this.o = i11;
        this.l = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    public final void a(Number number, Object obj) {
        AtomicReferenceArray atomicReferenceArray = this.n;
        AtomicLong atomicLong = this.f3795j;
        long j10 = atomicLong.get();
        long j11 = 2 + j10;
        int i10 = this.m;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            int i11 = ((int) j10) & i10;
            atomicReferenceArray.lazySet(i11 + 1, obj);
            atomicReferenceArray.lazySet(i11, number);
            atomicLong.lazySet(j11);
            return;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.n = atomicReferenceArray2;
        int i12 = ((int) j10) & i10;
        atomicReferenceArray2.lazySet(i12 + 1, obj);
        atomicReferenceArray2.lazySet(i12, number);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i12, f3794s);
        atomicLong.lazySet(j11);
    }

    public final Object c() {
        AtomicReferenceArray atomicReferenceArray = this.p;
        int i10 = (int) this.f3796q.get();
        int i11 = this.o;
        int i12 = i10 & i11;
        Object obj = atomicReferenceArray.get(i12);
        if (obj != f3794s) {
            return obj;
        }
        int i13 = i11 + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i13);
        atomicReferenceArray.lazySet(i13, null);
        this.p = atomicReferenceArray2;
        return atomicReferenceArray2.get(i12);
    }

    @Override // n8.f
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return this.f3795j.get() == this.f3796q.get();
    }

    @Override // n8.f
    public final boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.n;
        AtomicLong atomicLong = this.f3795j;
        long j10 = atomicLong.get();
        int i10 = this.m;
        int i11 = ((int) j10) & i10;
        if (j10 < this.l) {
            atomicReferenceArray.lazySet(i11, obj);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j11 = ((long) this.k) + j10;
        if (atomicReferenceArray.get(((int) j11) & i10) == null) {
            this.l = j11 - 1;
            atomicReferenceArray.lazySet(i11, obj);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        long j12 = j10 + 1;
        if (atomicReferenceArray.get(((int) j12) & i10) == null) {
            atomicReferenceArray.lazySet(i11, obj);
            atomicLong.lazySet(j12);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.n = atomicReferenceArray2;
        this.l = (j10 + ((long) i10)) - 1;
        atomicReferenceArray2.lazySet(i11, obj);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i11, f3794s);
        atomicLong.lazySet(j12);
        return true;
    }

    @Override // n8.f
    public final Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.p;
        AtomicLong atomicLong = this.f3796q;
        long j10 = atomicLong.get();
        int i10 = this.o;
        int i11 = ((int) j10) & i10;
        Object obj = atomicReferenceArray.get(i11);
        boolean z10 = obj == f3794s;
        if (obj != null && !z10) {
            atomicReferenceArray.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
            return obj;
        }
        if (!z10) {
            return null;
        }
        int i12 = i10 + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i12);
        atomicReferenceArray.lazySet(i12, null);
        this.p = atomicReferenceArray2;
        Object obj2 = atomicReferenceArray2.get(i11);
        if (obj2 != null) {
            atomicReferenceArray2.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
        }
        return obj2;
    }
}
