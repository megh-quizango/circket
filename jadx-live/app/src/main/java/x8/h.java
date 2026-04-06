package x8;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f3991a = new g("No further exceptions");

    public static boolean a(AtomicReference atomicReference, Throwable th) {
        while (true) {
            Throwable th2 = (Throwable) atomicReference.get();
            if (th2 == f3991a) {
                return false;
            }
            Throwable bVar = th2 == null ? th : new j8.b(th2, th);
            while (!atomicReference.compareAndSet(th2, bVar)) {
                if (atomicReference.get() != th2) {
                    break;
                }
            }
            return true;
        }
    }

    public static Throwable b(AtomicReference atomicReference) {
        Throwable th = (Throwable) atomicReference.get();
        g gVar = f3991a;
        return th != gVar ? (Throwable) atomicReference.getAndSet(gVar) : th;
    }

    public static String c(long j10, TimeUnit timeUnit) {
        StringBuilder sbX = androidx.compose.foundation.b.x(j10, "The source did not signal an event for ", " ");
        sbX.append(timeUnit.toString().toLowerCase());
        sbX.append(" and has been terminated.");
        return sbX.toString();
    }

    public static RuntimeException d(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }
}
