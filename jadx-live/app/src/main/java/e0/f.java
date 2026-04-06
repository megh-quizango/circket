package e0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f implements ThreadFactory {
    public static final AtomicInteger m = new AtomicInteger(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThreadGroup f1856j;
    public final AtomicInteger k = new AtomicInteger(1);
    public final String l;

    public f() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f1856j = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.l = "lottie-" + m.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f1856j, runnable, this.l + this.k.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
