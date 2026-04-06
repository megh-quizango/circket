package b1;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f819a;
    public final e b;
    public volatile d c;
    public volatile d d;
    public int e = 3;
    public int f = 3;

    public b(Object obj, @Nullable e eVar) {
        this.f819a = obj;
        this.b = eVar;
    }

    @Override // b1.e, b1.d
    public final boolean a() {
        boolean z10;
        synchronized (this.f819a) {
            try {
                z10 = this.c.a() || this.d.a();
            } finally {
            }
        }
        return z10;
    }

    @Override // b1.e
    public final void b(d dVar) {
        synchronized (this.f819a) {
            try {
                if (dVar.equals(this.c)) {
                    this.e = 4;
                } else if (dVar.equals(this.d)) {
                    this.f = 4;
                }
                e eVar = this.b;
                if (eVar != null) {
                    eVar.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // b1.d
    public final boolean c(d dVar) {
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            if (this.c.c(bVar.c) && this.d.c(bVar.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // b1.d
    public final void clear() {
        synchronized (this.f819a) {
            try {
                this.e = 3;
                this.c.clear();
                if (this.f != 3) {
                    this.f = 3;
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // b1.e
    public final void d(d dVar) {
        synchronized (this.f819a) {
            try {
                if (dVar.equals(this.d)) {
                    this.f = 5;
                    e eVar = this.b;
                    if (eVar != null) {
                        eVar.d(this);
                    }
                    return;
                }
                this.e = 5;
                if (this.f != 1) {
                    this.f = 1;
                    this.d.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // b1.d
    public final boolean e() {
        boolean z10;
        synchronized (this.f819a) {
            try {
                z10 = this.e == 3 && this.f == 3;
            } finally {
            }
        }
        return z10;
    }

    @Override // b1.e
    public final boolean f(d dVar) {
        boolean z10;
        int i10;
        synchronized (this.f819a) {
            e eVar = this.b;
            z10 = false;
            if (eVar == null || eVar.f(this)) {
                if (this.e != 5 ? dVar.equals(this.c) : dVar.equals(this.d) && ((i10 = this.f) == 4 || i10 == 5)) {
                    z10 = true;
                }
            }
        }
        return z10;
    }

    @Override // b1.e
    public final boolean g(d dVar) {
        boolean z10;
        synchronized (this.f819a) {
            e eVar = this.b;
            z10 = eVar == null || eVar.g(this);
        }
        return z10;
    }

    @Override // b1.e
    public final e getRoot() {
        e root;
        synchronized (this.f819a) {
            try {
                e eVar = this.b;
                root = eVar != null ? eVar.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // b1.e
    public final boolean h(d dVar) {
        boolean z10;
        synchronized (this.f819a) {
            e eVar = this.b;
            z10 = (eVar == null || eVar.h(this)) && dVar.equals(this.c);
        }
        return z10;
    }

    @Override // b1.d
    public final void i() {
        synchronized (this.f819a) {
            try {
                if (this.e != 1) {
                    this.e = 1;
                    this.c.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // b1.d
    public final boolean isComplete() {
        boolean z10;
        synchronized (this.f819a) {
            try {
                z10 = this.e == 4 || this.f == 4;
            } finally {
            }
        }
        return z10;
    }

    @Override // b1.d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f819a) {
            try {
                z10 = true;
                if (this.e != 1 && this.f != 1) {
                    z10 = false;
                }
            } finally {
            }
        }
        return z10;
    }

    @Override // b1.d
    public final void pause() {
        synchronized (this.f819a) {
            try {
                if (this.e == 1) {
                    this.e = 2;
                    this.c.pause();
                }
                if (this.f == 1) {
                    this.f = 2;
                    this.d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
