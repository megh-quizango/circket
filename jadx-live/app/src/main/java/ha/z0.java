package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y0 f2300j;
    public k k;
    public b1 l;
    public ea.i1 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ y0 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(y0 y0Var, i9.e eVar) {
        super(eVar);
        this.o = y0Var;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        y0.k(this.o, null, this);
        return j9.a.f2417j;
    }
}
