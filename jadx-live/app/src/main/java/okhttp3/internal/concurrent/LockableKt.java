package okhttp3.internal.concurrent;

import kotlin.jvm.internal.s;
import okhttp3.internal._UtilJvmKt;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class LockableKt {
    public static final void assertLockHeld(Lockable lockable) {
        s.g(lockable, "<this>");
        if (!_UtilJvmKt.assertionsEnabled || Thread.holdsLock(lockable)) {
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + lockable);
    }

    public static final void assertLockNotHeld(Lockable lockable) {
        s.g(lockable, "<this>");
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(lockable)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + lockable);
        }
    }

    public static final void awaitNanos(Lockable lockable, long j10) throws InterruptedException {
        s.g(lockable, "<this>");
        long j11 = j10 / 1000000;
        long j12 = j10 - (1000000 * j11);
        if (j11 > 0 || j10 > 0) {
            lockable.wait(j11, (int) j12);
        }
    }

    public static final void notify(Lockable lockable) {
        s.g(lockable, "<this>");
        lockable.notify();
    }

    public static final void notifyAll(Lockable lockable) {
        s.g(lockable, "<this>");
        lockable.notifyAll();
    }

    public static final void wait(Lockable lockable) throws InterruptedException {
        s.g(lockable, "<this>");
        lockable.wait();
    }

    public static final <T> T withLock(Lockable lockable, a action) {
        T t2;
        s.g(lockable, "<this>");
        s.g(action, "action");
        synchronized (lockable) {
            t2 = (T) action.invoke();
        }
        return t2;
    }
}
