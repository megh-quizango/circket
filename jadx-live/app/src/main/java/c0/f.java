package c0;

import android.graphics.Color;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements f0 {
    public static final f b = new f(0);
    public static final f c = new f(1);
    public static final f d = new f(2);
    public static final f e = new f(3);
    public static final f f = new f(4);
    public static final f g = new f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f929a;

    public /* synthetic */ f(int i10) {
        this.f929a = i10;
    }

    @Override // c0.f0
    public final Object a(d0.d dVar, float f8) {
        switch (this.f929a) {
            case 0:
                boolean z10 = dVar.j() == 1;
                if (z10) {
                    dVar.a();
                }
                double dG = dVar.g();
                double dG2 = dVar.g();
                double dG3 = dVar.g();
                double dG4 = dVar.j() == 7 ? dVar.g() : 1.0d;
                if (z10) {
                    dVar.c();
                }
                if (dG <= 1.0d && dG2 <= 1.0d && dG3 <= 1.0d) {
                    dG *= 255.0d;
                    dG2 *= 255.0d;
                    dG3 *= 255.0d;
                    if (dG4 <= 1.0d) {
                        dG4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dG4, (int) dG, (int) dG2, (int) dG3));
            case 1:
                return Float.valueOf(p.d(dVar) * f8);
            case 2:
                return Integer.valueOf(Math.round(p.d(dVar) * f8));
            case 3:
                return p.b(dVar, f8);
            case 4:
                int iJ = dVar.j();
                if (iJ == 1) {
                    return p.b(dVar, f8);
                }
                if (iJ == 3) {
                    return p.b(dVar, f8);
                }
                if (iJ != 7) {
                    throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(com.google.android.gms.ads.internal.client.a.x(iJ)));
                }
                PointF pointF = new PointF(((float) dVar.g()) * f8, ((float) dVar.g()) * f8);
                while (dVar.e()) {
                    dVar.n();
                }
                return pointF;
            default:
                boolean z11 = dVar.j() == 1;
                if (z11) {
                    dVar.a();
                }
                float fG = (float) dVar.g();
                float fG2 = (float) dVar.g();
                while (dVar.e()) {
                    dVar.n();
                }
                if (z11) {
                    dVar.c();
                }
                return new f0.d((fG / 100.0f) * f8, (fG2 / 100.0f) * f8);
        }
    }
}
