package ea;

import ea.w0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends w0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final g0 f1942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final long f1943r;

    static {
        Long l;
        g0 g0Var = new g0();
        f1942q = g0Var;
        g0Var.k(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f1943r = timeUnit.toNanos(l.longValue());
    }

    @Override // ea.w0, ea.k0
    public final r0 f(long j10, g2 g2Var, i9.j jVar) {
        ja.x xVar = y0.f1972a;
        long j11 = j10 > 0 ? j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10 : 0L;
        if (j11 >= 4611686018427387903L) {
            return u1.f1968j;
        }
        long jNanoTime = System.nanoTime();
        w0.b bVar = new w0.b(j11 + jNanoTime, g2Var);
        t(jNanoTime, bVar);
        return bVar;
    }

    @Override // ea.x0
    public final Thread n() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f1942q.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // ea.x0
    public final void o(long j10, w0.c cVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // ea.w0
    public final void p(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.p(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zS;
        d2.f1935a.set(this);
        try {
            synchronized (this) {
                int i10 = debugStatus;
                if (i10 == 2 || i10 == 3) {
                    if (zS) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j10 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jL = l();
                    if (jL == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j10 == Long.MAX_VALUE) {
                            j10 = f1943r + jNanoTime;
                        }
                        long j11 = j10 - jNanoTime;
                        if (j11 <= 0) {
                            _thread = null;
                            u();
                            if (s()) {
                                return;
                            }
                            n();
                            return;
                        }
                        if (jL > j11) {
                            jL = j11;
                        }
                    } else {
                        j10 = Long.MAX_VALUE;
                    }
                    if (jL > 0) {
                        int i11 = debugStatus;
                        if (i11 == 2 || i11 == 3) {
                            _thread = null;
                            u();
                            if (s()) {
                                return;
                            }
                            n();
                            return;
                        }
                        LockSupport.parkNanos(this, jL);
                    }
                }
            }
        } finally {
            _thread = null;
            u();
            if (!s()) {
                n();
            }
        }
    }

    @Override // ea.w0, ea.v0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // ea.y
    public final String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void u() {
        int i10 = debugStatus;
        if (i10 == 2 || i10 == 3) {
            debugStatus = 3;
            w0.n.set(this, null);
            w0.o.set(this, null);
            notifyAll();
        }
    }
}
