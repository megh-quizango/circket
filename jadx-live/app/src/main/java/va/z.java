package va;

import e9.a1;
import e9.m0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends x {
    public final ua.t k;
    public final List l;
    public final int m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ua.b json, ua.t value) {
        super(json, value, null, null, 12, null);
        kotlin.jvm.internal.s.g(json, "json");
        kotlin.jvm.internal.s.g(value, "value");
        this.k = value;
        List listS = m0.S(value.f3812j.keySet());
        this.l = listS;
        this.m = listS.size() * 2;
        this.n = -1;
    }

    @Override // va.x, sa.c
    public final int decodeElementIndex(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        int i10 = this.n;
        if (i10 >= this.m - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.n = i11;
        return i11;
    }

    @Override // va.x, va.b, ta.j1, sa.c
    public final void endStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
    }

    @Override // va.x, ta.n0
    public final String q(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return (String) this.l.get(i10 / 2);
    }

    @Override // va.x, va.b
    public final ua.i t(String tag) {
        kotlin.jvm.internal.s.g(tag, "tag");
        if (this.n % 2 != 0) {
            return (ua.i) a1.d(this.k, tag);
        }
        ta.a0 a0Var = ua.j.f3805a;
        return new ua.n(tag, true, null, 4, null);
    }

    @Override // va.x, va.b
    public final ua.i v() {
        return this.k;
    }

    @Override // va.x
    /* JADX INFO: renamed from: y */
    public final ua.t v() {
        return this.k;
    }
}
