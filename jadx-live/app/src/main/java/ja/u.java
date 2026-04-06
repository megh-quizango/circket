package ja;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class u extends ea.a implements k9.d {
    public final i9.e m;

    public u(i9.j jVar, i9.e<Object> eVar) {
        super(jVar, true, true);
        this.m = eVar;
    }

    @Override // ea.n1
    public final boolean M() {
        return true;
    }

    @Override // k9.d
    public final k9.d getCallerFrame() {
        i9.e eVar = this.m;
        if (eVar instanceof k9.d) {
            return (k9.d) eVar;
        }
        return null;
    }

    @Override // ea.n1
    public void t(Object obj) {
        g.a(j9.f.b(this.m), com.bumptech.glide.d.g0(obj));
    }

    @Override // ea.n1
    public void u(Object obj) {
        this.m.resumeWith(com.bumptech.glide.d.g0(obj));
    }
}
