package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends g8.l {
    public i1(g8.n nVar) {
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        h1 h1Var = new h1(rVar);
        rVar.onSubscribe(h1Var);
        try {
            throw null;
        } catch (Throwable th) {
            ea.f0.b0(th);
            if (l8.c.b((i8.b) h1Var.get())) {
                com.bumptech.glide.d.d0(th);
                return;
            }
            try {
                h1Var.f3345j.onError(th);
            } finally {
                l8.c.a(h1Var);
            }
        }
    }
}
