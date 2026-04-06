package ua;

import va.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends w {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f3808j;
    public final ra.p k;
    public final String l;

    public /* synthetic */ n(Object obj, boolean z10, ra.p pVar, int i10, kotlin.jvm.internal.k kVar) {
        this(obj, z10, (i10 & 4) != 0 ? null : pVar);
    }

    @Override // ua.w
    public final String a() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f3808j == nVar.f3808j && kotlin.jvm.internal.s.b(this.l, nVar.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + (Boolean.hashCode(this.f3808j) * 31);
    }

    @Override // ua.w
    public final String toString() {
        boolean z10 = this.f3808j;
        String str = this.l;
        if (!z10) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        i0.a(sb, str);
        String string = sb.toString();
        kotlin.jvm.internal.s.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Object body, boolean z10, ra.p pVar) {
        super(null);
        kotlin.jvm.internal.s.g(body, "body");
        this.f3808j = z10;
        this.k = pVar;
        this.l = body.toString();
        if (pVar != null && !pVar.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
