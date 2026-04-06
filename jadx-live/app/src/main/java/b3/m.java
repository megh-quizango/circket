package b3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class m extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f868a;

    public m() {
        this.f868a = -1.0f;
    }

    @Override // b3.e
    public final void a(r rVar, float f, float f8) {
        float f10 = f8 * f;
        rVar.e(0.0f, f10, 180.0f, 90.0f);
        float f11 = f10 * 2.0f;
        rVar.a(0.0f, 0.0f, f11, f11, 180.0f, 90.0f);
    }

    @Deprecated
    public m(float f) {
        this.f868a = f;
    }
}
