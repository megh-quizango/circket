package o8;

import ea.f0;
import g8.r;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends AtomicReference implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k8.f f2763j;
    public final k8.f k;
    public final k8.a l;
    public final k8.f m;

    public o(k8.f fVar, k8.f fVar2, k8.a aVar, k8.f fVar3) {
        this.f2763j = fVar;
        this.k = fVar2;
        this.l = aVar;
        this.m = fVar3;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
    }

    @Override // g8.r
    public final void onComplete() {
        Object obj = get();
        l8.c cVar = l8.c.f2560j;
        if (obj == cVar) {
            return;
        }
        lazySet(cVar);
        try {
            this.l.run();
        } catch (Throwable th) {
            f0.b0(th);
            com.bumptech.glide.d.d0(th);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        Object obj = get();
        l8.c cVar = l8.c.f2560j;
        if (obj == cVar) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        lazySet(cVar);
        try {
            this.k.accept(th);
        } catch (Throwable th2) {
            f0.b0(th2);
            com.bumptech.glide.d.d0(new j8.b(th, th2));
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (get() == l8.c.f2560j) {
            return;
        }
        try {
            this.f2763j.accept(obj);
        } catch (Throwable th) {
            f0.b0(th);
            ((i8.b) get()).dispose();
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.e(this, bVar)) {
            try {
                this.m.accept(this);
            } catch (Throwable th) {
                f0.b0(th);
                bVar.dispose();
                onError(th);
            }
        }
    }
}
