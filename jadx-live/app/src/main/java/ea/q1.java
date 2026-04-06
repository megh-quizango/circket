package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends a2 {
    public final i9.e m;

    public q1(i9.j jVar, s9.e eVar) {
        super(jVar, false);
        this.m = j9.f.a(eVar, this, this);
    }

    @Override // ea.n1
    public final void T() {
        try {
            i9.e eVarB = j9.f.b(this.m);
            int i10 = d9.u.f1836j;
            ja.g.a(eVarB, d9.r0.f1833a);
        } catch (Throwable th) {
            int i11 = d9.u.f1836j;
            resumeWith(com.bumptech.glide.d.D(th));
            throw th;
        }
    }
}
