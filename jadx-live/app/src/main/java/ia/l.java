package ia;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends g {
    public final s9.f n;

    public /* synthetic */ l(s9.f fVar, ha.j jVar, i9.j jVar2, int i10, ga.a aVar, int i11, kotlin.jvm.internal.k kVar) {
        this(fVar, jVar, (i11 & 4) != 0 ? i9.k.f2339j : jVar2, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? ga.a.f2184j : aVar);
    }

    @Override // ia.f
    public final f f(i9.j jVar, int i10, ga.a aVar) {
        return new l(this.n, this.m, jVar, i10, aVar);
    }

    @Override // ia.g
    public final Object i(ha.k kVar, i9.e eVar) throws Throwable {
        Object objB = com.bumptech.glide.d.B(new i(this, kVar, null), eVar);
        return objB == j9.a.f2417j ? objB : r0.f1833a;
    }

    public l(s9.f fVar, ha.j jVar, i9.j jVar2, int i10, ga.a aVar) {
        super(jVar, jVar2, i10, aVar);
        this.n = fVar;
    }
}
