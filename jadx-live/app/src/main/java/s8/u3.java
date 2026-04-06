package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u3 extends a {
    public final v3 k;

    public u3(Object obj, v3 v3Var) {
        super(obj);
        this.k = v3Var;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        this.k.subscribe(rVar);
    }
}
