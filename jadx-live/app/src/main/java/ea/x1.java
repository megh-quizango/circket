package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x1 extends m1 {
    public final k n;

    public x1(k kVar) {
        this.n = kVar;
    }

    @Override // ea.m1
    public final boolean i() {
        return false;
    }

    @Override // ea.m1
    public final void j(Throwable th) {
        Object obj = n1.f1955j.get(h());
        boolean z10 = obj instanceof v;
        k kVar = this.n;
        if (z10) {
            int i10 = d9.u.f1836j;
            kVar.resumeWith(com.bumptech.glide.d.D(((v) obj).f1969a));
        } else {
            int i11 = d9.u.f1836j;
            kVar.resumeWith(p1.a(obj));
        }
    }
}
