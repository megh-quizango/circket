package ga;

import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends i implements w {
    public v(i9.j jVar, h hVar) {
        super(jVar, hVar, true, true);
    }

    @Override // ea.a
    public final void a0(Throwable th, boolean z10) {
        if (this.m.n(th) || z10) {
            return;
        }
        f0.F(this.l, th);
    }

    @Override // ea.a
    public final void b0(Object obj) {
        this.m.n(null);
    }
}
