package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j2 extends ja.u {
    public final ThreadLocal n;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public j2(i9.j jVar, i9.e<Object> eVar) {
        k2 k2Var = k2.f1951j;
        super(jVar.get(k2Var) == null ? jVar.plus(k2Var) : jVar, eVar);
        this.n = new ThreadLocal();
        if (eVar.getContext().get(i9.f.f2338j) instanceof y) {
            return;
        }
        Object objC = ja.z.c(jVar, null);
        ja.z.a(jVar, objC);
        e0(jVar, objC);
    }

    public final boolean d0() {
        boolean z10 = this.threadLocalIsSet && this.n.get() == null;
        this.n.remove();
        return !z10;
    }

    public final void e0(i9.j jVar, Object obj) {
        this.threadLocalIsSet = true;
        this.n.set(new d9.q(jVar, obj));
    }

    @Override // ja.u, ea.n1
    public final void u(Object obj) {
        if (this.threadLocalIsSet) {
            d9.q qVar = (d9.q) this.n.get();
            if (qVar != null) {
                ja.z.a((i9.j) qVar.f1832j, qVar.k);
            }
            this.n.remove();
        }
        Object objG0 = com.bumptech.glide.d.g0(obj);
        i9.e eVar = this.m;
        i9.j context = eVar.getContext();
        Object objC = ja.z.c(context, null);
        j2 j2VarC = objC != ja.z.f2442a ? x.c(eVar, context, objC) : null;
        try {
            this.m.resumeWith(objG0);
            if (j2VarC == null || j2VarC.d0()) {
                ja.z.a(context, objC);
            }
        } catch (Throwable th) {
            if (j2VarC == null || j2VarC.d0()) {
                ja.z.a(context, objC);
            }
            throw th;
        }
    }
}
