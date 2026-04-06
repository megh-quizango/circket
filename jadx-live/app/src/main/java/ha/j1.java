package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends k9.j implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f2259j;

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        j1 j1Var = new j1(2, eVar);
        j1Var.f2259j = obj;
        return j1Var;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j1) create((c1) obj, (i9.e) obj2)).invokeSuspend(d9.r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        com.bumptech.glide.d.p0(obj);
        return Boolean.valueOf(((c1) this.f2259j) != c1.f2244j);
    }
}
