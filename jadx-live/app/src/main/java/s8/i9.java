package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i9 extends AtomicReference implements i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3357j;

    public i9(g8.r rVar) {
        this.f3357j = rVar;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == l8.c.f2560j) {
            return;
        }
        g8.r rVar = this.f3357j;
        rVar.onNext(0L);
        lazySet(l8.d.f2561j);
        rVar.onComplete();
    }
}
