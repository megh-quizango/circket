package ta;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l0 implements ra.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3684a;
    public final ra.p b;
    public final ra.p c;

    public l0(String str, ra.p pVar, ra.p pVar2, kotlin.jvm.internal.k kVar) {
        this.f3684a = str;
        this.b = pVar;
        this.c = pVar2;
    }

    @Override // ra.p
    public final boolean b() {
        return false;
    }

    @Override // ra.p
    public final int c(String name) {
        kotlin.jvm.internal.s.g(name, "name");
        Integer numF = ba.x.f(name);
        if (numF != null) {
            return numF.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // ra.p
    public final int d() {
        return 2;
    }

    @Override // ra.p
    public final String e(int i10) {
        return String.valueOf(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return kotlin.jvm.internal.s.b(this.f3684a, l0Var.f3684a) && kotlin.jvm.internal.s.b(this.b, l0Var.b) && kotlin.jvm.internal.s.b(this.c, l0Var.c);
    }

    @Override // ra.p
    public final List f(int i10) {
        if (i10 >= 0) {
            return e9.p0.f1915j;
        }
        throw new IllegalArgumentException(androidx.compose.foundation.b.w(a5.a.p(i10, "Illegal index ", ", "), this.f3684a, " expects only non-negative indices").toString());
    }

    @Override // ra.p
    public final ra.p g(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.w(a5.a.p(i10, "Illegal index ", ", "), this.f3684a, " expects only non-negative indices").toString());
        }
        int i11 = i10 % 2;
        if (i11 == 0) {
            return this.b;
        }
        if (i11 == 1) {
            return this.c;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // ra.p
    public final List getAnnotations() {
        return e9.p0.f1915j;
    }

    @Override // ra.p
    public final ra.u getKind() {
        return ra.x.f3136a;
    }

    @Override // ra.p
    public final String h() {
        return this.f3684a;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.f3684a.hashCode() * 31)) * 31);
    }

    @Override // ra.p
    public final boolean i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(androidx.compose.foundation.b.w(a5.a.p(i10, "Illegal index ", ", "), this.f3684a, " expects only non-negative indices").toString());
    }

    @Override // ra.p
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return this.f3684a + '(' + this.b + ", " + this.c + ')';
    }
}
