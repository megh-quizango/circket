package x8;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends CountDownLatch implements k8.f, k8.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Throwable f3988j;

    public d() {
        super(1);
    }

    @Override // k8.f
    public final void accept(Object obj) {
        this.f3988j = (Throwable) obj;
        countDown();
    }

    @Override // k8.a
    public final void run() {
        countDown();
    }
}
