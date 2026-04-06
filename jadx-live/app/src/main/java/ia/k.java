package ia;

import ea.c0;
import kotlin.jvm.internal.l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements ha.k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ l0 f2348j;
    public final /* synthetic */ c0 k;
    public final /* synthetic */ l l;
    public final /* synthetic */ ha.k m;

    public k(l0 l0Var, c0 c0Var, l lVar, ha.k kVar) {
        this.f2348j = l0Var;
        this.k = c0Var;
        this.l = lVar;
        this.m = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, i9.e r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ia.j
            if (r0 == 0) goto L13
            r0 = r8
            ia.j r0 = (ia.j) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            ia.j r0 = new ia.j
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.l
            j9.a r1 = j9.a.f2417j
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.k
            ia.k r0 = r0.f2347j
            com.bumptech.glide.d.p0(r8)
            goto L54
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            com.bumptech.glide.d.p0(r8)
            kotlin.jvm.internal.l0 r8 = r6.f2348j
            java.lang.Object r8 = r8.f2480j
            ea.i1 r8 = (ea.i1) r8
            if (r8 == 0) goto L53
            ia.m r2 = new ia.m
            r2.<init>()
            r8.cancel(r2)
            r0.f2347j = r6
            r0.k = r7
            r0.n = r3
            java.lang.Object r8 = r8.j(r0)
            if (r8 != r1) goto L53
            return r1
        L53:
            r0 = r6
        L54:
            kotlin.jvm.internal.l0 r8 = r0.f2348j
            ea.c0 r1 = r0.k
            ea.d0 r2 = ea.d0.f1934j
            ia.i r2 = new ia.i
            ia.l r4 = r0.l
            ha.k r0 = r0.m
            r5 = 0
            r2.<init>(r4, r0, r7, r5)
            ea.a2 r7 = ea.f0.J(r1, r5, r2, r3)
            r8.f2480j = r7
            d9.r0 r7 = d9.r0.f1833a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ia.k.emit(java.lang.Object, i9.e):java.lang.Object");
    }
}
