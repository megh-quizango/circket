package e9;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class i1 {
    public static f9.g a(f9.g gVar) {
        gVar.f2039j.b();
        return gVar.size() > 0 ? gVar : f9.g.k;
    }

    public static Set b(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        kotlin.jvm.internal.s.f(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
