package z8;

import ea.f0;
import g8.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f4102j;
    public i8.b k;
    public boolean l;

    public d(r rVar) {
        this.f4102j = rVar;
    }

    @Override // i8.b
    public final void dispose() {
        this.k.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.l) {
            return;
        }
        this.l = true;
        i8.b bVar = this.k;
        r rVar = this.f4102j;
        if (bVar != null) {
            try {
                rVar.onComplete();
                return;
            } catch (Throwable th) {
                f0.b0(th);
                com.bumptech.glide.d.d0(th);
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            rVar.onSubscribe(l8.d.f2561j);
            try {
                rVar.onError(nullPointerException);
            } catch (Throwable th2) {
                f0.b0(th2);
                com.bumptech.glide.d.d0(new j8.b(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            f0.b0(th3);
            com.bumptech.glide.d.d0(new j8.b(nullPointerException, th3));
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.l) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.l = true;
        i8.b bVar = this.k;
        r rVar = this.f4102j;
        if (bVar != null) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                rVar.onError(th);
                return;
            } catch (Throwable th2) {
                f0.b0(th2);
                com.bumptech.glide.d.d0(new j8.b(th, th2));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            rVar.onSubscribe(l8.d.f2561j);
            try {
                rVar.onError(new j8.b(th, nullPointerException));
            } catch (Throwable th3) {
                f0.b0(th3);
                com.bumptech.glide.d.d0(new j8.b(th, nullPointerException, th3));
            }
        } catch (Throwable th4) {
            f0.b0(th4);
            com.bumptech.glide.d.d0(new j8.b(th, nullPointerException, th4));
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.l) {
            return;
        }
        i8.b bVar = this.k;
        r rVar = this.f4102j;
        if (bVar == null) {
            this.l = true;
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                rVar.onSubscribe(l8.d.f2561j);
                try {
                    rVar.onError(nullPointerException);
                    return;
                } catch (Throwable th) {
                    f0.b0(th);
                    com.bumptech.glide.d.d0(new j8.b(nullPointerException, th));
                    return;
                }
            } catch (Throwable th2) {
                f0.b0(th2);
                com.bumptech.glide.d.d0(new j8.b(nullPointerException, th2));
                return;
            }
        }
        if (obj == null) {
            NullPointerException nullPointerException2 = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.k.dispose();
                onError(nullPointerException2);
                return;
            } catch (Throwable th3) {
                f0.b0(th3);
                onError(new j8.b(nullPointerException2, th3));
                return;
            }
        }
        try {
            rVar.onNext(obj);
        } catch (Throwable th4) {
            f0.b0(th4);
            try {
                this.k.dispose();
                onError(th4);
            } catch (Throwable th5) {
                f0.b0(th5);
                onError(new j8.b(th4, th5));
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.k, bVar)) {
            this.k = bVar;
            try {
                this.f4102j.onSubscribe(this);
            } catch (Throwable th) {
                f0.b0(th);
                this.l = true;
                try {
                    bVar.dispose();
                    com.bumptech.glide.d.d0(th);
                } catch (Throwable th2) {
                    f0.b0(th2);
                    com.bumptech.glide.d.d0(new j8.b(th, th2));
                }
            }
        }
    }
}
