package ia;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements i9.j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i9.j f2349j;
    public final Throwable k;

    public n(Throwable th, i9.j jVar) {
        this.f2349j = jVar;
        this.k = th;
    }

    @Override // i9.j
    public final Object fold(Object obj, s9.e eVar) {
        return this.f2349j.fold(obj, eVar);
    }

    @Override // i9.j
    public final i9.h get(i9.i iVar) {
        return this.f2349j.get(iVar);
    }

    @Override // i9.j
    public final i9.j minusKey(i9.i iVar) {
        return this.f2349j.minusKey(iVar);
    }

    @Override // i9.j
    public final i9.j plus(i9.j jVar) {
        return this.f2349j.plus(jVar);
    }
}
