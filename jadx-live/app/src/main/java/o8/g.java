package o8;

import g8.x;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends CountDownLatch implements x, g8.c, g8.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f2756j;
    public Throwable k;
    public i8.b l;
    public volatile boolean m;

    public g() {
        super(1);
    }

    public final Object a() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e) {
                this.m = true;
                i8.b bVar = this.l;
                if (bVar != null) {
                    bVar.dispose();
                }
                throw x8.h.d(e);
            }
        }
        Throwable th = this.k;
        if (th == null) {
            return this.f2756j;
        }
        throw x8.h.d(th);
    }

    @Override // g8.c, g8.i
    public final void onComplete() {
        countDown();
    }

    @Override // g8.x
    public final void onError(Throwable th) {
        this.k = th;
        countDown();
    }

    @Override // g8.x
    public final void onSubscribe(i8.b bVar) {
        this.l = bVar;
        if (this.m) {
            bVar.dispose();
        }
    }

    @Override // g8.x
    public final void onSuccess(Object obj) {
        this.f2756j = obj;
        countDown();
    }
}
