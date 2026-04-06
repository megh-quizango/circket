package o8;

import ea.f0;
import g8.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f2759j;
    public final k8.f k;
    public final k8.a l;
    public i8.b m;

    public j(r rVar, k8.f fVar, k8.a aVar) {
        this.f2759j = rVar;
        this.k = fVar;
        this.l = aVar;
    }

    @Override // i8.b
    public final void dispose() {
        i8.b bVar = this.m;
        l8.c cVar = l8.c.f2560j;
        if (bVar != cVar) {
            this.m = cVar;
            try {
                this.l.run();
            } catch (Throwable th) {
                f0.b0(th);
                com.bumptech.glide.d.d0(th);
            }
            bVar.dispose();
        }
    }

    @Override // g8.r
    public final void onComplete() {
        i8.b bVar = this.m;
        l8.c cVar = l8.c.f2560j;
        if (bVar != cVar) {
            this.m = cVar;
            this.f2759j.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        i8.b bVar = this.m;
        l8.c cVar = l8.c.f2560j;
        if (bVar == cVar) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.m = cVar;
            this.f2759j.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f2759j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        r rVar = this.f2759j;
        try {
            this.k.accept(bVar);
            if (l8.c.f(this.m, bVar)) {
                this.m = bVar;
                rVar.onSubscribe(this);
            }
        } catch (Throwable th) {
            f0.b0(th);
            bVar.dispose();
            this.m = l8.c.f2560j;
            l8.d.c(th, rVar);
        }
    }
}
