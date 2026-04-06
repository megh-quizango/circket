package ga;

import d9.r0;
import ea.f0;
import ja.d0;
import kotlin.jvm.internal.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class s extends c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a f2207u;

    public /* synthetic */ s(int i10, a aVar, s9.c cVar, int i11, kotlin.jvm.internal.k kVar) {
        this(i10, aVar, (i11 & 4) != 0 ? null : cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        r1 = ga.n.b;
        r2 = t();
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        return ga.l.a(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(java.lang.Object r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ga.s.H(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // ga.c, ga.z
    public final Object e(i9.e eVar, Object obj) throws Throwable {
        d0 d0VarJ;
        if (!(H(obj, true) instanceof k)) {
            return r0.f1833a;
        }
        l lVar = n.b;
        s9.c cVar = this.k;
        if (cVar == null || (d0VarJ = f0.j(cVar, obj, null)) == null) {
            throw t();
        }
        d9.g.a(d0VarJ, t());
        throw d0VarJ;
    }

    @Override // ga.c, ga.z
    public final Object h(Object obj) {
        return H(obj, false);
    }

    @Override // ga.c
    public final boolean x() {
        return this.f2207u == a.k;
    }

    public s(int i10, a aVar, s9.c cVar) {
        super(i10, cVar);
        this.f2207u = aVar;
        if (aVar != a.f2184j) {
            if (i10 < 1) {
                throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + m0.a(c.class).c() + " instead").toString());
        }
    }
}
