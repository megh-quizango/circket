package ha;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2281j;
    public int k;
    public final /* synthetic */ t l;
    public t m;
    public k n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, i9.e eVar) {
        super(eVar);
        this.l = tVar;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.f2281j = obj;
        this.k |= Integer.MIN_VALUE;
        return this.l.collect(null, this);
    }
}
