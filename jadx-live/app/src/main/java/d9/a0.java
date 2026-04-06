package d9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements Comparable {
    public static final z k = new z(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte f1814j;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return kotlin.jvm.internal.s.i(this.f1814j & 255, ((a0) obj).f1814j & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            return this.f1814j == ((a0) obj).f1814j;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f1814j);
    }

    public final String toString() {
        return String.valueOf(this.f1814j & 255);
    }
}
