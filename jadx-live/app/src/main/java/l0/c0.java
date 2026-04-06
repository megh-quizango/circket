package l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements i0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2490j;
    public final boolean k;
    public final i0 l;
    public final b0 m;
    public final j0.g n;
    public int o;
    public boolean p;

    public c0(i0 i0Var, boolean z10, boolean z11, j0.g gVar, b0 b0Var) {
        f1.h.c(i0Var, "Argument must not be null");
        this.l = i0Var;
        this.f2490j = z10;
        this.k = z11;
        this.n = gVar;
        f1.h.c(b0Var, "Argument must not be null");
        this.m = b0Var;
    }

    @Override // l0.i0
    public final Class a() {
        return this.l.a();
    }

    public final synchronized void b() {
        if (this.p) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.o++;
    }

    public final void c() {
        boolean z10;
        synchronized (this) {
            int i10 = this.o;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.o = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            ((u) this.m).e(this.n, this);
        }
    }

    @Override // l0.i0
    public final Object get() {
        return this.l.get();
    }

    @Override // l0.i0
    public final int getSize() {
        return this.l.getSize();
    }

    @Override // l0.i0
    public final synchronized void recycle() {
        if (this.o > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.p) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.p = true;
        if (this.k) {
            this.l.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f2490j + ", listener=" + this.m + ", key=" + this.n + ", acquired=" + this.o + ", isRecycled=" + this.p + ", resource=" + this.l + '}';
    }
}
