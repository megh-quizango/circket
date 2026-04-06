package e9;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a1 extends z0 {
    public static Object d(Map map, Object obj) {
        kotlin.jvm.internal.s.g(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static Map e(d9.q... qVarArr) {
        if (qVarArr.length <= 0) {
            return q0.f1917j;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(z0.a(qVarArr.length));
        h(linkedHashMap, qVarArr);
        return linkedHashMap;
    }

    public static LinkedHashMap f(Map map, Map map2) {
        kotlin.jvm.internal.s.g(map, "<this>");
        kotlin.jvm.internal.s.g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static void g(Map map, Iterable pairs) {
        kotlin.jvm.internal.s.g(map, "<this>");
        kotlin.jvm.internal.s.g(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            d9.q qVar = (d9.q) it.next();
            map.put(qVar.f1832j, qVar.k);
        }
    }

    public static void h(Map map, d9.q[] pairs) {
        kotlin.jvm.internal.s.g(map, "<this>");
        kotlin.jvm.internal.s.g(pairs, "pairs");
        for (d9.q qVar : pairs) {
            map.put(qVar.f1832j, qVar.k);
        }
    }

    public static Map i(Iterable iterable) {
        kotlin.jvm.internal.s.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return z0.b((d9.q) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(z0.a(collection.size()));
                g(linkedHashMap, iterable);
                return linkedHashMap;
            }
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            g(linkedHashMap2, iterable);
            int size2 = linkedHashMap2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashMap2 : z0.c(linkedHashMap2);
            }
        }
        return q0.f1917j;
    }

    public static Map j(Map map) {
        kotlin.jvm.internal.s.g(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? l(map) : z0.c(map) : q0.f1917j;
    }

    public static Map k(d9.q[] qVarArr) {
        kotlin.jvm.internal.s.g(qVarArr, "<this>");
        int length = qVarArr.length;
        if (length == 0) {
            return q0.f1917j;
        }
        if (length == 1) {
            return z0.b(qVarArr[0]);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(z0.a(qVarArr.length));
        h(linkedHashMap, qVarArr);
        return linkedHashMap;
    }

    public static LinkedHashMap l(Map map) {
        kotlin.jvm.internal.s.g(map, "<this>");
        return new LinkedHashMap(map);
    }
}
