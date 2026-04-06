package p8;

import ea.f0;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends AtomicLong implements g8.g, za.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.g f2891j;
    public final k8.f k;
    public za.b l;
    public boolean m;

    public f(g8.g gVar, k8.f fVar) {
        this.f2891j = gVar;
        this.k = fVar;
    }

    @Override // g8.g
    public final void a(za.b bVar) {
        if (w8.b.b(this.l, bVar)) {
            this.l = bVar;
            this.f2891j.a(this);
            bVar.request(Long.MAX_VALUE);
        }
    }

    @Override // za.b
    public final void cancel() {
        this.l.cancel();
    }

    @Override // g8.g
    public final void onComplete() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.f2891j.onComplete();
    }

    @Override // g8.g
    public final void onError(Throwable th) {
        if (this.m) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.m = true;
            this.f2891j.onError(th);
        }
    }

    @Override // g8.g
    public final void onNext(Object obj) {
        if (this.m) {
            return;
        }
        if (get() != 0) {
            this.f2891j.onNext(obj);
            p9.a.E(this, 1L);
            return;
        }
        try {
            this.k.accept(obj);
        } catch (Throwable th) {
            f0.b0(th);
            cancel();
            onError(th);
        }
    }

    @Override // za.b
    public final void request(long j10) {
        if (w8.b.a(j10)) {
            p9.a.g(this, j10);
        }
    }
}
