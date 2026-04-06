package ja;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements ea.c0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i9.j f2423j;

    public c(i9.j jVar) {
        this.f2423j = jVar;
    }

    @Override // ea.c0
    public final i9.j getCoroutineContext() {
        return this.f2423j;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f2423j + ')';
    }
}
