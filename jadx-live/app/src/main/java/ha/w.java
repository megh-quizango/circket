package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k f2288j;
    public final /* synthetic */ kotlin.jvm.internal.l0 k;

    public w(k kVar, kotlin.jvm.internal.l0 l0Var) {
        this.f2288j = kVar;
        this.k = l0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r5, i9.e r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ha.v
            if (r0 == 0) goto L13
            r0 = r6
            ha.v r0 = (ha.v) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ha.v r0 = new ha.v
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            ha.w r5 = r0.f2287j
            com.bumptech.glide.d.p0(r6)     // Catch: java.lang.Throwable -> L29
            goto L43
        L29:
            r6 = move-exception
            goto L48
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            com.bumptech.glide.d.p0(r6)
            ha.k r6 = r4.f2288j     // Catch: java.lang.Throwable -> L46
            r0.f2287j = r4     // Catch: java.lang.Throwable -> L46
            r0.m = r3     // Catch: java.lang.Throwable -> L46
            java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L46
            if (r5 != r1) goto L43
            return r1
        L43:
            d9.r0 r5 = d9.r0.f1833a
            return r5
        L46:
            r6 = move-exception
            r5 = r4
        L48:
            kotlin.jvm.internal.l0 r5 = r5.k
            r5.f2480j = r6
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.w.emit(java.lang.Object, i9.e):java.lang.Object");
    }
}
