package b3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f848a;

    public f() {
        this.f848a = -1.0f;
    }

    @Override // b3.e
    public final void a(r rVar, float f, float f8) {
        float f10 = f8 * f;
        rVar.e(0.0f, f10, 180.0f, 90.0f);
        double d = f10;
        rVar.d((float) (Math.sin(Math.toRadians(90.0f)) * d), (float) (Math.sin(Math.toRadians(0.0f)) * d));
    }

    @Deprecated
    public f(float f) {
        this.f848a = f;
    }
}
