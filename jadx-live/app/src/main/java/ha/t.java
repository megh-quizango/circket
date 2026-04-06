package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f2284j;
    public final /* synthetic */ s9.f k;

    public t(j jVar, s9.f fVar) {
        this.f2284j = jVar;
        this.k = fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r2.invoke(r6, r7, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(ha.k r6, i9.e r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ha.s
            if (r0 == 0) goto L13
            r0 = r7
            ha.s r0 = (ha.s) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ha.s r0 = new ha.s
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f2281j
            j9.a r1 = j9.a.f2417j
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            com.bumptech.glide.d.p0(r7)
            goto L61
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            ha.k r6 = r0.n
            ha.t r2 = r0.m
            com.bumptech.glide.d.p0(r7)
            goto L4d
        L3a:
            com.bumptech.glide.d.p0(r7)
            r0.m = r5
            r0.n = r6
            r0.k = r4
            ha.j r7 = r5.f2284j
            java.io.Serializable r7 = ha.m.e(r7, r6, r0)
            if (r7 != r1) goto L4c
            goto L60
        L4c:
            r2 = r5
        L4d:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            if (r7 == 0) goto L61
            s9.f r2 = r2.k
            r4 = 0
            r0.m = r4
            r0.n = r4
            r0.k = r3
            java.lang.Object r6 = r2.invoke(r6, r7, r0)
            if (r6 != r1) goto L61
        L60:
            return r1
        L61:
            d9.r0 r6 = d9.r0.f1833a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.t.collect(ha.k, i9.e):java.lang.Object");
    }
}
