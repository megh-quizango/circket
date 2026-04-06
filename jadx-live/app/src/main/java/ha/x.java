package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f2290j;
    public final /* synthetic */ int k;

    public x(j jVar, int i10) {
        this.f2290j = jVar;
        this.k = i10;
    }

    @Override // ha.j
    public final Object collect(k kVar, i9.e eVar) {
        Object objCollect = this.f2290j.collect(new z(new kotlin.jvm.internal.j0(), this.k, kVar), eVar);
        return objCollect == j9.a.f2417j ? objCollect : d9.r0.f1833a;
    }
}
