package ia;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements i9.e, k9.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i9.e f2357j;
    public final i9.j k;

    public w(i9.e<Object> eVar, i9.j jVar) {
        this.f2357j = eVar;
        this.k = jVar;
    }

    @Override // k9.d
    public final k9.d getCallerFrame() {
        i9.e eVar = this.f2357j;
        if (eVar instanceof k9.d) {
            return (k9.d) eVar;
        }
        return null;
    }

    @Override // i9.e
    public final i9.j getContext() {
        return this.k;
    }

    @Override // i9.e
    public final void resumeWith(Object obj) {
        this.f2357j.resumeWith(obj);
    }
}
