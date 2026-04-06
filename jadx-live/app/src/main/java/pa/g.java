package pa;

import d9.m;
import d9.n;
import d9.q;
import e9.a1;
import e9.p0;
import e9.t;
import e9.z0;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import ra.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends ta.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z9.c f2898a;
    public final List b;
    public final Object c;
    public final Map d;
    public final LinkedHashMap e;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Iterable f2899a;

        public a(Iterable iterable) {
            this.f2899a = iterable;
        }
    }

    public g(String serialName, z9.c baseClass, z9.c[] subclasses, b[] subclassSerializers) {
        s.g(serialName, "serialName");
        s.g(baseClass, "baseClass");
        s.g(subclasses, "subclasses");
        s.g(subclassSerializers, "subclassSerializers");
        this.f2898a = baseClass;
        this.b = p0.f1915j;
        this.c = m.a(n.f1828j, new androidx.compose.runtime.d(5, serialName, this));
        if (subclasses.length != subclassSerializers.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + ((kotlin.jvm.internal.j) baseClass).c() + " should be marked @Serializable");
        }
        int iMin = Math.min(subclasses.length, subclassSerializers.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(new q(subclasses[i10], subclassSerializers[i10]));
        }
        Map mapI = a1.i(arrayList);
        this.d = mapI;
        a aVar = new a(mapI.entrySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : aVar.f2899a) {
            String strH = ((b) entry.getValue()).getDescriptor().h();
            Object obj = linkedHashMap.get(strH);
            if (obj == null) {
                linkedHashMap.containsKey(strH);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + this.f2898a + "' have the same serial name '" + strH + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(strH, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z0.a(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (b) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.e = linkedHashMap2;
    }

    @Override // ta.b
    public final pa.a a(sa.c cVar, String str) {
        b bVar = (b) this.e.get(str);
        return bVar != null ? bVar : cVar.getSerializersModule().c(str, c());
    }

    @Override // ta.b
    public final i b(sa.b bVar, Object value) {
        s.g(value, "value");
        b bVar2 = (b) this.d.get(m0.a(value.getClass()));
        b bVarB = bVar2 != null ? bVar2 : super.b(bVar, value);
        if (bVarB != null) {
            return bVarB;
        }
        return null;
    }

    @Override // ta.b
    public final z9.c c() {
        return this.f2898a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d9.l, java.lang.Object] */
    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return (p) this.c.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(String serialName, z9.c baseClass, z9.c[] subclasses, b[] subclassSerializers, Annotation[] classAnnotations) {
        this(serialName, baseClass, subclasses, subclassSerializers);
        s.g(serialName, "serialName");
        s.g(baseClass, "baseClass");
        s.g(subclasses, "subclasses");
        s.g(subclassSerializers, "subclassSerializers");
        s.g(classAnnotations, "classAnnotations");
        this.b = t.d(classAnnotations);
    }
}
