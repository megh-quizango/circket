package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t5 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3476j;
    public final long k;

    public t5(long j10, long j11) {
        this.f3476j = j10;
        this.k = j11;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.r rVar2;
        long j10 = this.k;
        long j11 = this.f3476j;
        r5 r5Var = new r5(rVar, j11, j10 + j11, 1);
        rVar.onSubscribe(r5Var);
        if (r5Var.n) {
            return;
        }
        long j12 = r5Var.m;
        while (true) {
            long j13 = r5Var.l;
            rVar2 = r5Var.k;
            if (j12 == j13 || r5Var.get() != 0) {
                break;
            }
            rVar2.onNext(Long.valueOf(j12));
            j12++;
        }
        if (r5Var.get() == 0) {
            r5Var.lazySet(1);
            rVar2.onComplete();
        }
    }
}
