package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends k9.j implements s9.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2252j;
    public /* synthetic */ k k;
    public /* synthetic */ Object l;
    public final /* synthetic */ k9.j m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g0(s9.e eVar, i9.e eVar2) {
        super(3, eVar2);
        this.m = (k9.j) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [k9.j, s9.e] */
    @Override // s9.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        g0 g0Var = new g0(this.m, (i9.e) obj3);
        g0Var.k = (k) obj;
        g0Var.l = obj2;
        return g0Var.invokeSuspend(d9.r0.f1833a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r1.emit(r5, r4) == r0) goto L15;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [k9.j, s9.e] */
    @Override // k9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            j9.a r0 = j9.a.f2417j
            int r1 = r4.f2252j
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            com.bumptech.glide.d.p0(r5)
            goto L3e
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            ha.k r1 = r4.k
            com.bumptech.glide.d.p0(r5)
            goto L32
        L1e:
            com.bumptech.glide.d.p0(r5)
            ha.k r1 = r4.k
            java.lang.Object r5 = r4.l
            r4.k = r1
            r4.f2252j = r3
            k9.j r3 = r4.m
            java.lang.Object r5 = r3.invoke(r5, r4)
            if (r5 != r0) goto L32
            goto L3d
        L32:
            r3 = 0
            r4.k = r3
            r4.f2252j = r2
            java.lang.Object r5 = r1.emit(r5, r4)
            if (r5 != r0) goto L3e
        L3d:
            return r0
        L3e:
            d9.r0 r5 = d9.r0.f1833a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
