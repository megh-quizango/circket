package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class oa extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p[] f3426j;
    public final Iterable k;
    public final k8.n l;
    public final int m;
    public final boolean n;

    public oa(g8.p[] pVarArr, Iterable<? extends g8.p> iterable, k8.n nVar, int i10, boolean z10) {
        this.f3426j = pVarArr;
        this.k = iterable;
        this.l = nVar;
        this.m = i10;
        this.n = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        int length;
        g8.p[] pVarArr = this.f3426j;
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
        ma maVar = new ma(length, rVar, this.l, this.n);
        int i10 = this.m;
        na[] naVarArr = maVar.l;
        int length2 = naVarArr.length;
        for (int i11 = 0; i11 < length2; i11++) {
            naVarArr[i11] = new na(maVar, i10);
        }
        maVar.lazySet(0);
        maVar.f3396j.onSubscribe(maVar);
        for (int i12 = 0; i12 < length2 && !maVar.o; i12++) {
            pVarArr[i12].subscribe(naVarArr[i12]);
        }
    }
}
