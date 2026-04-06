package ta;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 implements ra.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3666a;
    public final ra.o b;

    public a1(String serialName, ra.o kind) {
        kotlin.jvm.internal.s.g(serialName, "serialName");
        kotlin.jvm.internal.s.g(kind, "kind");
        this.f3666a = serialName;
        this.b = kind;
    }

    @Override // ra.p
    public final boolean b() {
        return false;
    }

    @Override // ra.p
    public final int c(String name) {
        kotlin.jvm.internal.s.g(name, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ra.p
    public final int d() {
        return 0;
    }

    @Override // ra.p
    public final String e(int i10) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return kotlin.jvm.internal.s.b(this.f3666a, a1Var.f3666a) && kotlin.jvm.internal.s.b(this.b, a1Var.b);
    }

    @Override // ra.p
    public final List f(int i10) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ra.p
    public final ra.p g(int i10) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ra.p
    public final List getAnnotations() {
        return e9.p0.f1915j;
    }

    @Override // ra.p
    public final ra.u getKind() {
        return this.b;
    }

    @Override // ra.p
    public final String h() {
        return this.f3666a;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.f3666a.hashCode();
    }

    @Override // ra.p
    public final boolean i(int i10) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // ra.p
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return androidx.compose.foundation.b.n(')', this.f3666a, new StringBuilder("PrimitiveDescriptor("));
    }
}
