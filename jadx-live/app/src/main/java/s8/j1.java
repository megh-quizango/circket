package s8;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends z8.c {
    public final k1 k;
    public final long l;
    public final Object m;
    public boolean n;
    public final AtomicBoolean o = new AtomicBoolean();

    public j1(k1 k1Var, long j10, Object obj) {
        this.k = k1Var;
        this.l = j10;
        this.m = obj;
    }

    public final void a() {
        if (this.o.compareAndSet(false, true)) {
            k1 k1Var = this.k;
            long j10 = this.l;
            Object obj = this.m;
            if (j10 == k1Var.n) {
                k1Var.f3374j.onNext(obj);
            }
        }
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.n) {
            return;
        }
        this.n = true;
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.n) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.n = true;
            this.k.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.n) {
            return;
        }
        this.n = true;
        dispose();
        a();
    }
}
