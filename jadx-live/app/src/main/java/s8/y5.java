package s8;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y5 extends AtomicBoolean implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3571j;
    public final z5 k;
    public final x5 l;
    public i8.b m;

    public y5(g8.r rVar, z5 z5Var, x5 x5Var) {
        this.f3571j = rVar;
        this.k = z5Var;
        this.l = x5Var;
    }

    @Override // i8.b
    public final void dispose() {
        this.m.dispose();
        if (compareAndSet(false, true)) {
            z5 z5Var = this.k;
            x5 x5Var = this.l;
            synchronized (z5Var) {
                try {
                    x5 x5Var2 = z5Var.o;
                    if (x5Var2 != null && x5Var2 == x5Var) {
                        long j10 = x5Var.l - 1;
                        x5Var.l = j10;
                        if (j10 == 0 && x5Var.m) {
                            if (z5Var.l == 0) {
                                z5Var.e(x5Var);
                                return;
                            }
                            l8.g gVar = new l8.g();
                            x5Var.k = gVar;
                            l8.c.c(gVar, z5Var.n.d(x5Var, z5Var.l, z5Var.m));
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // g8.r
    public final void onComplete() {
        if (compareAndSet(false, true)) {
            this.k.d(this.l);
            this.f3571j.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (!compareAndSet(false, true)) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.k.d(this.l);
            this.f3571j.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3571j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.m, bVar)) {
            this.m = bVar;
            this.f3571j.onSubscribe(this);
        }
    }
}
