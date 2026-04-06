package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends k9.i implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ja.j f1960j;
    public p k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ n1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(i9.e eVar, n1 n1Var) {
        super(2, eVar);
        this.n = n1Var;
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        o1 o1Var = new o1(eVar, this.n);
        o1Var.m = obj;
        return o1Var;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        return ((o1) create((aa.j) obj, (i9.e) obj2)).invokeSuspend(d9.r0.f1833a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0069 -> B:25:0x007d). Please report as a decompilation issue!!! */
    @Override // k9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            j9.a r0 = j9.a.f2417j
            int r1 = r5.l
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            ea.p r1 = r5.k
            ja.j r3 = r5.f1960j
            java.lang.Object r4 = r5.m
            aa.j r4 = (aa.j) r4
            com.bumptech.glide.d.p0(r6)
            goto L7d
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L20:
            com.bumptech.glide.d.p0(r6)
            goto L82
        L24:
            com.bumptech.glide.d.p0(r6)
            java.lang.Object r6 = r5.m
            aa.j r6 = (aa.j) r6
            ea.n1 r1 = r5.n
            r1.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = ea.n1.f1955j
            java.lang.Object r1 = r4.get(r1)
            boolean r4 = r1 instanceof ea.p
            if (r4 == 0) goto L44
            ea.p r1 = (ea.p) r1
            ea.q r1 = r1.n
            r5.l = r3
            r6.a(r5, r1)
            return r0
        L44:
            boolean r3 = r1 instanceof ea.d1
            if (r3 == 0) goto L82
            ea.d1 r1 = (ea.d1) r1
            ea.s1 r1 = r1.b()
            if (r1 == 0) goto L82
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = ja.l.f2431j
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.s.e(r3, r4)
            ja.l r3 = (ja.l) r3
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
        L61:
            boolean r6 = r1.equals(r3)
            if (r6 != 0) goto L82
            boolean r6 = r1 instanceof ea.p
            if (r6 == 0) goto L7d
            ea.p r1 = (ea.p) r1
            ea.q r6 = r1.n
            r5.m = r4
            r5.f1960j = r3
            r5.k = r1
            r5.l = r2
            r4.a(r5, r6)
            j9.a r6 = j9.a.f2417j
            return r0
        L7d:
            ja.l r1 = r1.f()
            goto L61
        L82:
            d9.r0 r6 = d9.r0.f1833a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.o1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
