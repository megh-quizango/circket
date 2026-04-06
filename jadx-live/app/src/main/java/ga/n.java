package ga;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    public static final l b = new l(null);
    public static final m c = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2205a;

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return kotlin.jvm.internal.s.b(this.f2205a, ((n) obj).f2205a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f2205a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f2205a;
        if (obj instanceof k) {
            return ((k) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
