package k1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2446a;
    public final f b;
    public final g c;

    public a(Object obj, f fVar, b bVar) {
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f2446a = obj;
        this.b = fVar;
        this.c = bVar;
    }

    @Override // k1.d
    public final Integer a() {
        return null;
    }

    @Override // k1.d
    public final e b() {
        return null;
    }

    @Override // k1.d
    public final Object c() {
        return this.f2446a;
    }

    @Override // k1.d
    public final f d() {
        return this.b;
    }

    @Override // k1.d
    public final g e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (dVar.a() != null || !this.f2446a.equals(dVar.c()) || !this.b.equals(dVar.d())) {
            return false;
        }
        g gVar = this.c;
        if (gVar == null) {
            if (dVar.e() != null) {
                return false;
            }
        } else if (!gVar.equals(dVar.e())) {
            return false;
        }
        return dVar.b() == null;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.f2446a.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003;
        g gVar = this.c;
        return (iHashCode ^ (gVar == null ? 0 : gVar.hashCode())) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f2446a + ", priority=" + this.b + ", productData=" + this.c + ", eventContext=null}";
    }
}
