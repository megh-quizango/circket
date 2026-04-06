package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f extends ia.f {
    public final s9.e m;

    public /* synthetic */ f(s9.e eVar, i9.j jVar, int i10, ga.a aVar, int i11, kotlin.jvm.internal.k kVar) {
        this(eVar, (i11 & 2) != 0 ? i9.k.f2339j : jVar, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? ga.a.f2184j : aVar);
    }

    @Override // ia.f
    public Object e(ga.w wVar, i9.e eVar) {
        Object objInvoke = this.m.invoke(wVar, eVar);
        return objInvoke == j9.a.f2417j ? objInvoke : d9.r0.f1833a;
    }

    @Override // ia.f
    public ia.f f(i9.j jVar, int i10, ga.a aVar) {
        return new f(this.m, jVar, i10, aVar);
    }

    @Override // ia.f
    public final String toString() {
        return "block[" + this.m + "] -> " + super.toString();
    }

    public f(s9.e eVar, i9.j jVar, int i10, ga.a aVar) {
        super(jVar, i10, aVar);
        this.m = eVar;
    }
}
