package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends f {
    public final s9.e n;

    public /* synthetic */ d(s9.e eVar, i9.j jVar, int i10, ga.a aVar, int i11, kotlin.jvm.internal.k kVar) {
        this(eVar, (i11 & 2) != 0 ? i9.k.f2339j : jVar, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? ga.a.f2184j : aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ha.f, ia.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(ga.w r5, i9.e r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ha.c
            if (r0 == 0) goto L13
            r0 = r6
            ha.c r0 = (ha.c) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L1a
        L13:
            ha.c r0 = new ha.c
            k9.c r6 = (k9.c) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.k
            j9.a r1 = j9.a.f2417j
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            ga.w r5 = r0.f2242j
            com.bumptech.glide.d.p0(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            com.bumptech.glide.d.p0(r6)
            r0.f2242j = r5
            r0.m = r3
            java.lang.Object r6 = super.e(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            ga.i r5 = (ga.i) r5
            ga.h r5 = r5.m
            boolean r5 = r5.r()
            if (r5 == 0) goto L4e
            d9.r0 r5 = d9.r0.f1833a
            return r5
        L4e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.d.e(ga.w, i9.e):java.lang.Object");
    }

    @Override // ha.f, ia.f
    public final ia.f f(i9.j jVar, int i10, ga.a aVar) {
        return new d(this.n, jVar, i10, aVar);
    }

    public d(s9.e eVar, i9.j jVar, int i10, ga.a aVar) {
        super(eVar, jVar, i10, aVar);
        this.n = eVar;
    }
}
