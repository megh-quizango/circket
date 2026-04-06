package ha;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2243j;
    public int k;
    public final /* synthetic */ d0 l;
    public f0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, i9.e eVar) {
        super(eVar);
        this.l = d0Var;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.f2243j = obj;
        this.k |= Integer.MIN_VALUE;
        return this.l.collect(null, this);
    }
}
