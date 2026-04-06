package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s5 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3468j;
    public final long k;

    public s5(int i10, int i11) {
        this.f3468j = i10;
        this.k = ((long) i10) + ((long) i11);
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.r rVar2;
        r5 r5Var = new r5(rVar, this.f3468j, this.k, 0);
        rVar.onSubscribe(r5Var);
        if (r5Var.n) {
            return;
        }
        long j10 = r5Var.m;
        while (true) {
            long j11 = r5Var.l;
            rVar2 = r5Var.k;
            if (j10 == j11 || r5Var.get() != 0) {
                break;
            }
            rVar2.onNext(Integer.valueOf((int) j10));
            j10++;
        }
        if (r5Var.get() == 0) {
            r5Var.lazySet(1);
            rVar2.onComplete();
        }
    }
}
