package m1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f2630a;

    public y(w wVar) {
        this.f2630a = wVar;
    }

    @Override // m1.n0
    public final m0 a() {
        return this.f2630a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        w wVar = this.f2630a;
        m0 m0VarA = ((n0) obj).a();
        return wVar == null ? m0VarA == null : wVar.equals(m0VarA);
    }

    public final int hashCode() {
        w wVar = this.f2630a;
        return (wVar == null ? 0 : wVar.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f2630a + "}";
    }
}
