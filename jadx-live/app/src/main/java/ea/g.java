package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s9.c f1941j;

    public g(s9.c cVar) {
        this.f1941j = cVar;
    }

    @Override // ea.h
    public final void a(Throwable th) {
        this.f1941j.invoke(th);
    }

    public final String toString() {
        return "CancelHandler.UserSupplied[" + this.f1941j.getClass().getSimpleName() + '@' + f0.w(this) + ']';
    }
}
