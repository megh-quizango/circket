package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements j {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(ha.k r6, i9.e r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ha.a
            if (r0 == 0) goto L13
            r0 = r7
            ha.a r0 = (ha.a) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ha.a r0 = new ha.a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            ia.s r6 = r0.f2237j
            com.bumptech.glide.d.p0(r7)     // Catch: java.lang.Throwable -> L29
            goto L4b
        L29:
            r7 = move-exception
            goto L55
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            com.bumptech.glide.d.p0(r7)
            ia.s r7 = new ia.s
            i9.j r2 = r0.getContext()
            r7.<init>(r6, r2)
            r0.f2237j = r7     // Catch: java.lang.Throwable -> L51
            r0.m = r3     // Catch: java.lang.Throwable -> L51
            java.lang.Object r6 = r5.d(r7, r0)     // Catch: java.lang.Throwable -> L51
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r6 = r7
        L4b:
            r6.releaseIntercepted()
            d9.r0 r6 = d9.r0.f1833a
            return r6
        L51:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L55:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.b.collect(ha.k, i9.e):java.lang.Object");
    }

    public abstract Object d(ia.s sVar, a aVar);
}
