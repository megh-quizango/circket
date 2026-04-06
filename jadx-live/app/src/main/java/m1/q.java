package m1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f2622a;
    public final n b;

    public q(i0 i0Var, n nVar) {
        this.f2622a = i0Var;
        this.b = nVar;
    }

    @Override // m1.h0
    public final a a() {
        return this.b;
    }

    @Override // m1.h0
    public final i0 b() {
        return this.f2622a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        i0 i0Var = this.f2622a;
        if (i0Var == null) {
            if (h0Var.b() != null) {
                return false;
            }
        } else if (!i0Var.equals(h0Var.b())) {
            return false;
        }
        n nVar = this.b;
        return nVar == null ? h0Var.a() == null : nVar.equals(h0Var.a());
    }

    public final int hashCode() {
        i0 i0Var = this.f2622a;
        int iHashCode = ((i0Var == null ? 0 : i0Var.hashCode()) ^ 1000003) * 1000003;
        n nVar = this.b;
        return (nVar != null ? nVar.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f2622a + ", androidClientInfo=" + this.b + "}";
    }
}
