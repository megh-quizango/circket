package c0;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0.c f943a = d0.c.m("w", CmcdData.STREAMING_FORMAT_HLS, "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final d0.c b = d0.c.m("id", "layers", "w", CmcdData.STREAMING_FORMAT_HLS, "p", "u");
    public static final d0.c c = d0.c.m("list");
    public static final d0.c d = d0.c.m("cm", "tm", "dr");

    public static r.i a(d0.e eVar) {
        ArrayList arrayList;
        float f;
        SparseArrayCompat sparseArrayCompat;
        float f8;
        float f10;
        SparseArrayCompat sparseArrayCompat2;
        float f11;
        float f12;
        float f13;
        float fC = e0.l.c();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        SparseArrayCompat sparseArrayCompat3 = new SparseArrayCompat();
        r.i iVar = new r.i();
        eVar.b();
        float fG = 0.0f;
        int iG = 0;
        int iG2 = 0;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        while (eVar.e()) {
            float f14 = fC;
            switch (eVar.l(f943a)) {
                case 0:
                    arrayList = arrayList3;
                    f = fG;
                    sparseArrayCompat = sparseArrayCompat3;
                    iG = (int) eVar.g();
                    sparseArrayCompat3 = sparseArrayCompat;
                    fC = f14;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 1:
                    arrayList = arrayList3;
                    f = fG;
                    sparseArrayCompat = sparseArrayCompat3;
                    iG2 = (int) eVar.g();
                    sparseArrayCompat3 = sparseArrayCompat;
                    fC = f14;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 2:
                    arrayList = arrayList3;
                    f = fG;
                    sparseArrayCompat = sparseArrayCompat3;
                    fG2 = (float) eVar.g();
                    sparseArrayCompat3 = sparseArrayCompat;
                    fC = f14;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 3:
                    arrayList = arrayList3;
                    f = fG;
                    sparseArrayCompat = sparseArrayCompat3;
                    fG3 = ((float) eVar.g()) - 0.01f;
                    sparseArrayCompat3 = sparseArrayCompat;
                    fC = f14;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 4:
                    sparseArrayCompat3 = sparseArrayCompat3;
                    arrayList3 = arrayList3;
                    fG = (float) eVar.g();
                    fC = f14;
                    break;
                case 5:
                    arrayList = arrayList3;
                    f = fG;
                    f8 = fG2;
                    f10 = fG3;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    String[] strArrSplit = eVar.i().split("\\.");
                    int i10 = Integer.parseInt(strArrSplit[0]);
                    int i11 = Integer.parseInt(strArrSplit[1]);
                    int i12 = Integer.parseInt(strArrSplit[2]);
                    if (i10 < 4 || (i10 <= 4 && (i11 < 4 || (i11 <= 4 && i12 < 0)))) {
                        iVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    sparseArrayCompat3 = sparseArrayCompat2;
                    fC = f14;
                    fG2 = f8;
                    fG3 = f10;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 6:
                    arrayList = arrayList3;
                    f = fG;
                    f8 = fG2;
                    f10 = fG3;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    eVar.a();
                    int i13 = 0;
                    while (eVar.e()) {
                        a0.f fVarA = s.a(eVar, iVar);
                        if (fVarA.e == a0.d.k) {
                            i13++;
                        }
                        arrayList2.add(fVarA);
                        longSparseArray.put(fVarA.d, fVarA);
                        if (i13 > 4) {
                            e0.e.b("You have " + i13 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    eVar.c();
                    sparseArrayCompat3 = sparseArrayCompat2;
                    fC = f14;
                    fG2 = f8;
                    fG3 = f10;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 7:
                    arrayList = arrayList3;
                    f = fG;
                    f8 = fG2;
                    f10 = fG3;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    eVar.a();
                    while (eVar.e()) {
                        ArrayList arrayList4 = new ArrayList();
                        LongSparseArray longSparseArray2 = new LongSparseArray();
                        eVar.b();
                        String strI = null;
                        String strI2 = null;
                        String strI3 = null;
                        int iH = 0;
                        int iH2 = 0;
                        while (eVar.e()) {
                            int iL = eVar.l(b);
                            if (iL == 0) {
                                strI = eVar.i();
                            } else if (iL == 1) {
                                eVar.a();
                                while (eVar.e()) {
                                    a0.f fVarA2 = s.a(eVar, iVar);
                                    longSparseArray2.put(fVarA2.d, fVarA2);
                                    arrayList4.add(fVarA2);
                                }
                                eVar.c();
                            } else if (iL == 2) {
                                iH = eVar.h();
                            } else if (iL == 3) {
                                iH2 = eVar.h();
                            } else if (iL == 4) {
                                strI2 = eVar.i();
                            } else if (iL != 5) {
                                eVar.m();
                                eVar.n();
                            } else {
                                strI3 = eVar.i();
                            }
                        }
                        eVar.d();
                        if (strI2 != null) {
                            r.y yVar = new r.y(iH, iH2, strI, strI2, strI3);
                            map2.put(yVar.c, yVar);
                        } else {
                            map.put(strI, arrayList4);
                        }
                    }
                    eVar.c();
                    sparseArrayCompat3 = sparseArrayCompat2;
                    fC = f14;
                    fG2 = f8;
                    fG3 = f10;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 8:
                    f = fG;
                    f8 = fG2;
                    float f15 = fG3;
                    eVar.b();
                    while (eVar.e()) {
                        if (eVar.l(c) != 0) {
                            eVar.m();
                            eVar.n();
                        } else {
                            eVar.a();
                            while (eVar.e()) {
                                d0.c cVar = l.f935a;
                                eVar.b();
                                String strI4 = null;
                                String strI5 = null;
                                String strI6 = null;
                                float fG4 = 0.0f;
                                while (eVar.e()) {
                                    float f16 = f15;
                                    int iL2 = eVar.l(l.f935a);
                                    if (iL2 != 0) {
                                        ArrayList arrayList5 = arrayList3;
                                        if (iL2 == 1) {
                                            strI5 = eVar.i();
                                        } else if (iL2 == 2) {
                                            strI6 = eVar.i();
                                        } else if (iL2 != 3) {
                                            eVar.m();
                                            eVar.n();
                                        } else {
                                            fG4 = (float) eVar.g();
                                            sparseArrayCompat3 = sparseArrayCompat3;
                                        }
                                        f15 = f16;
                                        arrayList3 = arrayList5;
                                    } else {
                                        strI4 = eVar.i();
                                        f15 = f16;
                                    }
                                }
                                ArrayList arrayList6 = arrayList3;
                                eVar.d();
                                x.d dVar = new x.d(strI4, strI5, strI6, fG4);
                                map3.put(dVar.b, dVar);
                                f15 = f15;
                                arrayList3 = arrayList6;
                            }
                            eVar.c();
                            f15 = f15;
                        }
                    }
                    arrayList = arrayList3;
                    f10 = f15;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    eVar.d();
                    sparseArrayCompat3 = sparseArrayCompat2;
                    fC = f14;
                    fG2 = f8;
                    fG3 = f10;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 9:
                    f = fG;
                    f8 = fG2;
                    f11 = fG3;
                    eVar.a();
                    while (eVar.e()) {
                        d0.c cVar2 = k.f934a;
                        ArrayList arrayList7 = new ArrayList();
                        eVar.b();
                        double dG = 0.0d;
                        double dG2 = 0.0d;
                        String strI7 = null;
                        String strI8 = null;
                        char cCharAt = 0;
                        while (eVar.e()) {
                            int iL3 = eVar.l(k.f934a);
                            if (iL3 == 0) {
                                cCharAt = eVar.i().charAt(0);
                            } else if (iL3 == 1) {
                                dG = eVar.g();
                            } else if (iL3 == 2) {
                                dG2 = eVar.g();
                            } else if (iL3 == 3) {
                                strI7 = eVar.i();
                            } else if (iL3 == 4) {
                                strI8 = eVar.i();
                            } else if (iL3 != 5) {
                                eVar.m();
                                eVar.n();
                            } else {
                                eVar.b();
                                while (eVar.e()) {
                                    if (eVar.l(k.b) != 0) {
                                        eVar.m();
                                        eVar.n();
                                    } else {
                                        eVar.a();
                                        while (eVar.e()) {
                                            arrayList7.add((z.t) g.a(eVar, iVar));
                                        }
                                        eVar.c();
                                    }
                                }
                                eVar.d();
                            }
                        }
                        eVar.d();
                        x.e eVar2 = new x.e(arrayList7, cCharAt, dG, dG2, strI7, strI8);
                        sparseArrayCompat3.put(eVar2.hashCode(), eVar2);
                    }
                    eVar.c();
                    arrayList = arrayList3;
                    f10 = f11;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    fC = f14;
                    fG2 = f8;
                    fG3 = f10;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                case 10:
                    eVar.a();
                    while (eVar.e()) {
                        eVar.b();
                        String strI9 = null;
                        float fG5 = 0.0f;
                        float fG6 = 0.0f;
                        while (eVar.e()) {
                            int iL4 = eVar.l(d);
                            if (iL4 != 0) {
                                f12 = fG;
                                if (iL4 == 1) {
                                    f13 = fG2;
                                    fG3 = fG3;
                                    fG5 = (float) eVar.g();
                                } else if (iL4 != 2) {
                                    eVar.m();
                                    eVar.n();
                                } else {
                                    f13 = fG2;
                                    fG3 = fG3;
                                    fG6 = (float) eVar.g();
                                }
                                fG = f12;
                                fG2 = f13;
                            } else {
                                f12 = fG;
                                strI9 = eVar.i();
                            }
                            fG = f12;
                        }
                        eVar.d();
                        arrayList3.add(new x.i(strI9, fG5, fG6));
                        fG3 = fG3;
                        fG2 = fG2;
                        fG = fG;
                    }
                    f = fG;
                    f8 = fG2;
                    f11 = fG3;
                    eVar.c();
                    arrayList = arrayList3;
                    f10 = f11;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    fC = f14;
                    fG2 = f8;
                    fG3 = f10;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
                default:
                    eVar.m();
                    eVar.n();
                    arrayList = arrayList3;
                    f = fG;
                    f8 = fG2;
                    f10 = fG3;
                    sparseArrayCompat2 = sparseArrayCompat3;
                    sparseArrayCompat3 = sparseArrayCompat2;
                    fC = f14;
                    fG2 = f8;
                    fG3 = f10;
                    fG = f;
                    arrayList3 = arrayList;
                    break;
            }
        }
        float f17 = fC;
        ArrayList arrayList8 = arrayList3;
        Rect rect = new Rect(0, 0, (int) (iG * f17), (int) (iG2 * f17));
        float fC2 = e0.l.c();
        iVar.k = rect;
        iVar.l = fG2;
        iVar.m = fG3;
        iVar.n = fG;
        iVar.f3010j = arrayList2;
        iVar.f3009i = longSparseArray;
        iVar.c = map;
        iVar.d = map2;
        iVar.e = fC2;
        iVar.h = sparseArrayCompat3;
        iVar.f = map3;
        iVar.g = arrayList8;
        return iVar;
    }
}
