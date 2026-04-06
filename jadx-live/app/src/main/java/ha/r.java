package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ s9.e f2278j;
    public final /* synthetic */ j k;

    public r(s9.e eVar, j jVar) {
        this.f2278j = eVar;
        this.k = jVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r7.collect(r2, r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(ha.k r7, i9.e r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ha.q
            if (r0 == 0) goto L13
            r0 = r8
            ha.q r0 = (ha.q) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ha.q r0 = new ha.q
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f2275j
            j9.a r1 = j9.a.f2417j
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            com.bumptech.glide.d.p0(r8)
            goto L73
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            ia.s r7 = r0.o
            ha.k r2 = r0.n
            ha.r r4 = r0.m
            com.bumptech.glide.d.p0(r8)     // Catch: java.lang.Throwable -> L3c
            goto L5e
        L3c:
            r8 = move-exception
            goto L7a
        L3e:
            com.bumptech.glide.d.p0(r8)
            ia.s r8 = new ia.s
            i9.j r2 = r0.getContext()
            r8.<init>(r7, r2)
            s9.e r2 = r6.f2278j     // Catch: java.lang.Throwable -> L76
            r0.m = r6     // Catch: java.lang.Throwable -> L76
            r0.n = r7     // Catch: java.lang.Throwable -> L76
            r0.o = r8     // Catch: java.lang.Throwable -> L76
            r0.k = r4     // Catch: java.lang.Throwable -> L76
            java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L76
            if (r2 != r1) goto L5b
            goto L72
        L5b:
            r4 = r6
            r2 = r7
            r7 = r8
        L5e:
            r7.releaseIntercepted()
            ha.j r7 = r4.k
            r8 = 0
            r0.m = r8
            r0.n = r8
            r0.o = r8
            r0.k = r3
            java.lang.Object r7 = r7.collect(r2, r0)
            if (r7 != r1) goto L73
        L72:
            return r1
        L73:
            d9.r0 r7 = d9.r0.f1833a
            return r7
        L76:
            r7 = move-exception
            r5 = r8
            r8 = r7
            r7 = r5
        L7a:
            r7.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.r.collect(ha.k, i9.e):java.lang.Object");
    }
}
