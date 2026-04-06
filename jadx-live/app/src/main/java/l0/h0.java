package l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 implements i0, g1.e {
    public static final g1.d n = g1.g.a(20, new b4.c(16));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g1.h f2499j = new g1.h();
    public i0 k;
    public boolean l;
    public boolean m;

    @Override // l0.i0
    public final Class a() {
        return this.k.a();
    }

    @Override // g1.e
    public final g1.h b() {
        return this.f2499j;
    }

    public final synchronized void c() {
        this.f2499j.a();
        if (!this.l) {
            throw new IllegalStateException("Already unlocked");
        }
        this.l = false;
        if (this.m) {
            recycle();
        }
    }

    @Override // l0.i0
    public final Object get() {
        return this.k.get();
    }

    @Override // l0.i0
    public final int getSize() {
        return this.k.getSize();
    }

    @Override // l0.i0
    public final synchronized void recycle() {
        this.f2499j.a();
        this.m = true;
        if (!this.l) {
            this.k.recycle();
            this.k = null;
            n.release(this);
        }
    }
}
