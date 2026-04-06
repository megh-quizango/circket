package j9;

import i9.j;
import i9.k;
import kotlin.jvm.internal.p0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f {
    /* JADX WARN: Multi-variable type inference failed */
    public static i9.e a(s9.e eVar, i9.e eVar2, i9.e eVar3) {
        s.g(eVar, "<this>");
        if (eVar instanceof k9.a) {
            return ((k9.a) eVar).create(eVar2, eVar3);
        }
        j context = eVar3.getContext();
        return context == k.f2339j ? new b(eVar3, eVar, eVar2) : new c(eVar3, context, eVar, eVar2);
    }

    public static i9.e b(i9.e eVar) {
        i9.e<Object> eVarIntercepted;
        s.g(eVar, "<this>");
        k9.c cVar = eVar instanceof k9.c ? (k9.c) eVar : null;
        return (cVar == null || (eVarIntercepted = cVar.intercepted()) == null) ? eVar : eVarIntercepted;
    }

    public static Object c(i9.e eVar, s9.e eVar2, Object obj) {
        s.g(eVar2, "<this>");
        j context = eVar.getContext();
        Object dVar = context == k.f2339j ? new d(eVar) : new e(eVar, context);
        p0.d(2, eVar2);
        return eVar2.invoke(obj, dVar);
    }
}
