package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q2 extends g1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final q2 f2851q;
    public final transient g2 n;
    public final transient int o;
    public transient f1 p;

    static {
        g2 g2Var = new g2();
        g2Var.d(3);
        f2851q = new q2(g2Var);
    }

    public q2(g2 g2Var) {
        this.n = g2Var;
        long j10 = 0;
        int i10 = 0;
        while (true) {
            int i11 = g2Var.c;
            if (i10 >= i11) {
                this.o = p9.a.I(j10);
                return;
            } else {
                com.bumptech.glide.d.t(i10, i11);
                j10 += (long) g2Var.b[i10];
                i10++;
            }
        }
    }

    @Override // p3.n0
    public final boolean f() {
        throw null;
    }

    @Override // p3.g1
    public final i1 h() {
        f1 f1Var = this.p;
        if (f1Var != null) {
            return f1Var;
        }
        f1 f1Var2 = new f1(this, 1);
        this.p = f1Var2;
        return f1Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.o;
    }
}
