package ha;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2275j;
    public int k;
    public final /* synthetic */ r l;
    public r m;
    public k n;
    public ia.s o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, i9.e eVar) {
        super(eVar);
        this.l = rVar;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.f2275j = obj;
        this.k |= Integer.MIN_VALUE;
        return this.l.collect(null, this);
    }
}
