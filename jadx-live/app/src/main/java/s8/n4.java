package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n4 extends g8.l implements n8.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3406j;

    public n4(Object obj) {
        this.f3406j = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f3406j;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        j7 j7Var = new j7(rVar, this.f3406j);
        rVar.onSubscribe(j7Var);
        j7Var.run();
    }
}
