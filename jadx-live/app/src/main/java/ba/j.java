package ba;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f912a;
    public final y9.f b;

    public j(String value, y9.f range) {
        kotlin.jvm.internal.s.g(value, "value");
        kotlin.jvm.internal.s.g(range, "range");
        this.f912a = value;
        this.b = range;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.s.b(this.f912a, jVar.f912a) && kotlin.jvm.internal.s.b(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f912a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f912a + ", range=" + this.b + ')';
    }
}
