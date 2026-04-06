package e9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1919a;
    public final Object b;

    public t0(int i10, Object obj) {
        this.f1919a = i10;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f1919a == t0Var.f1919a && kotlin.jvm.internal.s.b(this.b, t0Var.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f1919a) * 31;
        Object obj = this.b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f1919a + ", value=" + this.b + ')';
    }
}
