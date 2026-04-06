package p0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2794a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements e0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final k f2795j = new k();

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new l(this.f2795j);
        }
    }

    public l(j jVar) {
        this.f2794a = jVar;
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        return new c0(new e1.d(obj), new k0.b(obj.toString(), this.f2794a, 1));
    }
}
