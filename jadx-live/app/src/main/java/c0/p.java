package c0;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0.c f939a = d0.c.m("x", "y");

    public static int a(d0.d dVar) {
        dVar.a();
        int iG = (int) (dVar.g() * 255.0d);
        int iG2 = (int) (dVar.g() * 255.0d);
        int iG3 = (int) (dVar.g() * 255.0d);
        while (dVar.e()) {
            dVar.n();
        }
        dVar.c();
        return Color.argb(255, iG, iG2, iG3);
    }

    public static PointF b(d0.d dVar, float f) {
        int iA = r.v.a(dVar.j());
        if (iA == 0) {
            dVar.a();
            float fG = (float) dVar.g();
            float fG2 = (float) dVar.g();
            while (dVar.j() != 2) {
                dVar.n();
            }
            dVar.c();
            return new PointF(fG * f, fG2 * f);
        }
        if (iA != 2) {
            if (iA != 6) {
                throw new IllegalArgumentException("Unknown point starts with ".concat(com.google.android.gms.ads.internal.client.a.x(dVar.j())));
            }
            float fG3 = (float) dVar.g();
            float fG4 = (float) dVar.g();
            while (dVar.e()) {
                dVar.n();
            }
            return new PointF(fG3 * f, fG4 * f);
        }
        dVar.b();
        float fD = 0.0f;
        float fD2 = 0.0f;
        while (dVar.e()) {
            int iL = dVar.l(f939a);
            if (iL == 0) {
                fD = d(dVar);
            } else if (iL != 1) {
                dVar.m();
                dVar.n();
            } else {
                fD2 = d(dVar);
            }
        }
        dVar.d();
        return new PointF(fD * f, fD2 * f);
    }

    public static ArrayList c(d0.d dVar, float f) {
        ArrayList arrayList = new ArrayList();
        dVar.a();
        while (dVar.j() == 1) {
            dVar.a();
            arrayList.add(b(dVar, f));
            dVar.c();
        }
        dVar.c();
        return arrayList;
    }

    public static float d(d0.d dVar) {
        int iJ = dVar.j();
        int iA = r.v.a(iJ);
        if (iA != 0) {
            if (iA == 6) {
                return (float) dVar.g();
            }
            throw new IllegalArgumentException("Unknown value for token of type ".concat(com.google.android.gms.ads.internal.client.a.x(iJ)));
        }
        dVar.a();
        float fG = (float) dVar.g();
        while (dVar.e()) {
            dVar.n();
        }
        dVar.c();
        return fG;
    }
}
