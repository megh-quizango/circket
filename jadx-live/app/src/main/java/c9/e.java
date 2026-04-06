package c9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends o8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f969j;

    public e(f fVar) {
        this.f969j = fVar;
    }

    @Override // n8.c
    public final int b(int i10) {
        this.f969j.f973s = true;
        return 2;
    }

    @Override // n8.f
    public final void clear() {
        this.f969j.f970j.clear();
    }

    @Override // i8.b
    public final void dispose() {
        if (this.f969j.n) {
            return;
        }
        this.f969j.n = true;
        this.f969j.d();
        this.f969j.k.lazySet(null);
        if (this.f969j.f972r.getAndIncrement() == 0) {
            this.f969j.k.lazySet(null);
            f fVar = this.f969j;
            if (fVar.f973s) {
                return;
            }
            fVar.f970j.clear();
        }
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return this.f969j.f970j.isEmpty();
    }

    @Override // n8.f
    public final Object poll() {
        return this.f969j.f970j.poll();
    }
}
