package n1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2678a;
    public final Integer b;
    public final q c;
    public final long d;
    public final long e;
    public final Map f;
    public final Integer g;
    public final String h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f2679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f2680j;

    public j(String str, Integer num, q qVar, long j10, long j11, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f2678a = str;
        this.b = num;
        this.c = qVar;
        this.d = j10;
        this.e = j11;
        this.f = map;
        this.g = num2;
        this.h = str2;
        this.f2679i = bArr;
        this.f2680j = bArr2;
    }

    @Override // n1.r
    public final Map b() {
        return this.f;
    }

    @Override // n1.r
    public final Integer c() {
        return this.b;
    }

    @Override // n1.r
    public final q d() {
        return this.c;
    }

    @Override // n1.r
    public final long e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (!this.f2678a.equals(rVar.k())) {
            return false;
        }
        Integer num = this.b;
        if (num == null) {
            if (rVar.c() != null) {
                return false;
            }
        } else if (!num.equals(rVar.c())) {
            return false;
        }
        if (!this.c.equals(rVar.d()) || this.d != rVar.e() || this.e != rVar.l() || !this.f.equals(rVar.b())) {
            return false;
        }
        Integer num2 = this.g;
        if (num2 == null) {
            if (rVar.i() != null) {
                return false;
            }
        } else if (!num2.equals(rVar.i())) {
            return false;
        }
        String str = this.h;
        if (str == null) {
            if (rVar.j() != null) {
                return false;
            }
        } else if (!str.equals(rVar.j())) {
            return false;
        }
        boolean z10 = rVar instanceof j;
        if (Arrays.equals(this.f2679i, z10 ? ((j) rVar).f2679i : rVar.f())) {
            return Arrays.equals(this.f2680j, z10 ? ((j) rVar).f2680j : rVar.g());
        }
        return false;
    }

    @Override // n1.r
    public final byte[] f() {
        return this.f2679i;
    }

    @Override // n1.r
    public final byte[] g() {
        return this.f2680j;
    }

    public final int hashCode() {
        int iHashCode = (this.f2678a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j10 = this.d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.e;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f.hashCode()) * 1000003;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f2679i)) * 1000003) ^ Arrays.hashCode(this.f2680j);
    }

    @Override // n1.r
    public final Integer i() {
        return this.g;
    }

    @Override // n1.r
    public final String j() {
        return this.h;
    }

    @Override // n1.r
    public final String k() {
        return this.f2678a;
    }

    @Override // n1.r
    public final long l() {
        return this.e;
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f2678a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + ", productId=" + this.g + ", pseudonymousId=" + this.h + ", experimentIdsClear=" + Arrays.toString(this.f2679i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f2680j) + "}";
    }
}
