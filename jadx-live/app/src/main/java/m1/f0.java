package m1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f2603a;
    public final s0 b;

    public f0(t0 t0Var, s0 s0Var) {
        this.f2603a = t0Var;
        this.b = s0Var;
    }

    @Override // m1.r0
    public final s0 a() {
        return this.b;
    }

    @Override // m1.r0
    public final t0 b() {
        return this.f2603a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        t0 t0Var = this.f2603a;
        if (t0Var == null) {
            if (r0Var.b() != null) {
                return false;
            }
        } else if (!t0Var.equals(r0Var.b())) {
            return false;
        }
        s0 s0Var = this.b;
        return s0Var == null ? r0Var.a() == null : s0Var.equals(r0Var.a());
    }

    public final int hashCode() {
        t0 t0Var = this.f2603a;
        int iHashCode = ((t0Var == null ? 0 : t0Var.hashCode()) ^ 1000003) * 1000003;
        s0 s0Var = this.b;
        return (s0Var != null ? s0Var.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f2603a + ", mobileSubtype=" + this.b + "}";
    }
}
