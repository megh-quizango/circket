package wa;

import e9.l0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.s;
import wa.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f3959a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public boolean f;

    @Override // wa.f
    public final void a(z9.c cVar, s9.c cVar2) {
        h(cVar, cVar2, false);
    }

    @Override // wa.f
    public final void b(z9.c cVar, pa.b serializer) {
        s.g(serializer, "serializer");
        j(cVar, new a.C0241a(serializer), false);
    }

    @Override // wa.f
    public final void c(z9.c cVar, z9.c cVar2, pa.b bVar) {
        i(cVar, cVar2, bVar, false);
    }

    @Override // wa.f
    public final void d(z9.c kClass, s9.c provider) {
        s.g(kClass, "kClass");
        s.g(provider, "provider");
        j(kClass, new a.b(provider), false);
    }

    @Override // wa.f
    public final void e(z9.c cVar, s9.c cVar2) {
        g(cVar, cVar2, false);
    }

    public final b f() {
        return new b(this.f3959a, this.b, this.c, this.d, this.e, this.f);
    }

    public final void g(z9.c cVar, s9.c cVar2, boolean z10) {
        HashMap map = this.e;
        s9.c cVar3 = (s9.c) map.get(cVar);
        if (cVar3 == null || cVar3.equals(cVar2) || z10) {
            map.put(cVar, cVar2);
            return;
        }
        throw new IllegalArgumentException("Default deserializers provider for " + cVar + " is already registered: " + cVar3);
    }

    public final void h(z9.c cVar, s9.c cVar2, boolean z10) {
        HashMap map = this.c;
        s9.c cVar3 = (s9.c) map.get(cVar);
        if (cVar3 == null || cVar3.equals(cVar2) || z10) {
            map.put(cVar, cVar2);
            return;
        }
        throw new IllegalArgumentException("Default serializers provider for " + cVar + " is already registered: " + cVar3);
    }

    public final void i(z9.c cVar, z9.c cVar2, pa.b bVar, boolean z10) {
        Object next;
        String strH = bVar.getDescriptor().h();
        HashMap map = this.b;
        Object map2 = map.get(cVar);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(cVar, map2);
        }
        Map map3 = (Map) map2;
        pa.b bVar2 = (pa.b) map3.get(cVar2);
        HashMap map4 = this.d;
        Object map5 = map4.get(cVar);
        if (map5 == null) {
            map5 = new HashMap();
            map4.put(cVar, map5);
        }
        Map map6 = (Map) map5;
        if (z10) {
            if (bVar2 != null) {
                map6.remove(bVar2.getDescriptor().h());
            }
            map3.put(cVar2, bVar);
            map6.put(strH, bVar);
            return;
        }
        if (bVar2 != null) {
            if (!bVar2.equals(bVar)) {
                throw new c(cVar, cVar2);
            }
        }
        pa.b bVar3 = (pa.b) map6.get(strH);
        if (bVar3 == null) {
            map3.put(cVar2, bVar);
            map6.put(strH, bVar);
            return;
        }
        Object obj = map.get(cVar);
        s.d(obj);
        Set setEntrySet = ((Map) obj).entrySet();
        s.g(setEntrySet, "<this>");
        Iterator it = new l0(setEntrySet).f1911a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Map.Entry) next).getValue() == bVar3) {
                    break;
                }
            }
        }
        throw new IllegalArgumentException("Multiple polymorphic serializers for base class '" + cVar + "' have the same serial name '" + strH + "': '" + cVar2 + "' and '" + ((Map.Entry) next) + '\'');
    }

    public final void j(z9.c forClass, a aVar, boolean z10) {
        a aVar2;
        s.g(forClass, "forClass");
        HashMap map = this.f3959a;
        if (!z10 && (aVar2 = (a) map.get(forClass)) != null && !aVar2.equals(aVar)) {
            throw new c("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
        }
        map.put(forClass, aVar);
        s.g(forClass, "<this>");
        if (pa.e.C(forClass).isInterface()) {
            this.f = true;
        }
    }
}
