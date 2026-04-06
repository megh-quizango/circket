package d9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements Comparable {
    public static final m0 k = new m0(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final short f1829j;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return kotlin.jvm.internal.s.i(this.f1829j & 65535, ((n0) obj).f1829j & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n0) {
            return this.f1829j == ((n0) obj).f1829j;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f1829j);
    }

    public final String toString() {
        return String.valueOf(this.f1829j & 65535);
    }
}
