package m1;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2590a;
    public final Integer b;
    public final j0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final r0 h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l0 f2591i;

    public a0(long j10, Integer num, j0 j0Var, long j11, byte[] bArr, String str, long j12, r0 r0Var, l0 l0Var) {
        this.f2590a = j10;
        this.b = num;
        this.c = j0Var;
        this.d = j11;
        this.e = bArr;
        this.f = str;
        this.g = j12;
        this.h = r0Var;
        this.f2591i = l0Var;
    }

    @Override // m1.o0
    public final j0 a() {
        return this.c;
    }

    @Override // m1.o0
    public final Integer b() {
        return this.b;
    }

    @Override // m1.o0
    public final long c() {
        return this.f2590a;
    }

    @Override // m1.o0
    public final long d() {
        return this.d;
    }

    @Override // m1.o0
    public final l0 e() {
        return this.f2591i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (this.f2590a != o0Var.c()) {
            return false;
        }
        Integer num = this.b;
        if (num == null) {
            if (o0Var.b() != null) {
                return false;
            }
        } else if (!num.equals(o0Var.b())) {
            return false;
        }
        j0 j0Var = this.c;
        if (j0Var == null) {
            if (o0Var.a() != null) {
                return false;
            }
        } else if (!j0Var.equals(o0Var.a())) {
            return false;
        }
        if (this.d != o0Var.d()) {
            return false;
        }
        if (!Arrays.equals(this.e, o0Var instanceof a0 ? ((a0) o0Var).e : o0Var.g())) {
            return false;
        }
        String str = this.f;
        if (str == null) {
            if (o0Var.h() != null) {
                return false;
            }
        } else if (!str.equals(o0Var.h())) {
            return false;
        }
        if (this.g != o0Var.i()) {
            return false;
        }
        r0 r0Var = this.h;
        if (r0Var == null) {
            if (o0Var.f() != null) {
                return false;
            }
        } else if (!r0Var.equals(o0Var.f())) {
            return false;
        }
        l0 l0Var = this.f2591i;
        return l0Var == null ? o0Var.e() == null : l0Var.equals(o0Var.e());
    }

    @Override // m1.o0
    public final r0 f() {
        return this.h;
    }

    @Override // m1.o0
    public final byte[] g() {
        return this.e;
    }

    @Override // m1.o0
    public final String h() {
        return this.f;
    }

    public final int hashCode() {
        long j10 = this.f2590a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        j0 j0Var = this.c;
        int iHashCode2 = (iHashCode ^ (j0Var == null ? 0 : j0Var.hashCode())) * 1000003;
        long j11 = this.d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j12 = this.g;
        int i11 = (iHashCode4 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        r0 r0Var = this.h;
        int iHashCode5 = (i11 ^ (r0Var == null ? 0 : r0Var.hashCode())) * 1000003;
        l0 l0Var = this.f2591i;
        return iHashCode5 ^ (l0Var != null ? l0Var.hashCode() : 0);
    }

    @Override // m1.o0
    public final long i() {
        return this.g;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f2590a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.f2591i + "}";
    }
}
