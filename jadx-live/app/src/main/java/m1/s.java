package m1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f2623a;
    public final k0 b;

    public s(y yVar) {
        k0 k0Var = k0.f2612j;
        this.f2623a = yVar;
        this.b = k0Var;
    }

    @Override // m1.j0
    public final n0 a() {
        return this.f2623a;
    }

    @Override // m1.j0
    public final k0 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        y yVar = this.f2623a;
        if (yVar == null) {
            if (j0Var.a() != null) {
                return false;
            }
        } else if (!yVar.equals(j0Var.a())) {
            return false;
        }
        k0 k0Var = this.b;
        return k0Var == null ? j0Var.b() == null : k0Var.equals(j0Var.b());
    }

    public final int hashCode() {
        y yVar = this.f2623a;
        int iHashCode = ((yVar == null ? 0 : yVar.hashCode()) ^ 1000003) * 1000003;
        k0 k0Var = this.b;
        return (k0Var != null ? k0Var.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f2623a + ", productIdOrigin=" + this.b + "}";
    }
}
