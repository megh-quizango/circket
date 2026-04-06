package x0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3977a = new ArrayList();

    public final synchronized ArrayList a(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        ArrayList arrayList2 = this.f3977a;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            f fVar = (f) obj;
            if ((fVar.f3976a.isAssignableFrom(cls) && cls2.isAssignableFrom(fVar.b)) && !arrayList.contains(fVar.b)) {
                arrayList.add(fVar.b);
            }
        }
        return arrayList;
    }
}
