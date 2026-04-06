package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d6 extends a {
    public d6(g8.l<Object> lVar, k8.e eVar) {
        super(lVar);
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        l8.g gVar = new l8.g();
        rVar.onSubscribe(gVar);
        c6 c6Var = new c6(rVar, gVar, (g8.p) this.f3248j);
        if (c6Var.getAndIncrement() == 0) {
            int iAddAndGet = 1;
            do {
                c6Var.l.subscribe(c6Var);
                iAddAndGet = c6Var.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }
}
