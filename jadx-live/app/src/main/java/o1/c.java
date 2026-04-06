package o1;

import r.v;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2726a;
    public final long b;

    public c(int i10, long j10) {
        if (i10 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f2726a = i10;
        this.b = j10;
    }

    @Override // o1.g
    public final long a() {
        return this.b;
    }

    @Override // o1.g
    public final int b() {
        return this.f2726a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        int iB = gVar.b();
        int i10 = this.f2726a;
        if (i10 != 0) {
            return (i10 == iB) && this.b == gVar.a();
        }
        throw null;
    }

    public final int hashCode() {
        int iA = (v.a(this.f2726a) ^ 1000003) * 1000003;
        long j10 = this.b;
        return iA ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i10 = this.f2726a;
        sb.append(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        return androidx.compose.ui.graphics.vector.a.i(this.b, "}", sb);
    }
}
