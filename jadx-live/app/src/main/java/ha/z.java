package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.j0 f2299j;
    public final /* synthetic */ int k;
    public final /* synthetic */ k l;

    public z(kotlin.jvm.internal.j0 j0Var, int i10, k kVar) {
        this.f2299j = j0Var;
        this.k = i10;
        this.l = kVar;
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
            boolean r0 = r8 instanceof ha.y
            if (r0 == 0) goto L13
            r0 = r8
            ha.y r0 = (ha.y) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ha.y r0 = new ha.y
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f2292j
            j9.a r1 = j9.a.f2417j
            int r2 = r0.l
            d9.r0 r3 = d9.r0.f1833a
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            com.bumptech.glide.d.p0(r8)
            return r3
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            com.bumptech.glide.d.p0(r8)
            kotlin.jvm.internal.j0 r8 = r6.f2299j
            int r2 = r8.f2477j
            int r5 = r6.k
            if (r2 < r5) goto L48
            r0.l = r4
            ha.k r8 = r6.l
            java.lang.Object r7 = r8.emit(r7, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            return r3
        L48:
            int r2 = r2 + r4
            r8.f2477j = r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.z.emit(java.lang.Object, i9.e):java.lang.Object");
    }
}
