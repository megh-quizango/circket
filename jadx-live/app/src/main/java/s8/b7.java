package s8;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b7 extends d7 {
    public final AtomicInteger p;

    public b7(z8.e eVar, long j10, TimeUnit timeUnit, g8.v vVar) {
        super(eVar, j10, timeUnit, vVar);
        this.p = new AtomicInteger(1);
    }

    @Override // s8.d7
    public final void a() {
        Object andSet = getAndSet(null);
        z8.e eVar = this.f3287j;
        if (andSet != null) {
            eVar.onNext(andSet);
        }
        if (this.p.decrementAndGet() == 0) {
            eVar.onComplete();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.p;
        if (atomicInteger.incrementAndGet() == 2) {
            Object andSet = getAndSet(null);
            z8.e eVar = this.f3287j;
            if (andSet != null) {
                eVar.onNext(andSet);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                eVar.onComplete();
            }
        }
    }
}
