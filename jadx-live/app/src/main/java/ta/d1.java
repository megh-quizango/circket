package ta;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 implements ra.p, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra.p f3670a;
    public final String b;
    public final Set c;

    public d1(ra.p original) {
        kotlin.jvm.internal.s.g(original, "original");
        this.f3670a = original;
        this.b = original.h() + '?';
        this.c = u0.b(original);
    }

    @Override // ta.l
    public final Set a() {
        return this.c;
    }

    @Override // ra.p
    public final boolean b() {
        return true;
    }

    @Override // ra.p
    public final int c(String name) {
        kotlin.jvm.internal.s.g(name, "name");
        return this.f3670a.c(name);
    }

    @Override // ra.p
    public final int d() {
        return this.f3670a.d();
    }

    @Override // ra.p
    public final String e(int i10) {
        return this.f3670a.e(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d1) {
            return kotlin.jvm.internal.s.b(this.f3670a, ((d1) obj).f3670a);
        }
        return false;
    }

    @Override // ra.p
    public final List f(int i10) {
        return this.f3670a.f(i10);
    }

    @Override // ra.p
    public final ra.p g(int i10) {
        return this.f3670a.g(i10);
    }

    @Override // ra.p
    public final List getAnnotations() {
        return this.f3670a.getAnnotations();
    }

    @Override // ra.p
    public final ra.u getKind() {
        return this.f3670a.getKind();
    }

    @Override // ra.p
    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        return this.f3670a.hashCode() * 31;
    }

    @Override // ra.p
    public final boolean i(int i10) {
        return this.f3670a.i(i10);
    }

    @Override // ra.p
    public final boolean isInline() {
        return this.f3670a.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3670a);
        sb.append('?');
        return sb.toString();
    }
}
