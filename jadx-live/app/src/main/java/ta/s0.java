package ta;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3698a;
    public final List b;
    public final Object c;

    public s0(String serialName, Object objectInstance) {
        kotlin.jvm.internal.s.g(serialName, "serialName");
        kotlin.jvm.internal.s.g(objectInstance, "objectInstance");
        this.f3698a = objectInstance;
        this.b = e9.p0.f1915j;
        this.c = d9.m.a(d9.n.f1828j, new androidx.compose.runtime.d(6, serialName, this));
    }

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        int iDecodeElementIndex;
        kotlin.jvm.internal.s.g(decoder, "decoder");
        ra.p descriptor = getDescriptor();
        sa.c cVarBeginStructure = decoder.beginStructure(descriptor);
        if (!cVarBeginStructure.decodeSequentially() && (iDecodeElementIndex = cVarBeginStructure.decodeElementIndex(getDescriptor())) != -1) {
            throw new pa.h(a5.a.h(iDecodeElementIndex, "Unexpected index "));
        }
        cVarBeginStructure.endStructure(descriptor);
        return this.f3698a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d9.l, java.lang.Object] */
    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return (ra.p) this.c.getValue();
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object value) {
        kotlin.jvm.internal.s.g(value, "value");
        fVar.beginStructure(getDescriptor()).endStructure(getDescriptor());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0(String serialName, Object objectInstance, Annotation[] classAnnotations) {
        this(serialName, objectInstance);
        kotlin.jvm.internal.s.g(serialName, "serialName");
        kotlin.jvm.internal.s.g(objectInstance, "objectInstance");
        kotlin.jvm.internal.s.g(classAnnotations, "classAnnotations");
        this.b = e9.t.d(classAnnotations);
    }
}
