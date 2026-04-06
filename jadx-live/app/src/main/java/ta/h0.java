package ta;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h0 implements ra.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra.p f3675a;

    public h0(ra.p pVar, kotlin.jvm.internal.k kVar) {
        this.f3675a = pVar;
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
        throw new IllegalArgumentException(name.concat(" is not a valid list index"));
    }

    @Override // ra.p
    public final int d() {
        return 1;
    }

    @Override // ra.p
    public final String e(int i10) {
        return String.valueOf(i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return kotlin.jvm.internal.s.b(this.f3675a, h0Var.f3675a) && kotlin.jvm.internal.s.b(h(), h0Var.h());
    }

    @Override // ra.p
    public final List f(int i10) {
        if (i10 >= 0) {
            return e9.p0.f1915j;
        }
        StringBuilder sbP = a5.a.p(i10, "Illegal index ", ", ");
        sbP.append(h());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    @Override // ra.p
    public final ra.p g(int i10) {
        if (i10 >= 0) {
            return this.f3675a;
        }
        StringBuilder sbP = a5.a.p(i10, "Illegal index ", ", ");
        sbP.append(h());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    @Override // ra.p
    public final List getAnnotations() {
        return e9.p0.f1915j;
    }

    @Override // ra.p
    public final ra.u getKind() {
        return ra.w.f3135a;
    }

    public final int hashCode() {
        return h().hashCode() + (this.f3675a.hashCode() * 31);
    }

    @Override // ra.p
    public final boolean i(int i10) {
        if (i10 >= 0) {
            return false;
        }
        StringBuilder sbP = a5.a.p(i10, "Illegal index ", ", ");
        sbP.append(h());
        sbP.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbP.toString().toString());
    }

    @Override // ra.p
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return h() + '(' + this.f3675a + ')';
    }
}
