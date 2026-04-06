package va;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d9.c f3912j;
    public c0 k;
    public LinkedHashMap l;
    public String m;
    public /* synthetic */ Object n;
    public final /* synthetic */ c0 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, k9.a aVar) {
        super(aVar);
        this.o = c0Var;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return c0.a(this.o, null, this);
    }
}
