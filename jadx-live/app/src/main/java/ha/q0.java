package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends k9.j implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2276j = 0;
    public int k;
    public final /* synthetic */ j l;
    public final /* synthetic */ n1 m;
    public final /* synthetic */ Float n;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(j jVar, n1 n1Var, Float f, i9.e eVar) {
        super(2, eVar);
        this.l = jVar;
        this.m = n1Var;
        this.n = f;
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        switch (this.f2276j) {
            case 0:
                q0 q0Var = new q0(this.l, this.m, this.n, eVar);
                q0Var.o = obj;
                return q0Var;
            default:
                return new q0((k1) this.o, this.l, this.m, this.n, eVar);
        }
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2276j) {
            case 0:
                return ((q0) create((c1) obj, (i9.e) obj2)).invokeSuspend(d9.r0.f1833a);
            default:
                return ((q0) create((ea.c0) obj, (i9.e) obj2)).invokeSuspend(d9.r0.f1833a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    @Override // k9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ha.q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(k1 k1Var, j jVar, n1 n1Var, Float f, i9.e eVar) {
        super(2, eVar);
        this.o = k1Var;
        this.l = jVar;
        this.m = n1Var;
        this.n = f;
    }
}
