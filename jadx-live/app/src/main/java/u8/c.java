package u8;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import n8.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends AtomicReferenceArray implements e {
    public static final Integer o = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3792j;
    public final AtomicLong k;
    public long l;
    public final AtomicLong m;
    public final int n;

    public c(int i10) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i10 - 1)));
        this.f3792j = length() - 1;
        this.k = new AtomicLong();
        this.m = new AtomicLong();
        this.n = Math.min(i10 / 4, o.intValue());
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
        return this.k.get() == this.m.get();
    }

    @Override // n8.f
    public final boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicLong atomicLong = this.k;
        long j10 = atomicLong.get();
        int i10 = this.f3792j;
        int i11 = ((int) j10) & i10;
        if (j10 >= this.l) {
            long j11 = ((long) this.n) + j10;
            if (get(i10 & ((int) j11)) == null) {
                this.l = j11;
            } else if (get(i11) != null) {
                return false;
            }
        }
        lazySet(i11, obj);
        atomicLong.lazySet(j10 + 1);
        return true;
    }

    @Override // n8.f
    public final Object poll() {
        AtomicLong atomicLong = this.m;
        long j10 = atomicLong.get();
        int i10 = ((int) j10) & this.f3792j;
        Object obj = get(i10);
        if (obj == null) {
            return null;
        }
        atomicLong.lazySet(j10 + 1);
        lazySet(i10, null);
        return obj;
    }
}
