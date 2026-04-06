package c0;

import android.graphics.Color;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0.c f942a = d0.c.m("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", CmcdConfiguration.KEY_STREAM_TYPE, "w", CmcdData.STREAMING_FORMAT_HLS, "ip", "op", "tm", "cl", "hd", "ao", "bm");
    public static final d0.c b = d0.c.m("d", "a");
    public static final d0.c c = d0.c.m("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static a0.f a(d0.e eVar, r.i iVar) {
        ArrayList arrayList;
        String str;
        boolean z10;
        long j10;
        Float f;
        Float f8;
        String str2;
        boolean z11;
        Float f10;
        String str3;
        String strT;
        byte b5;
        Float f11;
        String str4;
        Float f12;
        String str5;
        boolean z12;
        long j11;
        boolean z13;
        y.b bVar;
        y.b bVar2;
        y.b bVar3;
        y.b bVar4;
        Float f13;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        eVar.b();
        float fG = 0.0f;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        float fG4 = 0.0f;
        a0.e eVar2 = a0.e.f75j;
        z.h hVar = z.h.f4042j;
        y.n nVar = null;
        a0.d dVar = null;
        String strI = null;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        boolean zF = false;
        z.a aVar = null;
        i iVar2 = null;
        y.j jVar = null;
        y.k kVar = null;
        y.b bVarN = null;
        float fG5 = 1.0f;
        float fG6 = 0.0f;
        String strI2 = null;
        String strI3 = "UNSET";
        boolean z14 = false;
        long jH = 0;
        long jH2 = -1;
        while (eVar.e()) {
            int i10 = 1;
            switch (eVar.l(f942a)) {
                case 0:
                    j10 = jH2;
                    strI3 = eVar.i();
                    jH2 = j10;
                    break;
                case 1:
                    f = fValueOf;
                    j10 = jH2;
                    jH = eVar.h();
                    fValueOf = f;
                    jH2 = j10;
                    break;
                case 2:
                    j10 = jH2;
                    strI = eVar.i();
                    jH2 = j10;
                    break;
                case 3:
                    f8 = fValueOf;
                    str2 = strI2;
                    z11 = z14;
                    j10 = jH2;
                    int iH = eVar.h();
                    dVar = iH < 6 ? a0.d.values()[iH] : a0.d.l;
                    fValueOf = f8;
                    strI2 = str2;
                    z14 = z11;
                    jH2 = j10;
                    break;
                case 4:
                    f11 = fValueOf;
                    str4 = strI2;
                    jH2 = eVar.h();
                    fValueOf = f11;
                    strI2 = str4;
                    break;
                case 5:
                    f10 = fValueOf;
                    str3 = strI2;
                    j10 = jH2;
                    iC = (int) (e0.l.c() * eVar.h());
                    fValueOf = f10;
                    strI2 = str3;
                    jH2 = j10;
                    break;
                case 6:
                    f10 = fValueOf;
                    str3 = strI2;
                    j10 = jH2;
                    iC2 = (int) (e0.l.c() * eVar.h());
                    fValueOf = f10;
                    strI2 = str3;
                    jH2 = j10;
                    break;
                case 7:
                    f = fValueOf;
                    j10 = jH2;
                    color = Color.parseColor(eVar.i());
                    fValueOf = f;
                    jH2 = j10;
                    break;
                case 8:
                    j10 = jH2;
                    nVar = c.c(eVar, iVar);
                    jH2 = j10;
                    break;
                case 9:
                    f8 = fValueOf;
                    str2 = strI2;
                    z11 = z14;
                    j10 = jH2;
                    int iH2 = eVar.h();
                    if (iH2 >= a0.e.values().length) {
                        iVar.a("Unsupported matte type: " + iH2);
                    } else {
                        eVar2 = a0.e.values()[iH2];
                        int iOrdinal = eVar2.ordinal();
                        if (iOrdinal == 3) {
                            iVar.a("Unsupported matte type: Luma");
                        } else if (iOrdinal == 4) {
                            iVar.a("Unsupported matte type: Luma Inverted");
                        }
                        iVar.p++;
                    }
                    fValueOf = f8;
                    strI2 = str2;
                    z14 = z11;
                    jH2 = j10;
                    break;
                case 10:
                    f8 = fValueOf;
                    str2 = strI2;
                    z11 = z14;
                    j10 = jH2;
                    eVar.a();
                    while (eVar.e()) {
                        eVar.b();
                        boolean zF2 = false;
                        z.i iVar3 = null;
                        y.h hVar2 = null;
                        y.d dVarO = null;
                        while (eVar.e()) {
                            strT = eVar.t();
                            strT.getClass();
                            switch (strT) {
                                case "o":
                                    dVarO = ea.f0.O(eVar, iVar);
                                    break;
                                case "pt":
                                    hVar2 = new y.h(r.a(eVar, iVar, e0.l.c(), z.f949a, false));
                                    break;
                                case "inv":
                                    zF2 = eVar.f();
                                    break;
                                case "mode":
                                    String strI4 = eVar.i();
                                    strI4.getClass();
                                    switch (strI4.hashCode()) {
                                        case 97:
                                            b5 = !strI4.equals("a") ? (byte) -1 : (byte) 0;
                                            break;
                                        case 105:
                                            b5 = !strI4.equals("i") ? (byte) -1 : (byte) 1;
                                            break;
                                        case FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD /* 110 */:
                                            b5 = !strI4.equals(w6.a.PUSH_MINIFIED_BUTTON_TEXT) ? (byte) -1 : (byte) 2;
                                            break;
                                        case 115:
                                            b5 = !strI4.equals(CmcdData.STREAMING_FORMAT_SS) ? (byte) -1 : (byte) 3;
                                            break;
                                        default:
                                            b5 = -1;
                                            break;
                                    }
                                    z.i iVar4 = z.i.f4043j;
                                    switch (b5) {
                                        case 0:
                                            iVar3 = iVar4;
                                            break;
                                        case 1:
                                            iVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            iVar3 = z.i.l;
                                            break;
                                        case 2:
                                            iVar3 = z.i.m;
                                            break;
                                        case 3:
                                            iVar3 = z.i.k;
                                            break;
                                        default:
                                            e0.e.b("Unknown mask mode " + strT + ". Defaulting to Add.");
                                            iVar3 = iVar4;
                                            break;
                                    }
                                    break;
                                default:
                                    eVar.n();
                                    break;
                            }
                        }
                        eVar.d();
                        arrayList2.add(new z.j(iVar3, hVar2, dVarO, zF2));
                    }
                    iVar.p += arrayList2.size();
                    eVar.c();
                    fValueOf = f8;
                    strI2 = str2;
                    z14 = z11;
                    jH2 = j10;
                    break;
                case 11:
                    f8 = fValueOf;
                    str2 = strI2;
                    z11 = z14;
                    j10 = jH2;
                    eVar.a();
                    while (eVar.e()) {
                        z.c cVarA = g.a(eVar, iVar);
                        if (cVarA != null) {
                            arrayList3.add(cVarA);
                        }
                    }
                    eVar.c();
                    fValueOf = f8;
                    strI2 = str2;
                    z14 = z11;
                    jH2 = j10;
                    break;
                case 12:
                    f12 = fValueOf;
                    str5 = strI2;
                    z12 = z14;
                    eVar.b();
                    while (eVar.e()) {
                        int iL = eVar.l(b);
                        if (iL == 0) {
                            jVar = new y.j(r.a(eVar, iVar, e0.l.c(), h.f931a, false));
                        } else if (iL != 1) {
                            eVar.m();
                            eVar.n();
                        } else {
                            eVar.a();
                            if (eVar.e()) {
                                d0.c cVar = b.f921a;
                                eVar.b();
                                y.m mVar = null;
                                y.l lVar = null;
                                while (eVar.e()) {
                                    int iL2 = eVar.l(b.f921a);
                                    if (iL2 != 0) {
                                        boolean z15 = true;
                                        if (iL2 != 1) {
                                            eVar.m();
                                            eVar.n();
                                        } else {
                                            eVar.b();
                                            y.a aVarM = null;
                                            y.a aVarM2 = null;
                                            y.b bVarN2 = null;
                                            y.b bVarN3 = null;
                                            y.d dVarO2 = null;
                                            while (eVar.e()) {
                                                int iL3 = eVar.l(b.c);
                                                if (iL3 == 0) {
                                                    aVarM = ea.f0.M(eVar, iVar);
                                                } else if (iL3 == z15) {
                                                    aVarM2 = ea.f0.M(eVar, iVar);
                                                } else if (iL3 == 2) {
                                                    bVarN2 = ea.f0.N(eVar, iVar, z15);
                                                } else if (iL3 == 3) {
                                                    bVarN3 = ea.f0.N(eVar, iVar, z15);
                                                } else if (iL3 != 4) {
                                                    eVar.m();
                                                    eVar.n();
                                                } else {
                                                    dVarO2 = ea.f0.O(eVar, iVar);
                                                }
                                                z15 = true;
                                            }
                                            eVar.d();
                                            mVar = new y.m(aVarM, aVarM2, bVarN2, bVarN3, dVarO2);
                                        }
                                    } else {
                                        eVar.b();
                                        y.d dVarO3 = null;
                                        y.d dVarO4 = null;
                                        y.d dVarO5 = null;
                                        z.a0 a0Var = null;
                                        while (eVar.e()) {
                                            y.d dVar2 = dVarO3;
                                            int iL4 = eVar.l(b.b);
                                            if (iL4 != 0) {
                                                long j12 = jH2;
                                                if (iL4 == 1) {
                                                    dVarO4 = ea.f0.O(eVar, iVar);
                                                } else if (iL4 == 2) {
                                                    dVarO5 = ea.f0.O(eVar, iVar);
                                                } else if (iL4 != 3) {
                                                    eVar.m();
                                                    eVar.n();
                                                } else {
                                                    int iH3 = eVar.h();
                                                    a0Var = z.a0.k;
                                                    if (iH3 != 1 && iH3 != 2) {
                                                        iVar.a("Unsupported text range units: " + iH3);
                                                    } else if (iH3 == 1) {
                                                        a0Var = z.a0.f4034j;
                                                    }
                                                }
                                                dVarO3 = dVar2;
                                                jH2 = j12;
                                            } else {
                                                dVarO3 = ea.f0.O(eVar, iVar);
                                            }
                                        }
                                        y.d dVar3 = dVarO3;
                                        long j13 = jH2;
                                        eVar.d();
                                        lVar = new y.l((dVar3 != null || dVarO4 == null) ? dVar3 : new y.d(Collections.singletonList(new f0.a(0))), dVarO4, dVarO5, a0Var);
                                        jH2 = j13;
                                    }
                                }
                                j11 = jH2;
                                eVar.d();
                                kVar = new y.k(mVar, lVar);
                            } else {
                                j11 = jH2;
                            }
                            while (eVar.e()) {
                                eVar.n();
                            }
                            eVar.c();
                            jH2 = j11;
                        }
                    }
                    eVar.d();
                    fValueOf = f12;
                    strI2 = str5;
                    z14 = z12;
                    break;
                case 13:
                    f12 = fValueOf;
                    str5 = strI2;
                    eVar.a();
                    ArrayList arrayList4 = new ArrayList();
                    while (eVar.e()) {
                        eVar.b();
                        while (eVar.e()) {
                            int iL5 = eVar.l(c);
                            if (iL5 == 0) {
                                int iH4 = eVar.h();
                                if (iH4 == 29) {
                                    d0.c cVar2 = d.f925a;
                                    aVar = null;
                                    while (eVar.e()) {
                                        if (eVar.l(d.f925a) != 0) {
                                            eVar.m();
                                            eVar.n();
                                        } else {
                                            eVar.a();
                                            while (eVar.e()) {
                                                eVar.b();
                                                boolean z16 = false;
                                                z.a aVar2 = null;
                                                while (eVar.e()) {
                                                    int iL6 = eVar.l(d.b);
                                                    if (iL6 != 0) {
                                                        boolean z17 = z16;
                                                        if (iL6 != 1) {
                                                            eVar.m();
                                                            eVar.n();
                                                        } else if (z17) {
                                                            aVar2 = new z.a(ea.f0.N(eVar, iVar, true));
                                                        } else {
                                                            eVar.n();
                                                        }
                                                        z16 = z17;
                                                    } else {
                                                        z16 = eVar.h() == 0;
                                                    }
                                                }
                                                eVar.d();
                                                if (aVar2 != null) {
                                                    aVar = aVar2;
                                                }
                                            }
                                            eVar.c();
                                            i10 = 1;
                                        }
                                    }
                                } else {
                                    if (iH4 == 25) {
                                        j jVar2 = new j();
                                        while (eVar.e()) {
                                            if (eVar.l(j.f) != 0) {
                                                eVar.m();
                                                eVar.n();
                                            } else {
                                                eVar.a();
                                                while (eVar.e()) {
                                                    eVar.b();
                                                    String strI5 = "";
                                                    while (eVar.e()) {
                                                        int iL7 = eVar.l(j.g);
                                                        if (iL7 != 0) {
                                                            boolean z18 = z14;
                                                            if (iL7 == 1) {
                                                                strI5.getClass();
                                                                switch (strI5) {
                                                                    case "Distance":
                                                                        jVar2.d = ea.f0.N(eVar, iVar, true);
                                                                        break;
                                                                    case "Opacity":
                                                                        jVar2.b = ea.f0.N(eVar, iVar, false);
                                                                        break;
                                                                    case "Direction":
                                                                        jVar2.c = ea.f0.N(eVar, iVar, false);
                                                                        break;
                                                                    case "Shadow Color":
                                                                        jVar2.f933a = ea.f0.M(eVar, iVar);
                                                                        break;
                                                                    case "Softness":
                                                                        jVar2.e = ea.f0.N(eVar, iVar, true);
                                                                        break;
                                                                    default:
                                                                        eVar.n();
                                                                        break;
                                                                }
                                                            } else {
                                                                eVar.m();
                                                                eVar.n();
                                                            }
                                                            z14 = z18;
                                                        } else {
                                                            strI5 = eVar.i();
                                                        }
                                                    }
                                                    eVar.d();
                                                }
                                                eVar.c();
                                            }
                                        }
                                        z13 = z14;
                                        y.a aVar3 = jVar2.f933a;
                                        iVar2 = (aVar3 == null || (bVar = jVar2.b) == null || (bVar2 = jVar2.c) == null || (bVar3 = jVar2.d) == null || (bVar4 = jVar2.e) == null) ? null : new i(aVar3, bVar, bVar2, bVar3, bVar4);
                                    }
                                    z14 = z13;
                                    i10 = 1;
                                }
                            } else if (iL5 != i10) {
                                eVar.m();
                                eVar.n();
                            } else {
                                arrayList4.add(eVar.i());
                            }
                            z13 = z14;
                            z14 = z13;
                            i10 = 1;
                        }
                        eVar.d();
                        i10 = 1;
                    }
                    z12 = z14;
                    eVar.c();
                    iVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
                    fValueOf = f12;
                    strI2 = str5;
                    z14 = z12;
                    break;
                case 14:
                    f11 = fValueOf;
                    str4 = strI2;
                    fG5 = (float) eVar.g();
                    fValueOf = f11;
                    strI2 = str4;
                    break;
                case 15:
                    f11 = fValueOf;
                    str4 = strI2;
                    fG6 = (float) eVar.g();
                    fValueOf = f11;
                    strI2 = str4;
                    break;
                case 16:
                    f11 = fValueOf;
                    str4 = strI2;
                    fG3 = (float) (eVar.g() * ((double) e0.l.c()));
                    fValueOf = f11;
                    strI2 = str4;
                    break;
                case 17:
                    f11 = fValueOf;
                    str4 = strI2;
                    fG4 = (float) (eVar.g() * ((double) e0.l.c()));
                    fValueOf = f11;
                    strI2 = str4;
                    break;
                case 18:
                    f13 = fValueOf;
                    fG = (float) eVar.g();
                    fValueOf = f13;
                    break;
                case 19:
                    f13 = fValueOf;
                    fG2 = (float) eVar.g();
                    fValueOf = f13;
                    break;
                case 20:
                    f13 = fValueOf;
                    bVarN = ea.f0.N(eVar, iVar, false);
                    fValueOf = f13;
                    break;
                case 21:
                    strI2 = eVar.i();
                    break;
                case 22:
                    zF = eVar.f();
                    break;
                case 23:
                    f13 = fValueOf;
                    z14 = eVar.h() == 1;
                    fValueOf = f13;
                    break;
                case 24:
                    int iH5 = eVar.h();
                    if (iH5 >= z.h.values().length) {
                        f13 = fValueOf;
                        iVar.a("Unsupported Blend Mode: " + iH5);
                        hVar = hVar;
                    } else {
                        f13 = fValueOf;
                        hVar = z.h.values()[iH5];
                    }
                    fValueOf = f13;
                    break;
                default:
                    eVar.m();
                    eVar.n();
                    f8 = fValueOf;
                    str2 = strI2;
                    z11 = z14;
                    j10 = jH2;
                    fValueOf = f8;
                    strI2 = str2;
                    z14 = z11;
                    jH2 = j10;
                    break;
            }
        }
        Float f14 = fValueOf;
        String str6 = strI2;
        boolean z19 = z14;
        long j14 = jH2;
        eVar.d();
        ArrayList arrayList5 = new ArrayList();
        if (fG > 0.0f) {
            arrayList = arrayList3;
            str = str6;
            z10 = z19;
            arrayList5.add(new f0.a(iVar, f14, f14, null, 0.0f, Float.valueOf(fG)));
        } else {
            arrayList = arrayList3;
            str = str6;
            z10 = z19;
        }
        if (fG2 <= 0.0f) {
            fG2 = iVar.m;
        }
        arrayList5.add(new f0.a(iVar, fValueOf2, fValueOf2, null, fG, Float.valueOf(fG2)));
        arrayList5.add(new f0.a(iVar, f14, f14, null, fG2, Float.valueOf(Float.MAX_VALUE)));
        if (strI3.endsWith(".ai") || "ai".equals(str)) {
            iVar.a("Convert your Illustrator layers to shape layers.");
        }
        if (z10) {
            if (nVar == null) {
                nVar = new y.n();
            }
            y.n nVar2 = nVar;
            nVar2.m = z10;
            nVar = nVar2;
        }
        return new a0.f(arrayList, iVar, strI3, jH, dVar, j14, strI, arrayList2, nVar, iC, iC2, color, fG5, fG6, fG3, fG4, jVar, kVar, arrayList5, eVar2, bVarN, zF, aVar, iVar2, hVar);
    }
}
