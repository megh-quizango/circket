package c0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0.c f919a = d0.c.m("k", "x", "y");

    public static y.e a(d0.e eVar, r.i iVar) {
        ArrayList arrayList = new ArrayList();
        if (eVar.j() == 1) {
            eVar.a();
            while (eVar.e()) {
                d0.e eVar2 = eVar;
                r.i iVar2 = iVar;
                arrayList.add(new u.n(iVar2, q.b(eVar2, iVar2, e0.l.c(), f.e, eVar.j() == 3, false)));
                eVar = eVar2;
                iVar = iVar2;
            }
            eVar.c();
            r.b(arrayList);
        } else {
            arrayList.add(new f0.a(p.b(eVar, e0.l.c())));
        }
        return new y.e(arrayList);
    }

    public static y.o b(d0.e eVar, r.i iVar) {
        eVar.b();
        y.e eVarA = null;
        y.b bVarN = null;
        boolean z10 = false;
        y.b bVarN2 = null;
        while (eVar.j() != 4) {
            int iL = eVar.l(f919a);
            if (iL == 0) {
                eVarA = a(eVar, iVar);
            } else if (iL != 1) {
                if (iL != 2) {
                    eVar.m();
                    eVar.n();
                } else if (eVar.j() == 6) {
                    eVar.n();
                    z10 = true;
                } else {
                    bVarN = ea.f0.N(eVar, iVar, true);
                }
            } else if (eVar.j() == 6) {
                eVar.n();
                z10 = true;
            } else {
                bVarN2 = ea.f0.N(eVar, iVar, true);
            }
        }
        eVar.d();
        if (z10) {
            iVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new y.i(bVarN2, bVarN);
    }
}
