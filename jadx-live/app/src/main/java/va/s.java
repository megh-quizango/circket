package va;

import e9.a1;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import va.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k.a f3929a = new k.a();

    static {
        new k.a();
    }

    public static final void a(LinkedHashMap linkedHashMap, ra.p pVar, String str, int i10) {
        String str2 = kotlin.jvm.internal.s.b(pVar.getKind(), ra.t.f3133a) ? "enum value" : "property";
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, Integer.valueOf(i10));
            return;
        }
        throw new r("The suggested name '" + str + "' for " + str2 + ' ' + pVar.e(i10) + " is already one of the names for " + str2 + ' ' + pVar.e(((Number) a1.d(linkedHashMap, str)).intValue()) + " in " + pVar);
    }

    public static final int b(ra.p pVar, ua.b json, String name) {
        kotlin.jvm.internal.s.g(pVar, "<this>");
        kotlin.jvm.internal.s.g(json, "json");
        k kVar = json.c;
        kotlin.jvm.internal.s.g(name, "name");
        ua.g gVar = json.f3798a;
        boolean z10 = gVar.m;
        k.a key = f3929a;
        if (z10 && kotlin.jvm.internal.s.b(pVar.getKind(), ra.t.f3133a)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.s.f(lowerCase, "toLowerCase(...)");
            androidx.compose.runtime.d dVar = new androidx.compose.runtime.d(7, pVar, json);
            kVar.getClass();
            kotlin.jvm.internal.s.g(key, "key");
            Object objA = kVar.a(pVar, key);
            if (objA == null) {
                objA = dVar.invoke();
                ConcurrentHashMap concurrentHashMap = kVar.f3926a;
                Object concurrentHashMap2 = concurrentHashMap.get(pVar);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(pVar, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(key, objA);
            }
            Integer num = (Integer) ((Map) objA).get(lowerCase);
            if (num != null) {
                return num.intValue();
            }
            return -3;
        }
        d(pVar, json);
        int iC = pVar.c(name);
        if (iC != -3 || !gVar.l) {
            return iC;
        }
        androidx.compose.runtime.d dVar2 = new androidx.compose.runtime.d(7, pVar, json);
        kVar.getClass();
        kotlin.jvm.internal.s.g(key, "key");
        Object objA2 = kVar.a(pVar, key);
        if (objA2 == null) {
            objA2 = dVar2.invoke();
            ConcurrentHashMap concurrentHashMap3 = kVar.f3926a;
            Object concurrentHashMap4 = concurrentHashMap3.get(pVar);
            if (concurrentHashMap4 == null) {
                concurrentHashMap4 = new ConcurrentHashMap(2);
                concurrentHashMap3.put(pVar, concurrentHashMap4);
            }
            ((Map) concurrentHashMap4).put(key, objA2);
        }
        Integer num2 = (Integer) ((Map) objA2).get(name);
        if (num2 != null) {
            return num2.intValue();
        }
        return -3;
    }

    public static final int c(ra.p pVar, ua.b json, String name, String suffix) {
        kotlin.jvm.internal.s.g(pVar, "<this>");
        kotlin.jvm.internal.s.g(json, "json");
        kotlin.jvm.internal.s.g(name, "name");
        kotlin.jvm.internal.s.g(suffix, "suffix");
        int iB = b(pVar, json, name);
        if (iB != -3) {
            return iB;
        }
        throw new pa.h(pVar.h() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static final void d(ra.p pVar, ua.b json) {
        kotlin.jvm.internal.s.g(pVar, "<this>");
        kotlin.jvm.internal.s.g(json, "json");
        if (kotlin.jvm.internal.s.b(pVar.getKind(), ra.v.f3134a)) {
            json.f3798a.getClass();
        }
    }
}
