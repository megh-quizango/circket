package ha;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2279j;
    public int k;
    public final /* synthetic */ s0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var, i9.e eVar) {
        super(eVar);
        this.l = s0Var;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.f2279j = obj;
        this.k |= Integer.MIN_VALUE;
        return this.l.emit(null, this);
    }
}
