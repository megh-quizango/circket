package p8;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends AtomicLong implements g8.g, za.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.g f2892j;
    public za.b k;
    public boolean l;

    public h(g8.g gVar) {
        this.f2892j = gVar;
    }

    @Override // g8.g
    public final void a(za.b bVar) {
        if (w8.b.b(this.k, bVar)) {
            this.k = bVar;
            this.f2892j.a(this);
            bVar.request(Long.MAX_VALUE);
        }
    }

    @Override // za.b
    public final void cancel() {
        this.k.cancel();
    }

    @Override // g8.g
    public final void onComplete() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.f2892j.onComplete();
    }

    @Override // g8.g
    public final void onError(Throwable th) {
        if (this.l) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.l = true;
            this.f2892j.onError(th);
        }
    }

    @Override // g8.g
    public final void onNext(Object obj) {
        if (this.l) {
            return;
        }
        if (get() != 0) {
            this.f2892j.onNext(obj);
            p9.a.E(this, 1L);
        } else {
            this.k.cancel();
            onError(new j8.c("could not emit value due to lack of requests"));
        }
    }

    @Override // za.b
    public final void request(long j10) {
        if (w8.b.a(j10)) {
            p9.a.g(this, j10);
        }
    }
}
