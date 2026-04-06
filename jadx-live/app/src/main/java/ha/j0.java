package ha;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k0 f2258j;
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ k0 m;
    public Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, i9.e eVar) {
        super(eVar);
        this.m = k0Var;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.emit(null, this);
    }
}
