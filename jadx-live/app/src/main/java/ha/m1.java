package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n1 f2265j;
    public k k;
    public p1 l;
    public ea.i1 m;
    public Object n;
    public /* synthetic */ Object o;
    public final /* synthetic */ n1 p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2266q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(n1 n1Var, i9.e eVar) {
        super(eVar);
        this.p = n1Var;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.o = obj;
        this.f2266q |= Integer.MIN_VALUE;
        this.p.collect(null, this);
        return j9.a.f2417j;
    }
}
