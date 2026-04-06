package p0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class d implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2786a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a implements e0 {
        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new d(new c());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b implements e0 {
        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new d(new f());
        }
    }

    public d(e eVar) {
        this.f2786a = eVar;
    }

    @Override // p0.d0
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        byte[] bArr = (byte[]) obj;
        return new c0(new e1.d(bArr), new y(1, bArr, this.f2786a));
    }
}
