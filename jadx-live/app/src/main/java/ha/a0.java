package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f2238j;
    public final /* synthetic */ s9.e k;

    public a0(j jVar, s9.e eVar) {
        this.f2238j = jVar;
        this.k = eVar;
    }

    @Override // ha.j
    public final Object collect(k kVar, i9.e eVar) {
        Object objCollect = this.f2238j.collect(new h(new kotlin.jvm.internal.h0(), kVar, this.k), eVar);
        return objCollect == j9.a.f2417j ? objCollect : d9.r0.f1833a;
    }
}
