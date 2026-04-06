package ha;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2269j;
    public int k;
    public final /* synthetic */ p l;
    public Object m;
    public k n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, i9.e eVar) {
        super(eVar);
        this.l = pVar;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.f2269j = obj;
        this.k |= Integer.MIN_VALUE;
        return this.l.collect(null, this);
    }
}
