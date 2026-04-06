package s8;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o9 extends AtomicBoolean implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3425j;
    public final Object k;
    public final k8.f l;
    public final boolean m;
    public i8.b n;

    public o9(g8.r rVar, Object obj, k8.f fVar, boolean z10) {
        this.f3425j = rVar;
        this.k = obj;
        this.l = fVar;
        this.m = z10;
    }

    public final void a() {
        if (compareAndSet(false, true)) {
            try {
                this.l.accept(this.k);
            } catch (Throwable th) {
                ea.f0.b0(th);
                com.bumptech.glide.d.d0(th);
            }
        }
    }

    @Override // i8.b
    public final void dispose() {
        a();
        this.n.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        boolean z10 = this.m;
        g8.r rVar = this.f3425j;
        if (!z10) {
            rVar.onComplete();
            this.n.dispose();
            a();
            return;
        }
        if (compareAndSet(false, true)) {
            try {
                this.l.accept(this.k);
            } catch (Throwable th) {
                ea.f0.b0(th);
                rVar.onError(th);
                return;
            }
        }
        this.n.dispose();
        rVar.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        boolean z10 = this.m;
        g8.r rVar = this.f3425j;
        if (!z10) {
            rVar.onError(th);
            this.n.dispose();
            a();
            return;
        }
        if (compareAndSet(false, true)) {
            try {
                this.l.accept(this.k);
            } catch (Throwable th2) {
                ea.f0.b0(th2);
                th = new j8.b(th, th2);
            }
        }
        this.n.dispose();
        rVar.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3425j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.n, bVar)) {
            this.n = bVar;
            this.f3425j.onSubscribe(this);
        }
    }
}
