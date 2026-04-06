package u1;

import n1.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3747a;
    public final x b;
    public final n1.r c;

    public b(long j10, x xVar, n1.r rVar) {
        this.f3747a = j10;
        if (xVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.b = xVar;
        if (rVar == null) {
            throw new NullPointerException("Null event");
        }
        this.c = rVar;
    }

    @Override // u1.l
    public final n1.r a() {
        return this.c;
    }

    @Override // u1.l
    public final long b() {
        return this.f3747a;
    }

    @Override // u1.l
    public final x c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f3747a == lVar.b() && this.b.equals(lVar.c()) && this.c.equals(lVar.a());
    }

    public final int hashCode() {
        long j10 = this.f3747a;
        return ((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f3747a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
