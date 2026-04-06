package c2;

import b3.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class h extends b3.g implements Cloneable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f960j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o = -1.0f;

    public h(float f, float f8, float f10) {
        this.k = f;
        this.f960j = f8;
        b(f10);
        this.n = 0.0f;
    }

    @Override // b3.g
    public final void a(float f, float f8, float f10, r rVar) {
        float f11;
        float f12;
        float f13 = this.l;
        if (f13 == 0.0f) {
            rVar.d(f, 0.0f);
            return;
        }
        float f14 = ((this.k * 2.0f) + f13) / 2.0f;
        float f15 = f10 * this.f960j;
        float f16 = f8 + this.n;
        float fA = a5.a.a(1.0f, f10, f14, this.m * f10);
        if (fA / f14 >= 1.0f) {
            rVar.d(f, 0.0f);
            return;
        }
        float f17 = this.o;
        float f18 = f17 * f10;
        boolean z10 = f17 == -1.0f || Math.abs((f17 * 2.0f) - f13) < 0.1f;
        if (z10) {
            f11 = fA;
            f12 = 0.0f;
        } else {
            f12 = 1.75f;
            f11 = 0.0f;
        }
        float f19 = f14 + f15;
        float f20 = f11 + f15;
        float fSqrt = (float) Math.sqrt((f19 * f19) - (f20 * f20));
        float f21 = f16 - fSqrt;
        float f22 = f16 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f20));
        float f23 = (90.0f - degrees) + f12;
        rVar.d(f21, 0.0f);
        float f24 = f21 - f15;
        float f25 = f21 + f15;
        float f26 = f15 * 2.0f;
        rVar.a(f24, 0.0f, f25, f26, 270.0f, degrees);
        if (z10) {
            rVar.a(f16 - f14, (-f14) - f11, f16 + f14, f14 - f11, 180.0f - f23, (f23 * 2.0f) - 180.0f);
        } else {
            float f27 = this.k;
            float f28 = f18 * 2.0f;
            float f29 = f27 + f28;
            float f30 = f16 - f14;
            rVar.a(f30, -(f18 + f27), f29 + f30, f27 + f18, 180.0f - f23, ((f23 * 2.0f) - 180.0f) / 2.0f);
            float f31 = f16 + f14;
            float f32 = this.k;
            rVar.d(f31 - ((f32 / 2.0f) + f18), f32 + f18);
            float f33 = this.k;
            rVar.a(f31 - (f28 + f33), -(f18 + f33), f31, f33 + f18, 90.0f, f23 - 90.0f);
        }
        rVar.a(f22 - f15, 0.0f, f22 + f15, f26, 270.0f - degrees, degrees);
        rVar.d(f, 0.0f);
    }

    public final void b(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.m = f;
    }
}
