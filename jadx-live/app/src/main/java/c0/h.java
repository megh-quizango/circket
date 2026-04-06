package c0;

import android.graphics.PointF;
import androidx.media3.exoplayer.upstream.CmcdData;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f931a = new h();
    public static final d0.c b = d0.c.m("t", "f", CmcdData.STREAMING_FORMAT_SS, "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // c0.f0
    public final Object a(d0.d dVar, float f) {
        dVar.b();
        x.b bVar = x.b.f3963j;
        String strI = null;
        String strI2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fG = 0.0f;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        float fG4 = 0.0f;
        x.b bVar2 = bVar;
        int iH = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zF = true;
        while (dVar.e()) {
            switch (dVar.l(b)) {
                case 0:
                    strI = dVar.i();
                    break;
                case 1:
                    strI2 = dVar.i();
                    break;
                case 2:
                    fG = (float) dVar.g();
                    break;
                case 3:
                    int iH2 = dVar.h();
                    bVar2 = (iH2 <= 2 && iH2 >= 0) ? x.b.values()[iH2] : bVar;
                    break;
                case 4:
                    iH = dVar.h();
                    break;
                case 5:
                    fG2 = (float) dVar.g();
                    break;
                case 6:
                    fG3 = (float) dVar.g();
                    break;
                case 7:
                    iA = p.a(dVar);
                    break;
                case 8:
                    iA2 = p.a(dVar);
                    break;
                case 9:
                    fG4 = (float) dVar.g();
                    break;
                case 10:
                    zF = dVar.f();
                    break;
                case 11:
                    dVar.a();
                    PointF pointF3 = new PointF(((float) dVar.g()) * f, ((float) dVar.g()) * f);
                    dVar.c();
                    pointF = pointF3;
                    break;
                case 12:
                    dVar.a();
                    PointF pointF4 = new PointF(((float) dVar.g()) * f, ((float) dVar.g()) * f);
                    dVar.c();
                    pointF2 = pointF4;
                    break;
                default:
                    dVar.m();
                    dVar.n();
                    break;
            }
        }
        dVar.d();
        return new x.c(strI, strI2, fG, bVar2, iH, fG2, fG3, iA, iA2, fG4, zF, pointF, pointF2);
    }
}
