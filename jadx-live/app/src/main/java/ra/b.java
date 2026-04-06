package ra;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f3116a;
    public final z9.c b;
    public final String c;

    public b(p original, z9.c kClass) {
        kotlin.jvm.internal.s.g(original, "original");
        kotlin.jvm.internal.s.g(kClass, "kClass");
        this.f3116a = original;
        this.b = kClass;
        this.c = original.h() + '<' + ((kotlin.jvm.internal.j) kClass).c() + '>';
    }

    @Override // ra.p
    public final boolean b() {
        return this.f3116a.b();
    }

    @Override // ra.p
    public final int c(String name) {
        kotlin.jvm.internal.s.g(name, "name");
        return this.f3116a.c(name);
    }

    @Override // ra.p
    public final int d() {
        return this.f3116a.d();
    }

    @Override // ra.p
    public final String e(int i10) {
        return this.f3116a.e(i10);
    }

    public final boolean equals(Object obj) {
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && kotlin.jvm.internal.s.b(this.f3116a, bVar.f3116a) && kotlin.jvm.internal.s.b(bVar.b, this.b);
    }

    @Override // ra.p
    public final List f(int i10) {
        return this.f3116a.f(i10);
    }

    @Override // ra.p
    public final p g(int i10) {
        return this.f3116a.g(i10);
    }

    @Override // ra.p
    public final List getAnnotations() {
        return this.f3116a.getAnnotations();
    }

    @Override // ra.p
    public final u getKind() {
        return this.f3116a.getKind();
    }

    @Override // ra.p
    public final String h() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // ra.p
    public final boolean i(int i10) {
        return this.f3116a.i(i10);
    }

    @Override // ra.p
    public final boolean isInline() {
        return this.f3116a.isInline();
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.f3116a + ')';
    }
}
