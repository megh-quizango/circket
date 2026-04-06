package g0;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements ThreadFactory {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThreadFactory f2045j = Executors.defaultThreadFactory();
    public final AtomicInteger k = new AtomicInteger(1);

    public b0(e eVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f2045j.newThread(runnable);
        threadNewThread.setName("PlayBillingLibrary-" + this.k.getAndIncrement());
        return threadNewThread;
    }
}
