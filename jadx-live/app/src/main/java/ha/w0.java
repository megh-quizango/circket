package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 implements l1, j, ia.o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ l1 f2289j;

    public w0(l1 l1Var, ea.i1 i1Var) {
        this.f2289j = l1Var;
    }

    @Override // ia.o
    public final j b(i9.j jVar, int i10, ga.a aVar) {
        ja.x xVar = o1.f2271a;
        if (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != ga.a.k) {
            ja.x xVar2 = a1.f2239a;
            if ((i10 != 0 && i10 != -3) || aVar != ga.a.f2184j) {
                return new ia.h(this, jVar, i10, aVar);
            }
        }
        return this;
    }

    @Override // ha.j
    public final Object collect(k kVar, i9.e eVar) {
        return this.f2289j.collect(kVar, eVar);
    }

    @Override // ha.l1
    public final Object getValue() {
        return this.f2289j.getValue();
    }
}
