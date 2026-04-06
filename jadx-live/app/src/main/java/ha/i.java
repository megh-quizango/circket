package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f2255j;
    public final s9.c k;
    public final s9.e l;

    public i(j jVar, s9.c cVar, s9.e eVar) {
        this.f2255j = jVar;
        this.k = cVar;
        this.l = eVar;
    }

    @Override // ha.j
    public final Object collect(k kVar, i9.e eVar) {
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0();
        l0Var.f2480j = ia.r.f2352a;
        Object objCollect = this.f2255j.collect(new h(this, l0Var, kVar), eVar);
        return objCollect == j9.a.f2417j ? objCollect : d9.r0.f1833a;
    }
}
