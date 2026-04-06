package t1;

import java.util.Set;
import t1.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends e.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3644a;
    public final long b;
    public final Set c;

    public c(long j10, long j11, Set set) {
        this.f3644a = j10;
        this.b = j11;
        this.c = set;
    }

    @Override // t1.e.b
    public final long a() {
        return this.f3644a;
    }

    @Override // t1.e.b
    public final Set b() {
        return this.c;
    }

    @Override // t1.e.b
    public final long c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e.b)) {
            return false;
        }
        e.b bVar = (e.b) obj;
        return this.f3644a == bVar.a() && this.b == bVar.c() && this.c.equals(bVar.b());
    }

    public final int hashCode() {
        long j10 = this.f3644a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f3644a + ", maxAllowedDelay=" + this.b + ", flags=" + this.c + "}";
    }
}
