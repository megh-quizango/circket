package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v9 extends z8.c {
    public final w9 k;
    public final c9.f l;
    public boolean m;

    public v9(w9 w9Var, c9.f fVar) {
        this.k = w9Var;
        this.l = fVar;
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.m) {
            return;
        }
        this.m = true;
        w9 w9Var = this.k;
        w9Var.f3539s.c(this);
        w9Var.l.offer(new x9(this.l, null));
        if (w9Var.m0()) {
            w9Var.q0();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.m) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.m = true;
        w9 w9Var = this.k;
        w9Var.f3540t.dispose();
        w9Var.f3539s.dispose();
        w9Var.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        dispose();
        onComplete();
    }
}
