package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i2 extends j2 implements o3.o {
    public static final i2 l = new i2(g0.m, g0.l);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h0 f2843j;
    public final h0 k;

    public i2(h0 h0Var, h0 h0Var2) {
        this.f2843j = h0Var;
        this.k = h0Var2;
        if (h0Var.compareTo(h0Var2) > 0 || h0Var == g0.l || h0Var2 == g0.m) {
            StringBuilder sb = new StringBuilder("Invalid range: ");
            StringBuilder sb2 = new StringBuilder(16);
            h0Var.b(sb2);
            sb2.append("..");
            h0Var2.c(sb2);
            sb.append(sb2.toString());
            throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        Comparable comparable = (Comparable) obj;
        comparable.getClass();
        return this.f2843j.e(comparable) && !this.k.e(comparable);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i2) {
            i2 i2Var = (i2) obj;
            if (this.f2843j.equals(i2Var.f2843j) && this.k.equals(i2Var.k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode() + (this.f2843j.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.f2843j.b(sb);
        sb.append("..");
        this.k.c(sb);
        return sb.toString();
    }
}
