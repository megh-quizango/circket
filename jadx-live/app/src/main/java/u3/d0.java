package u3;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d0 extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m8.c f3771j = new m8.c(1);
    public static final m8.c k = new m8.c(1);

    public abstract void a(Throwable th);

    public abstract void b(Object obj);

    public final void c() {
        m8.c cVar = k;
        m8.c cVar2 = f3771j;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            c0 c0Var = new c0(this);
            c0.a(c0Var, Thread.currentThread());
            if (compareAndSet(runnable, c0Var)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(cVar2)) == cVar) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    public abstract boolean d();

    public abstract Object e();

    public abstract String f();

    public final void g(Thread thread) {
        Runnable runnable = (Runnable) get();
        c0 c0Var = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof c0;
            m8.c cVar = k;
            if (!z11 && runnable != cVar) {
                break;
            }
            if (z11) {
                c0Var = (c0) runnable;
            }
            i10++;
            if (i10 <= 1000) {
                Thread.yield();
            } else if (runnable == cVar || compareAndSet(runnable, cVar)) {
                z10 = Thread.interrupted() || z10;
                LockSupport.park(c0Var);
            }
            runnable = (Runnable) get();
        }
        if (z10) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objE = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zD = d();
            m8.c cVar = f3771j;
            if (!zD) {
                try {
                    objE = e();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, cVar)) {
                            g(threadCurrentThread);
                        }
                        if (zD) {
                            return;
                        }
                        a(th);
                        return;
                    } finally {
                        if (!compareAndSet(threadCurrentThread, cVar)) {
                            g(threadCurrentThread);
                        }
                        if (!zD) {
                            b(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f3771j) {
            str = "running=[DONE]";
        } else if (runnable instanceof c0) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sbT = a5.a.t(str, ", ");
        sbT.append(f());
        return sbT.toString();
    }
}
