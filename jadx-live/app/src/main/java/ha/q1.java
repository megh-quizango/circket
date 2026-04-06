package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r1 f2277j;
    public ia.s k;
    public /* synthetic */ Object l;
    public final /* synthetic */ r1 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var, k9.c cVar) {
        super(cVar);
        this.m = r1Var;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.b(this);
    }
}
