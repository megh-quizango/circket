package o8;

import g8.r;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends AtomicReference implements r, i8.b {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Queue f2757j;

    public h(Queue<Object> queue) {
        this.f2757j = queue;
    }

    @Override // i8.b
    public final void dispose() {
        if (l8.c.a(this)) {
            this.f2757j.offer(k);
        }
    }

    @Override // g8.r
    public final void onComplete() {
        this.f2757j.offer(x8.l.f3995j);
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f2757j.offer(new x8.k(th));
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f2757j.offer(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }
}
