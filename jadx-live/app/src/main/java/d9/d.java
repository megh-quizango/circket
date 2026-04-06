package d9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends c implements i9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s9.f f1818j;
    public Object k;
    public i9.e l;
    public Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(s9.f block, Object obj) {
        super(null);
        kotlin.jvm.internal.s.g(block, "block");
        this.f1818j = block;
        this.k = obj;
        this.l = this;
        this.m = b.f1815a;
    }

    @Override // d9.c
    public final void a(va.b0 b0Var) {
        this.l = b0Var;
        this.k = r0.f1833a;
        j9.a aVar = j9.a.f2417j;
    }

    @Override // i9.e
    public final i9.j getContext() {
        return i9.k.f2339j;
    }

    @Override // i9.e
    public final void resumeWith(Object obj) {
        this.l = null;
        this.m = obj;
    }
}
