package pa;

import d9.m;
import d9.n;
import e9.p0;
import e9.t;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.s;
import ra.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends ta.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z9.c f2895a;
    public final List b;
    public final Object c;

    public d(z9.c baseClass) {
        s.g(baseClass, "baseClass");
        this.f2895a = baseClass;
        this.b = p0.f1915j;
        this.c = m.a(n.f1828j, new aa.n(this, 13));
    }

    @Override // ta.b
    public final z9.c c() {
        return this.f2895a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d9.l, java.lang.Object] */
    @Override // pa.i, pa.a
    public final p getDescriptor() {
        return (p) this.c.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f2895a + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(z9.c baseClass, Annotation[] classAnnotations) {
        this(baseClass);
        s.g(baseClass, "baseClass");
        s.g(classAnnotations, "classAnnotations");
        this.b = t.d(classAnnotations);
    }
}
