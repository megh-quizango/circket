package androidx.compose.ui.text.android;

import e9.d0;
import e9.p0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ListUtils_androidKt {
    public static final <T> void fastForEach(List<? extends T> list, c cVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            cVar.invoke(list.get(i10));
        }
    }

    public static final <T, R, C extends Collection<? super R>> C fastMapTo(List<? extends T> list, C c, c cVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            c.add(cVar.invoke(list.get(i10)));
        }
        return c;
    }

    public static final <T, R> List<R> fastZipWithNext(List<? extends T> list, e eVar) {
        if (list.size() <= 1) {
            return p0.f1915j;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        T t2 = list.get(0);
        int iH = d0.h(list);
        while (i10 < iH) {
            i10++;
            T t10 = list.get(i10);
            arrayList.add(eVar.invoke(t2, t10));
            t2 = t10;
        }
        return arrayList;
    }
}
