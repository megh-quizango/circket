package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z5 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y8.a f3581j;
    public final int k;
    public final long l;
    public final TimeUnit m;
    public final g8.v n;
    public x5 o;

    public z5(y8.a aVar) {
        this(aVar, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public final void d(x5 x5Var) {
        synchronized (this) {
            try {
                if (this.f3581j instanceof l5) {
                    x5 x5Var2 = this.o;
                    if (x5Var2 != null && x5Var2 == x5Var) {
                        this.o = null;
                        l8.g gVar = x5Var.k;
                        if (gVar != null) {
                            l8.c.a(gVar);
                            x5Var.k = null;
                        }
                    }
                    long j10 = x5Var.l - 1;
                    x5Var.l = j10;
                    if (j10 == 0) {
                        Object obj = this.f3581j;
                        if (obj instanceof i8.b) {
                            ((i8.b) obj).dispose();
                        } else if (obj instanceof l8.f) {
                            ((l8.f) obj).a((i8.b) x5Var.get());
                        }
                    }
                } else {
                    x5 x5Var3 = this.o;
                    if (x5Var3 != null && x5Var3 == x5Var) {
                        l8.g gVar2 = x5Var.k;
                        if (gVar2 != null) {
                            l8.c.a(gVar2);
                            x5Var.k = null;
                        }
                        long j11 = x5Var.l - 1;
                        x5Var.l = j11;
                        if (j11 == 0) {
                            this.o = null;
                            Object obj2 = this.f3581j;
                            if (obj2 instanceof i8.b) {
                                ((i8.b) obj2).dispose();
                            } else if (obj2 instanceof l8.f) {
                                ((l8.f) obj2).a((i8.b) x5Var.get());
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(x5 x5Var) {
        synchronized (this) {
            try {
                if (x5Var.l == 0 && x5Var == this.o) {
                    this.o = null;
                    i8.b bVar = (i8.b) x5Var.get();
                    l8.c.a(x5Var);
                    Object obj = this.f3581j;
                    if (obj instanceof i8.b) {
                        ((i8.b) obj).dispose();
                    } else if (obj instanceof l8.f) {
                        if (bVar == null) {
                            x5Var.n = true;
                        } else {
                            ((l8.f) obj).a(bVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        x5 x5Var;
        boolean z10;
        l8.g gVar;
        synchronized (this) {
            try {
                x5Var = this.o;
                if (x5Var == null) {
                    x5Var = new x5(this);
                    this.o = x5Var;
                }
                long j10 = x5Var.l;
                if (j10 == 0 && (gVar = x5Var.k) != null) {
                    l8.c.a(gVar);
                }
                long j11 = j10 + 1;
                x5Var.l = j11;
                if (x5Var.m || j11 != this.k) {
                    z10 = false;
                } else {
                    z10 = true;
                    x5Var.m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3581j.subscribe(new y5(rVar, this, x5Var));
        if (z10) {
            this.f3581j.d(x5Var);
        }
    }

    public z5(y8.a aVar, int i10, long j10, TimeUnit timeUnit, g8.v vVar) {
        this.f3581j = aVar;
        this.k = i10;
        this.l = j10;
        this.m = timeUnit;
        this.n = vVar;
    }
}
