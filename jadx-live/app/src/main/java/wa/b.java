package wa;

import d9.o;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.p0;
import kotlin.jvm.internal.s;
import pa.i;
import wa.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f3958a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Map<z9.c, ? extends a> class2ContextualFactory, Map<z9.c, ? extends Map<z9.c, ? extends pa.b>> polyBase2Serializers, Map<z9.c, ? extends s9.c> polyBase2DefaultSerializerProvider, Map<z9.c, ? extends Map<String, ? extends pa.b>> polyBase2NamedSerializers, Map<z9.c, ? extends s9.c> polyBase2DefaultDeserializerProvider, boolean z10) {
        super(null);
        s.g(class2ContextualFactory, "class2ContextualFactory");
        s.g(polyBase2Serializers, "polyBase2Serializers");
        s.g(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        s.g(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        s.g(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f3958a = class2ContextualFactory;
        this.b = polyBase2Serializers;
        this.c = polyBase2DefaultSerializerProvider;
        this.d = polyBase2NamedSerializers;
        this.e = polyBase2DefaultDeserializerProvider;
    }

    @Override // wa.d
    public final void a(f fVar) {
        for (Map.Entry entry : this.f3958a.entrySet()) {
            z9.c cVar = (z9.c) entry.getKey();
            a aVar = (a) entry.getValue();
            if (aVar instanceof a.C0241a) {
                s.e(cVar, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                pa.b bVar = ((a.C0241a) aVar).f3956a;
                s.e(bVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
                fVar.b(cVar, bVar);
            } else {
                if (!(aVar instanceof a.b)) {
                    throw new o();
                }
                fVar.d(cVar, ((a.b) aVar).f3957a);
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            z9.c cVar2 = (z9.c) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                z9.c cVar3 = (z9.c) entry3.getKey();
                pa.b bVar2 = (pa.b) entry3.getValue();
                s.e(cVar2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                s.e(cVar3, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                s.e(bVar2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                fVar.c(cVar2, cVar3, bVar2);
            }
        }
        for (Map.Entry entry4 : this.c.entrySet()) {
            z9.c cVar4 = (z9.c) entry4.getKey();
            s9.c cVar5 = (s9.c) entry4.getValue();
            s.e(cVar4, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            s.e(cVar5, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"value\")] kotlin.Any, kotlinx.serialization.SerializationStrategy<kotlin.Any>?>");
            p0.d(1, cVar5);
            fVar.a(cVar4, cVar5);
        }
        for (Map.Entry entry5 : this.e.entrySet()) {
            z9.c cVar6 = (z9.c) entry5.getKey();
            s9.c cVar7 = (s9.c) entry5.getValue();
            s.e(cVar6, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
            s.e(cVar7, "null cannot be cast to non-null type kotlin.Function1<@[ParameterName(name = \"className\")] kotlin.String?, kotlinx.serialization.DeserializationStrategy<kotlin.Any>?>");
            p0.d(1, cVar7);
            fVar.e(cVar6, cVar7);
        }
    }

    @Override // wa.d
    public final pa.b b(z9.c cVar, List list) {
        a aVar = (a) this.f3958a.get(cVar);
        pa.b bVarA = aVar != null ? aVar.a(list) : null;
        if (bVarA instanceof pa.b) {
            return bVarA;
        }
        return null;
    }

    @Override // wa.d
    public final pa.a c(String str, z9.c baseClass) {
        s.g(baseClass, "baseClass");
        Map map = (Map) this.d.get(baseClass);
        pa.b bVar = map != null ? (pa.b) map.get(str) : null;
        if (!(bVar instanceof pa.b)) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        Object obj = this.e.get(baseClass);
        s9.c cVar = p0.e(1, obj) ? (s9.c) obj : null;
        if (cVar != null) {
            return (pa.a) cVar.invoke(str);
        }
        return null;
    }

    @Override // wa.d
    public final i d(z9.c baseClass, Object value) {
        s.g(baseClass, "baseClass");
        s.g(value, "value");
        if (((j) baseClass).d(value)) {
            Map map = (Map) this.b.get(baseClass);
            pa.b bVar = map != null ? (pa.b) map.get(m0.a(value.getClass())) : null;
            pa.b bVar2 = bVar instanceof i ? bVar : null;
            if (bVar2 != null) {
                return bVar2;
            }
            Object obj = this.c.get(baseClass);
            s9.c cVar = p0.e(1, obj) ? (s9.c) obj : null;
            if (cVar != null) {
                return (i) cVar.invoke(value);
            }
        }
        return null;
    }
}
