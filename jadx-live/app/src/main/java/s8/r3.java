package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r3 implements g8.e, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3452j;
    public final k8.f k;
    public Object l;
    public volatile boolean m;
    public boolean n;

    public r3(g8.r rVar, k8.c cVar, k8.f fVar, Object obj) {
        this.f3452j = rVar;
        this.k = fVar;
        this.l = obj;
    }

    public final void a(Object obj) {
        try {
            this.k.accept(obj);
        } catch (Throwable th) {
            ea.f0.b0(th);
            com.bumptech.glide.d.d0(th);
        }
    }

    @Override // i8.b
    public final void dispose() {
        this.m = true;
    }
}
