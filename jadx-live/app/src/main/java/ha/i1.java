package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends k9.j implements s9.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2257j;
    public /* synthetic */ k k;
    public /* synthetic */ int l;
    public final /* synthetic */ k1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(k1 k1Var, i9.e eVar) {
        super(3, eVar);
        this.m = k1Var;
    }

    @Override // s9.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        i1 i1Var = new i1(this.m, (i9.e) obj3);
        i1Var.k = (k) obj;
        i1Var.l = iIntValue;
        return i1Var.invokeSuspend(d9.r0.f1833a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r12.emit(r0, r11) == r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        if (r0.emit(r12, r11) != r3) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078 A[PHI: r0
  0x0078: PHI (r0v6 ha.k) = (r0v4 ha.k), (r0v5 ha.k), (r0v9 ha.k) binds: [B:26:0x005e, B:31:0x0075, B:12:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // k9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            ha.k1 r0 = r11.m
            long r1 = r0.c
            j9.a r3 = j9.a.f2417j
            int r4 = r11.f2257j
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            if (r4 == 0) goto L38
            if (r4 == r9) goto L34
            if (r4 == r8) goto L2e
            if (r4 == r7) goto L28
            if (r4 == r6) goto L22
            if (r4 != r5) goto L1a
            goto L34
        L1a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L22:
            ha.k r0 = r11.k
            com.bumptech.glide.d.p0(r12)
            goto L78
        L28:
            ha.k r0 = r11.k
            com.bumptech.glide.d.p0(r12)
            goto L6d
        L2e:
            ha.k r0 = r11.k
            com.bumptech.glide.d.p0(r12)
            goto L5a
        L34:
            com.bumptech.glide.d.p0(r12)
            goto L86
        L38:
            com.bumptech.glide.d.p0(r12)
            ha.k r12 = r11.k
            int r4 = r11.l
            if (r4 <= 0) goto L4c
            ha.c1 r0 = ha.c1.f2244j
            r11.f2257j = r9
            java.lang.Object r12 = r12.emit(r0, r11)
            if (r12 != r3) goto L86
            goto L85
        L4c:
            long r9 = r0.b
            r11.k = r12
            r11.f2257j = r8
            java.lang.Object r0 = ea.f0.o(r9, r11)
            if (r0 != r3) goto L59
            goto L85
        L59:
            r0 = r12
        L5a:
            r8 = 0
            int r12 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r12 <= 0) goto L78
            ha.c1 r12 = ha.c1.k
            r11.k = r0
            r11.f2257j = r7
            java.lang.Object r12 = r0.emit(r12, r11)
            if (r12 != r3) goto L6d
            goto L85
        L6d:
            r11.k = r0
            r11.f2257j = r6
            java.lang.Object r12 = ea.f0.o(r1, r11)
            if (r12 != r3) goto L78
            goto L85
        L78:
            ha.c1 r12 = ha.c1.l
            r1 = 0
            r11.k = r1
            r11.f2257j = r5
            java.lang.Object r12 = r0.emit(r12, r11)
            if (r12 != r3) goto L86
        L85:
            return r3
        L86:
            d9.r0 r12 = d9.r0.f1833a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.i1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
