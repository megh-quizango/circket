package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i4 extends AtomicReference implements i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3354j;
    public long k;

    public i4(g8.r rVar) {
        this.f3354j = rVar;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() != l8.c.f2560j) {
            long j10 = this.k;
            this.k = 1 + j10;
            this.f3354j.onNext(Long.valueOf(j10));
        }
    }
}
