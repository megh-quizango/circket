package e9;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c0 {
    public static f9.b a(f9.b bVar) {
        bVar.d();
        bVar.l = true;
        return bVar.k > 0 ? bVar : f9.b.m;
    }

    public static f9.b b() {
        return new f9.b(0, 1, null);
    }

    public static List c(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.s.f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }
}
