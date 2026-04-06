package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r1 implements k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f2280j;
    public final s9.e k;

    public r1(k kVar, s9.e eVar) {
        this.f2280j = kVar;
        this.k = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [k9.c] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(k9.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ha.q1
            if (r0 == 0) goto L13
            r0 = r8
            ha.q1 r0 = (ha.q1) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            ha.q1 r0 = new ha.q1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.l
            j9.a r1 = j9.a.f2417j
            int r2 = r0.n
            d9.r0 r3 = d9.r0.f1833a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            com.bumptech.glide.d.p0(r8)
            return r3
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L34:
            ia.s r2 = r0.k
            ha.r1 r5 = r0.f2277j
            com.bumptech.glide.d.p0(r8)     // Catch: java.lang.Throwable -> L3c
            goto L5c
        L3c:
            r8 = move-exception
            goto L76
        L3e:
            com.bumptech.glide.d.p0(r8)
            ia.s r2 = new ia.s
            ha.k r8 = r7.f2280j
            i9.j r6 = r0.getContext()
            r2.<init>(r8, r6)
            s9.e r8 = r7.k     // Catch: java.lang.Throwable -> L3c
            r0.f2277j = r7     // Catch: java.lang.Throwable -> L3c
            r0.k = r2     // Catch: java.lang.Throwable -> L3c
            r0.n = r5     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r8 = r8.invoke(r2, r0)     // Catch: java.lang.Throwable -> L3c
            if (r8 != r1) goto L5b
            goto L74
        L5b:
            r5 = r7
        L5c:
            r2.releaseIntercepted()
            ha.k r8 = r5.f2280j
            boolean r2 = r8 instanceof ha.r1
            if (r2 == 0) goto L75
            ha.r1 r8 = (ha.r1) r8
            r2 = 0
            r0.f2277j = r2
            r0.k = r2
            r0.n = r4
            java.lang.Object r8 = r8.b(r0)
            if (r8 != r1) goto L75
        L74:
            return r1
        L75:
            return r3
        L76:
            r2.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.r1.b(k9.c):java.lang.Object");
    }

    @Override // ha.k
    public final Object emit(Object obj, i9.e eVar) {
        return this.f2280j.emit(obj, eVar);
    }
}
