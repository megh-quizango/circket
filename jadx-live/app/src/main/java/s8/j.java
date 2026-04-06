package s8;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends z8.c {
    public final ArrayBlockingQueue k = new ArrayBlockingQueue(1);
    public final AtomicInteger l = new AtomicInteger();

    @Override // g8.r
    public final void onComplete() {
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        com.bumptech.glide.d.d0(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        Object obj2;
        Object obj3;
        g8.k kVar = (g8.k) obj;
        if (this.l.getAndSet(0) != 1 && (obj3 = kVar.f2178a) != null && !(obj3 instanceof x8.k)) {
            return;
        }
        while (true) {
            ArrayBlockingQueue arrayBlockingQueue = this.k;
            if (arrayBlockingQueue.offer(kVar)) {
                return;
            }
            g8.k kVar2 = (g8.k) arrayBlockingQueue.poll();
            if (kVar2 != null && ((obj2 = kVar2.f2178a) == null || (obj2 instanceof x8.k))) {
                kVar = kVar2;
            }
        }
    }
}
