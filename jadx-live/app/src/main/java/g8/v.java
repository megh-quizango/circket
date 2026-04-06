package g8;

import java.util.concurrent.TimeUnit;
import s8.d5;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2182a = Boolean.getBoolean("rx2.scheduler.use-nanotime");
    public static final long b = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static abstract class a implements i8.b {
        public abstract i8.b a(Runnable runnable, long j10, TimeUnit timeUnit);

        public void b(d5 d5Var) {
            a(d5Var, 0L, TimeUnit.NANOSECONDS);
        }

        public final i8.b c(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            l8.g gVar = new l8.g();
            l8.g gVar2 = new l8.g(gVar);
            long nanos = timeUnit.toNanos(j11);
            long jA = v.a(TimeUnit.NANOSECONDS);
            i8.b bVarA = a(new u(this, timeUnit.toNanos(j10) + jA, runnable, jA, gVar2, nanos), j10, timeUnit);
            if (bVarA == l8.d.f2561j) {
                return bVarA;
            }
            l8.c.c(gVar, bVarA);
            return gVar2;
        }
    }

    public static long a(TimeUnit timeUnit) {
        return !f2182a ? timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS) : timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public abstract a b();

    public i8.b c(Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public i8.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        a aVarB = b();
        m8.i.b(runnable, "run is null");
        s sVar = new s(runnable, aVarB);
        aVarB.a(sVar, j10, timeUnit);
        return sVar;
    }

    public i8.b e(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        a aVarB = b();
        t tVar = new t(runnable, aVarB);
        i8.b bVarC = aVarB.c(tVar, j10, j11, timeUnit);
        return bVarC == l8.d.f2561j ? bVarC : tVar;
    }
}
