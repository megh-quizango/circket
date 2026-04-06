package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f2245j;
    public final /* synthetic */ s9.e k;

    public d0(j jVar, s9.e eVar) {
        this.f2245j = jVar;
        this.k = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(ha.k r6, i9.e r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ha.c0
            if (r0 == 0) goto L13
            r0 = r7
            ha.c0 r0 = (ha.c0) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ha.c0 r0 = new ha.c0
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f2243j
            j9.a r1 = j9.a.f2417j
            int r2 = r0.k
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            ha.f0 r6 = r0.m
            com.bumptech.glide.d.p0(r7)     // Catch: ia.a -> L29
            goto L50
        L29:
            r7 = move-exception
            goto L4c
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            com.bumptech.glide.d.p0(r7)
            ha.j r7 = r5.f2245j
            ha.f0 r2 = new ha.f0
            s9.e r4 = r5.k
            r2.<init>(r4, r6)
            r0.m = r2     // Catch: ia.a -> L4a
            r0.k = r3     // Catch: ia.a -> L4a
            java.lang.Object r6 = r7.collect(r2, r0)     // Catch: ia.a -> L4a
            if (r6 != r1) goto L50
            return r1
        L4a:
            r7 = move-exception
            r6 = r2
        L4c:
            java.lang.Object r0 = r7.f2341j
            if (r0 != r6) goto L53
        L50:
            d9.r0 r6 = d9.r0.f1833a
            return r6
        L53:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.d0.collect(ha.k, i9.e):java.lang.Object");
    }
}
