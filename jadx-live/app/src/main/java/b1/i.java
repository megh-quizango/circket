package b1;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class i implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f833a;
    public final Object b;
    public volatile h c;
    public volatile d d;
    public int e = 3;
    public int f = 3;
    public boolean g;

    public i(Object obj, @Nullable e eVar) {
        this.b = obj;
        this.f833a = eVar;
    }

    @Override // b1.e, b1.d
    public final boolean a() {
        boolean z10;
        synchronized (this.b) {
            try {
                z10 = this.d.a() || this.c.a();
            } finally {
            }
        }
        return z10;
    }

    @Override // b1.e
    public final void b(d dVar) {
        synchronized (this.b) {
            try {
                if (dVar.equals(this.d)) {
                    this.f = 4;
                    return;
                }
                this.e = 4;
                e eVar = this.f833a;
                if (eVar != null) {
                    eVar.b(this);
                }
                if (!androidx.compose.ui.graphics.vector.a.a(this.f)) {
                    this.d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // b1.d
    public final boolean c(d dVar) {
        if (!(dVar instanceof i)) {
            return false;
        }
        i iVar = (i) dVar;
        if (this.c == null) {
            if (iVar.c != null) {
                return false;
            }
        } else if (!this.c.c(iVar.c)) {
            return false;
        }
        return this.d == null ? iVar.d == null : this.d.c(iVar.d);
    }

    @Override // b1.d
    public final void clear() {
        synchronized (this.b) {
            this.g = false;
            this.e = 3;
            this.f = 3;
            this.d.clear();
            this.c.clear();
        }
    }

    @Override // b1.e
    public final void d(d dVar) {
        synchronized (this.b) {
            try {
                if (!dVar.equals(this.c)) {
                    this.f = 5;
                    return;
                }
                this.e = 5;
                e eVar = this.f833a;
                if (eVar != null) {
                    eVar.d(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // b1.d
    public final boolean e() {
        boolean z10;
        synchronized (this.b) {
            z10 = this.e == 3;
        }
        return z10;
    }

    @Override // b1.e
    public final boolean f(d dVar) {
        boolean z10;
        synchronized (this.b) {
            try {
                e eVar = this.f833a;
                z10 = (eVar == null || eVar.f(this)) && dVar.equals(this.c) && !a();
            } finally {
            }
        }
        return z10;
    }

    @Override // b1.e
    public final boolean g(d dVar) {
        boolean z10;
        synchronized (this.b) {
            try {
                e eVar = this.f833a;
                z10 = (eVar == null || eVar.g(this)) && (dVar.equals(this.c) || this.e != 4);
            } finally {
            }
        }
        return z10;
    }

    @Override // b1.e
    public final e getRoot() {
        e root;
        synchronized (this.b) {
            try {
                e eVar = this.f833a;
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
        synchronized (this.b) {
            try {
                e eVar = this.f833a;
                z10 = (eVar == null || eVar.h(this)) && dVar.equals(this.c) && this.e != 2;
            } finally {
            }
        }
        return z10;
    }

    @Override // b1.d
    public final void i() {
        synchronized (this.b) {
            try {
                this.g = true;
                try {
                    if (this.e != 4 && this.f != 1) {
                        this.f = 1;
                        this.d.i();
                    }
                    if (this.g && this.e != 1) {
                        this.e = 1;
                        this.c.i();
                    }
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // b1.d
    public final boolean isComplete() {
        boolean z10;
        synchronized (this.b) {
            z10 = this.e == 4;
        }
        return z10;
    }

    @Override // b1.d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.b) {
            z10 = true;
            if (this.e != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // b1.d
    public final void pause() {
        synchronized (this.b) {
            try {
                if (!androidx.compose.ui.graphics.vector.a.a(this.f)) {
                    this.f = 2;
                    this.d.pause();
                }
                if (!androidx.compose.ui.graphics.vector.a.a(this.e)) {
                    this.e = 2;
                    this.c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
