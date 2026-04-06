package b9;

import java.util.concurrent.TimeUnit;
import m8.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f903a;
    public final long b;
    public final TimeUnit c;

    public g(Object obj, long j10, TimeUnit timeUnit) {
        this.f903a = obj;
        this.b = j10;
        i.b(timeUnit, "unit is null");
        this.c = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (i.a(this.f903a, gVar.f903a) && this.b == gVar.b && i.a(this.c, gVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f903a;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        long j10 = this.b;
        return this.c.hashCode() + (((iHashCode * 31) + ((int) (j10 ^ (j10 >>> 31)))) * 31);
    }

    public final String toString() {
        return "Timed[time=" + this.b + ", unit=" + this.c + ", value=" + this.f903a + "]";
    }
}
