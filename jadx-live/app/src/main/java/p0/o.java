package p0;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class o implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f2803a;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a implements e0 {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final q f2804j;

        public a(q qVar) {
            this.f2804j = qVar;
        }

        @Override // p0.e0
        public final d0 b(k0 k0Var) {
            return new o(this.f2804j);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b extends a {
        public b() {
            super(new p());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class c extends a {
        public c() {
            super(new r());
        }
    }

    public o(q qVar) {
        this.f2803a = qVar;
    }

    @Override // p0.d0
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        File file = (File) obj;
        return new c0(new e1.d(file), new k0.b(file, this.f2803a, 2));
    }
}
