package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ s9.e f2249j;
    public final /* synthetic */ k k;

    public f0(s9.e eVar, k kVar) {
        this.f2249j = eVar;
        this.k = kVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, i9.e r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ha.e0
            if (r0 == 0) goto L13
            r0 = r9
            ha.e0 r0 = (ha.e0) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            ha.e0 r0 = new ha.e0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            ha.f0 r8 = r0.f2247j
            com.bumptech.glide.d.p0(r9)
            goto L6e
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            java.lang.Object r8 = r0.n
            ha.f0 r2 = r0.f2247j
            com.bumptech.glide.d.p0(r9)
            r6 = r9
            r9 = r8
            r8 = r2
            r2 = r6
            goto L55
        L40:
            com.bumptech.glide.d.p0(r9)
            r0.f2247j = r7
            r0.n = r8
            r0.l = r4
            s9.e r9 = r7.f2249j
            java.lang.Object r9 = r9.invoke(r8, r0)
            if (r9 != r1) goto L52
            goto L6c
        L52:
            r2 = r9
            r9 = r8
            r8 = r7
        L55:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L6d
            ha.k r2 = r8.k
            r0.f2247j = r8
            r5 = 0
            r0.n = r5
            r0.l = r3
            java.lang.Object r9 = r2.emit(r9, r0)
            if (r9 != r1) goto L6e
        L6c:
            return r1
        L6d:
            r4 = 0
        L6e:
            if (r4 == 0) goto L73
            d9.r0 r8 = d9.r0.f1833a
            return r8
        L73:
            ia.a r9 = new ia.a
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.f0.emit(java.lang.Object, i9.e):java.lang.Object");
    }
}
