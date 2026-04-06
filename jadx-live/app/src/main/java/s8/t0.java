package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p[] f3471j;
    public final Iterable k;
    public final k8.n l;
    public final int m;
    public final boolean n;

    public t0(g8.p[] pVarArr, Iterable<? extends g8.p> iterable, k8.n nVar, int i10, boolean z10) {
        this.f3471j = pVarArr;
        this.k = iterable;
        this.l = nVar;
        this.m = i10;
        this.n = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        int length;
        g8.p[] pVarArr = this.f3471j;
        if (pVarArr == null) {
            pVarArr = new g8.p[8];
            length = 0;
            for (g8.p pVar : this.k) {
                if (length == pVarArr.length) {
                    g8.p[] pVarArr2 = new g8.p[(length >> 2) + length];
                    System.arraycopy(pVarArr, 0, pVarArr2, 0, length);
                    pVarArr = pVarArr2;
                }
                pVarArr[length] = pVar;
                length++;
            }
        } else {
            length = pVarArr.length;
        }
        if (length == 0) {
            l8.d.a(rVar);
            return;
        }
        s0 s0Var = new s0(length, this.m, rVar, this.l, this.n);
        r0[] r0VarArr = s0Var.l;
        int length2 = r0VarArr.length;
        s0Var.f3460j.onSubscribe(s0Var);
        for (int i10 = 0; i10 < length2 && !s0Var.f3461q && !s0Var.p; i10++) {
            pVarArr[i10].subscribe(r0VarArr[i10]);
        }
    }
}
