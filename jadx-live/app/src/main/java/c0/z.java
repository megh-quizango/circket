package c0;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f949a = new z();
    public static final d0.c b = d0.c.m("c", "v", "i", w6.a.PUSH_MINIFIED_BUTTONS_LIST);

    @Override // c0.f0
    public final Object a(d0.d dVar, float f) {
        if (dVar.j() == 1) {
            dVar.a();
        }
        dVar.b();
        ArrayList arrayListC = null;
        ArrayList arrayListC2 = null;
        ArrayList arrayListC3 = null;
        boolean zF = false;
        while (dVar.e()) {
            int iL = dVar.l(b);
            if (iL == 0) {
                zF = dVar.f();
            } else if (iL == 1) {
                arrayListC = p.c(dVar, f);
            } else if (iL == 2) {
                arrayListC2 = p.c(dVar, f);
            } else if (iL != 3) {
                dVar.m();
                dVar.n();
            } else {
                arrayListC3 = p.c(dVar, f);
            }
        }
        dVar.d();
        if (dVar.j() == 2) {
            dVar.c();
        }
        if (arrayListC == null || arrayListC2 == null || arrayListC3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (arrayListC.isEmpty()) {
            return new z.r(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = arrayListC.size();
        PointF pointF = (PointF) arrayListC.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 1; i10 < size; i10++) {
            PointF pointF2 = (PointF) arrayListC.get(i10);
            int i11 = i10 - 1;
            arrayList.add(new x.a(e0.i.a((PointF) arrayListC.get(i11), (PointF) arrayListC3.get(i11)), e0.i.a(pointF2, (PointF) arrayListC2.get(i10)), pointF2));
        }
        if (zF) {
            PointF pointF3 = (PointF) arrayListC.get(0);
            int i12 = size - 1;
            arrayList.add(new x.a(e0.i.a((PointF) arrayListC.get(i12), (PointF) arrayListC3.get(i12)), e0.i.a(pointF3, (PointF) arrayListC2.get(0)), pointF3));
        }
        return new z.r(pointF, zF, arrayList);
    }
}
