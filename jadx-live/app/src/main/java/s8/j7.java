package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j7 extends AtomicInteger implements n8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3364j;
    public final Object k;

    public j7(g8.r rVar, Object obj) {
        this.f3364j = rVar;
        this.k = obj;
    }

    @Override // n8.c
    public final int b(int i10) {
        lazySet(1);
        return 1;
    }

    @Override // n8.f
    public final void clear() {
        lazySet(3);
    }

    @Override // i8.b
    public final void dispose() {
        set(3);
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return get() != 1;
    }

    @Override // n8.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // n8.f
    public final Object poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            Object obj = this.k;
            g8.r rVar = this.f3364j;
            rVar.onNext(obj);
            if (get() == 2) {
                lazySet(3);
                rVar.onComplete();
            }
        }
    }
}
