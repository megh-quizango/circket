package e9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c1 extends b1 {
    public static List m(Map map) {
        kotlin.jvm.internal.s.g(map, "<this>");
        int size = map.size();
        p0 p0Var = p0.f1915j;
        if (size == 0) {
            return p0Var;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return p0Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return c0.c(new d9.q(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new d9.q(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new d9.q(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }
}
