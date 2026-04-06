package d9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 implements Comparable {
    public static final h0 k = new h0(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1823j;

    public /* synthetic */ i0(long j10) {
        this.f1823j = j10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return kotlin.jvm.internal.s.j(this.f1823j ^ Long.MIN_VALUE, ((i0) obj).f1823j ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i0) {
            return this.f1823j == ((i0) obj).f1823j;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1823j);
    }

    public final String toString() {
        long j10 = this.f1823j;
        if (j10 >= 0) {
            ba.a.a(10);
            String string = Long.toString(j10, 10);
            kotlin.jvm.internal.s.f(string, "toString(...)");
            return string;
        }
        long j11 = 10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        ba.a.a(10);
        String string2 = Long.toString(j12, 10);
        kotlin.jvm.internal.s.f(string2, "toString(...)");
        ba.a.a(10);
        String string3 = Long.toString(j13, 10);
        kotlin.jvm.internal.s.f(string3, "toString(...)");
        return string2.concat(string3);
    }
}
