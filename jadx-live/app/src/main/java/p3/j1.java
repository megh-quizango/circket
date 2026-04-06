package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends s0 {
    public final /* synthetic */ f1 l;

    public j1(f1 f1Var) {
        this.l = f1Var;
    }

    @Override // p3.n0
    public final boolean f() {
        return this.l.f();
    }

    @Override // java.util.List
    public final Object get(int i10) {
        f1 f1Var = this.l;
        switch (f1Var.m) {
            case 0:
                g2 g2Var = ((q2) f1Var.n).n;
                com.bumptech.glide.d.t(i10, g2Var.c);
                return new f2(g2Var, i10);
            default:
                g2 g2Var2 = ((q2) f1Var.n).n;
                com.bumptech.glide.d.t(i10, g2Var2.c);
                return g2Var2.f2841a[i10];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.l.size();
    }
}
