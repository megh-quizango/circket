package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class na implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ma f3416j;
    public final u8.d k;
    public volatile boolean l;
    public Throwable m;
    public final AtomicReference n = new AtomicReference();

    public na(ma maVar, int i10) {
        this.f3416j = maVar;
        this.k = new u8.d(i10);
    }

    @Override // g8.r
    public final void onComplete() {
        this.l = true;
        this.f3416j.b();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.m = th;
        this.l = true;
        this.f3416j.b();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.k.offer(obj);
        this.f3416j.b();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.n, bVar);
    }
}
