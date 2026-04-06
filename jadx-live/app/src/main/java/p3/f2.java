package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2839a;
    public int b;
    public final /* synthetic */ g2 c;

    public f2(g2 g2Var, int i10) {
        this.c = g2Var;
        this.f2839a = g2Var.f2841a[i10];
        this.b = i10;
    }

    public final int a() {
        int i10 = this.b;
        Object obj = this.f2839a;
        g2 g2Var = this.c;
        if (i10 == -1 || i10 >= g2Var.c || !ea.f0.t(obj, g2Var.f2841a[i10])) {
            this.b = g2Var.c(obj);
        }
        int i11 = this.b;
        if (i11 == -1) {
            return 0;
        }
        return g2Var.b[i11];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f2) {
            f2 f2Var = (f2) obj;
            if (a() == f2Var.a() && ea.f0.t(this.f2839a, f2Var.f2839a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f2839a;
        return (obj == null ? 0 : obj.hashCode()) ^ a();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f2839a);
        int iA = a();
        if (iA == 1) {
            return strValueOf;
        }
        return strValueOf + " x " + iA;
    }
}
