package ia;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends f {
    public final ha.j m;

    public g(ha.j jVar, i9.j jVar2, int i10, ga.a aVar) {
        super(jVar2, i10, aVar);
        this.m = jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    @Override // ia.f, ha.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(ha.k r5, i9.e r6) throws java.lang.Throwable {
        /*
            r4 = this;
            int r0 = r4.k
            r1 = -3
            if (r0 != r1) goto L70
            i9.j r0 = r6.getContext()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            androidx.compose.ui.text.e r2 = new androidx.compose.ui.text.e
            r3 = 26
            r2.<init>(r3)
            i9.j r3 = r4.f2345j
            java.lang.Object r1 = r3.fold(r1, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L25
            i9.j r1 = r0.plus(r3)
            goto L2a
        L25:
            r1 = 0
            i9.j r1 = ea.x.a(r0, r3, r1)
        L2a:
            boolean r2 = kotlin.jvm.internal.s.b(r1, r0)
            if (r2 == 0) goto L39
            java.lang.Object r5 = r4.i(r5, r6)
            j9.a r6 = j9.a.f2417j
            if (r5 != r6) goto L79
            return r5
        L39:
            i9.f r2 = i9.f.f2338j
            i9.h r3 = r1.get(r2)
            i9.h r0 = r0.get(r2)
            boolean r0 = kotlin.jvm.internal.s.b(r3, r0)
            if (r0 == 0) goto L70
            i9.j r0 = r6.getContext()
            boolean r2 = r5 instanceof ia.v
            if (r2 != 0) goto L5c
            boolean r2 = r5 instanceof ia.q
            if (r2 == 0) goto L56
            goto L5c
        L56:
            ia.y r2 = new ia.y
            r2.<init>(r5, r0)
            r5 = r2
        L5c:
            ia.e r0 = new ia.e
            r2 = 0
            r3 = 1
            r0.<init>(r4, r2, r3)
            java.lang.Object r2 = ja.z.b(r1)
            java.lang.Object r5 = ia.c.b(r1, r5, r2, r0, r6)
            j9.a r6 = j9.a.f2417j
            if (r5 != r6) goto L79
            return r5
        L70:
            java.lang.Object r5 = super.collect(r5, r6)
            j9.a r6 = j9.a.f2417j
            if (r5 != r6) goto L79
            return r5
        L79:
            d9.r0 r5 = d9.r0.f1833a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ia.g.collect(ha.k, i9.e):java.lang.Object");
    }

    @Override // ia.f
    public final Object e(ga.w wVar, i9.e eVar) {
        Object objI = i(new v(wVar), eVar);
        return objI == j9.a.f2417j ? objI : r0.f1833a;
    }

    public abstract Object i(ha.k kVar, i9.e eVar);

    @Override // ia.f
    public final String toString() {
        return this.m + " -> " + super.toString();
    }
}
