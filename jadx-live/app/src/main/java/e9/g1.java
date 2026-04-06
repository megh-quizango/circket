package e9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends b {
    public int l;
    public int m;
    public final /* synthetic */ h1 n;

    public g1(h1 h1Var) {
        this.n = h1Var;
        this.l = h1Var.size();
        this.m = h1Var.l;
    }

    @Override // e9.b
    public final void a() {
        int i10 = this.l;
        if (i10 == 0) {
            this.f1904j = 2;
            return;
        }
        h1 h1Var = this.n;
        Object[] objArr = h1Var.f1910j;
        int i11 = this.m;
        this.k = objArr[i11];
        this.f1904j = 1;
        this.m = (i11 + 1) % h1Var.k;
        this.l = i10 - 1;
    }
}
