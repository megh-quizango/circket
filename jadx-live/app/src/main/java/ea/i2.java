package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i2 extends y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i2 f1947j = new i2();

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        m2 m2Var = (m2) jVar.get(m2.k);
        if (m2Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        m2Var.f1954j = true;
    }

    @Override // ea.y
    public final boolean isDispatchNeeded(i9.j jVar) {
        return false;
    }

    @Override // ea.y
    public final y limitedParallelism(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // ea.y
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
