package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends AtomicReference implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p f3438j;
    public final int k;
    public final g8.r l;
    public boolean m;

    public q(p pVar, int i10, g8.r rVar) {
        this.f3438j = pVar;
        this.k = i10;
        this.l = rVar;
    }

    @Override // g8.r
    public final void onComplete() {
        boolean z10 = this.m;
        g8.r rVar = this.l;
        if (z10) {
            rVar.onComplete();
        } else if (this.f3438j.a(this.k)) {
            this.m = true;
            rVar.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        boolean z10 = this.m;
        g8.r rVar = this.l;
        if (z10) {
            rVar.onError(th);
        } else if (!this.f3438j.a(this.k)) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.m = true;
            rVar.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        boolean z10 = this.m;
        g8.r rVar = this.l;
        if (z10) {
            rVar.onNext(obj);
        } else if (!this.f3438j.a(this.k)) {
            ((i8.b) get()).dispose();
        } else {
            this.m = true;
            rVar.onNext(obj);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }
}
