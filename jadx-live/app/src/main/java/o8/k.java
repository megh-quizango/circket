package o8;

import ea.f0;
import g8.r;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends AtomicReference implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k8.o f2760j;
    public final k8.f k;
    public final k8.a l;
    public boolean m;

    public k(k8.o oVar, k8.f fVar, k8.a aVar) {
        this.f2760j = oVar;
        this.k = fVar;
        this.l = aVar;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.m) {
            return;
        }
        this.m = true;
        try {
            this.l.run();
        } catch (Throwable th) {
            f0.b0(th);
            com.bumptech.glide.d.d0(th);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.m) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.m = true;
        try {
            this.k.accept(th);
        } catch (Throwable th2) {
            f0.b0(th2);
            com.bumptech.glide.d.d0(new j8.b(th, th2));
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.m) {
            return;
        }
        try {
            if (this.f2760j.test(obj)) {
                return;
            }
            l8.c.a(this);
            onComplete();
        } catch (Throwable th) {
            f0.b0(th);
            l8.c.a(this);
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }
}
