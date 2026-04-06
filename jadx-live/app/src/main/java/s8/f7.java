package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f7 extends h7 {
    public final AtomicInteger n;
    public volatile boolean o;

    public f7(z8.e eVar, g8.p pVar) {
        super(eVar, pVar);
        this.n = new AtomicInteger();
    }

    @Override // s8.h7
    public final void a() {
        this.o = true;
        if (this.n.getAndIncrement() == 0) {
            Object andSet = getAndSet(null);
            if (andSet != null) {
                this.f3349j.onNext(andSet);
            }
            this.f3349j.onComplete();
        }
    }

    @Override // s8.h7
    public final void b() {
        if (this.n.getAndIncrement() == 0) {
            do {
                boolean z10 = this.o;
                Object andSet = getAndSet(null);
                if (andSet != null) {
                    this.f3349j.onNext(andSet);
                }
                if (z10) {
                    this.f3349j.onComplete();
                    return;
                }
            } while (this.n.decrementAndGet() != 0);
        }
    }
}
