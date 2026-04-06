package m1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2597a;
    public final long b;
    public final h0 c;
    public final Integer d;
    public final String e;
    public final List f;
    public final u0 g;

    public c0(long j10, long j11, h0 h0Var, Integer num, String str, List list, u0 u0Var) {
        this.f2597a = j10;
        this.b = j11;
        this.c = h0Var;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = u0Var;
    }

    @Override // m1.p0
    public final h0 a() {
        return this.c;
    }

    @Override // m1.p0
    public final List b() {
        return this.f;
    }

    @Override // m1.p0
    public final Integer c() {
        return this.d;
    }

    @Override // m1.p0
    public final String d() {
        return this.e;
    }

    @Override // m1.p0
    public final u0 e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (this.f2597a != p0Var.f() || this.b != p0Var.g()) {
            return false;
        }
        h0 h0Var = this.c;
        if (h0Var == null) {
            if (p0Var.a() != null) {
                return false;
            }
        } else if (!h0Var.equals(p0Var.a())) {
            return false;
        }
        Integer num = this.d;
        if (num == null) {
            if (p0Var.c() != null) {
                return false;
            }
        } else if (!num.equals(p0Var.c())) {
            return false;
        }
        String str = this.e;
        if (str == null) {
            if (p0Var.d() != null) {
                return false;
            }
        } else if (!str.equals(p0Var.d())) {
            return false;
        }
        List list = this.f;
        if (list == null) {
            if (p0Var.b() != null) {
                return false;
            }
        } else if (!list.equals(p0Var.b())) {
            return false;
        }
        u0 u0Var = this.g;
        return u0Var == null ? p0Var.e() == null : u0Var.equals(p0Var.e());
    }

    @Override // m1.p0
    public final long f() {
        return this.f2597a;
    }

    @Override // m1.p0
    public final long g() {
        return this.b;
    }

    public final int hashCode() {
        long j10 = this.f2597a;
        long j11 = this.b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        h0 h0Var = this.c;
        int iHashCode = (i10 ^ (h0Var == null ? 0 : h0Var.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        u0 u0Var = this.g;
        return iHashCode4 ^ (u0Var != null ? u0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f2597a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}
