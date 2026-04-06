package d9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 implements Comparable {
    public static final d0 k = new d0(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1819j;

    public /* synthetic */ e0(int i10) {
        this.f1819j = i10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return kotlin.jvm.internal.s.i(this.f1819j ^ Integer.MIN_VALUE, ((e0) obj).f1819j ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e0) {
            return this.f1819j == ((e0) obj).f1819j;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1819j);
    }

    public final String toString() {
        return String.valueOf(((long) this.f1819j) & 4294967295L);
    }
}
