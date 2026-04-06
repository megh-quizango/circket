package c0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0.c f941a = d0.c.m("k");

    public static ArrayList a(d0.d dVar, r.i iVar, float f, f0 f0Var, boolean z10) {
        d0.d dVar2;
        r.i iVar2;
        float f8;
        f0 f0Var2;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (dVar.j() == 6) {
            iVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        dVar.b();
        while (dVar.e()) {
            if (dVar.l(f941a) != 0) {
                dVar.n();
            } else if (dVar.j() == 1) {
                dVar.a();
                if (dVar.j() == 7) {
                    d0.d dVar3 = dVar;
                    r.i iVar3 = iVar;
                    float f10 = f;
                    f0 f0Var3 = f0Var;
                    boolean z12 = z10;
                    f0.a aVarB = q.b(dVar3, iVar3, f10, f0Var3, false, z12);
                    dVar2 = dVar3;
                    iVar2 = iVar3;
                    f8 = f10;
                    f0Var2 = f0Var3;
                    z11 = z12;
                    arrayList.add(aVarB);
                } else {
                    dVar2 = dVar;
                    iVar2 = iVar;
                    f8 = f;
                    f0Var2 = f0Var;
                    z11 = z10;
                    while (dVar2.e()) {
                        arrayList.add(q.b(dVar2, iVar2, f8, f0Var2, true, z11));
                    }
                }
                dVar2.c();
                dVar = dVar2;
                iVar = iVar2;
                f = f8;
                f0Var = f0Var2;
                z10 = z11;
            } else {
                d0.d dVar4 = dVar;
                arrayList.add(q.b(dVar4, iVar, f, f0Var, false, z10));
                dVar = dVar4;
            }
        }
        dVar.d();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i10;
        Object obj;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            f0.a aVar = (f0.a) arrayList.get(i11);
            i11++;
            f0.a aVar2 = (f0.a) arrayList.get(i11);
            aVar.h = Float.valueOf(aVar2.g);
            if (aVar.c == null && (obj = aVar2.b) != null) {
                aVar.c = obj;
                if (aVar instanceof u.n) {
                    ((u.n) aVar).d();
                }
            }
        }
        f0.a aVar3 = (f0.a) arrayList.get(i10);
        if ((aVar3.b == null || aVar3.c == null) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
