package y0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4015j;
    public final /* synthetic */ t k;

    public s(t tVar, boolean z10) {
        this.k = tVar;
        this.f4015j = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f1.q.a();
        h0.c cVar = this.k.f4016a;
        boolean z10 = cVar.f2212a;
        boolean z11 = this.f4015j;
        cVar.f2212a = z11;
        if (z10 != z11) {
            ((r) cVar.b).a(z11);
        }
    }
}
