package u3;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p extends v3.a implements f0 {
    public static final boolean m;
    public static final e0 n;
    public static final pa.e o;
    public static final Object p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Object f3779j;
    public volatile d k;
    public volatile o l;

    static {
        boolean z10;
        Throwable th;
        pa.e gVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        m = z10;
        n = new e0(p.class);
        Throwable th2 = null;
        try {
            gVar = new n();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                gVar = new e(AtomicReferenceFieldUpdater.newUpdater(o.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(o.class, o.class, "b"), AtomicReferenceFieldUpdater.newUpdater(p.class, o.class, CmcdData.STREAM_TYPE_LIVE), AtomicReferenceFieldUpdater.newUpdater(p.class, d.class, "k"), AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "j"));
            } catch (Error | Exception e10) {
                th2 = e10;
                gVar = new g();
            }
        }
        o = gVar;
        if (th2 != null) {
            e0 e0Var = n;
            Logger loggerA = e0Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            e0Var.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        p = new Object();
    }

    public static void e(p pVar, boolean z10) {
        d dVar = null;
        while (true) {
            for (o oVarA = o.A(pVar); oVarA != null; oVarA = oVarA.b) {
                Thread thread = oVarA.f3778a;
                if (thread != null) {
                    oVarA.f3778a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z10) {
                pVar.i();
                z10 = false;
            }
            pVar.c();
            d dVar2 = dVar;
            d dVarZ = o.z(pVar);
            d dVar3 = dVar2;
            while (dVarZ != null) {
                d dVar4 = dVarZ.c;
                dVarZ.c = dVar3;
                dVar3 = dVarZ;
                dVarZ = dVar4;
            }
            while (dVar3 != null) {
                dVar = dVar3.c;
                Runnable runnable = dVar3.f3770a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof f) {
                    f fVar = (f) runnable;
                    pVar = fVar.f3773j;
                    if (pVar.f3779j == fVar) {
                        if (o.h(pVar, fVar, h(fVar.k))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = dVar3.b;
                    Objects.requireNonNull(executor);
                    f(runnable, executor);
                }
                dVar3 = dVar;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            n.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof a) {
            Throwable th = ((a) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f3768a);
        }
        if (obj == p) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(f0 f0Var) {
        Object obj;
        Throwable thA;
        if (f0Var instanceof h) {
            Object aVar = ((p) f0Var).f3779j;
            if (aVar instanceof a) {
                a aVar2 = (a) aVar;
                if (aVar2.f3766a) {
                    aVar = aVar2.b != null ? new a(false, aVar2.b) : a.d;
                }
            }
            Objects.requireNonNull(aVar);
            return aVar;
        }
        if ((f0Var instanceof v3.a) && (thA = ((v3.a) f0Var).a()) != null) {
            return new c(thA);
        }
        boolean zIsCancelled = f0Var.isCancelled();
        boolean z10 = true;
        if ((!m) && zIsCancelled) {
            a aVar3 = a.d;
            Objects.requireNonNull(aVar3);
            return aVar3;
        }
        boolean z11 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = f0Var.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new c(e);
                    }
                } catch (InterruptedException unused) {
                    z11 = z10;
                } catch (Throwable th) {
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error | Exception e10) {
                e = e10;
                return new c(e);
            } catch (CancellationException e11) {
                if (zIsCancelled) {
                    return new a(false, e11);
                }
                return new c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + f0Var, e11));
            } catch (ExecutionException e12) {
                if (!zIsCancelled) {
                    return new c(e12.getCause());
                }
                return new a(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + f0Var, e12));
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? p : obj;
        }
        return new a(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + f0Var));
    }

    @Override // v3.a
    public final Throwable a() {
        if (!(this instanceof h)) {
            return null;
        }
        Object obj = this.f3779j;
        if (obj instanceof c) {
            return ((c) obj).f3768a;
        }
        return null;
    }

    @Override // u3.f0
    public void addListener(Runnable runnable, Executor executor) {
        d dVar;
        d dVar2 = d.d;
        com.bumptech.glide.d.v(runnable, "Runnable was null.");
        com.bumptech.glide.d.v(executor, "Executor was null.");
        if (!isDone() && (dVar = this.k) != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.c = dVar;
                if (o.g(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.k;
                }
            } while (dVar != dVar2);
        }
        f(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e10) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e10.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        d(obj, sb);
        sb.append("]");
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        a aVar;
        Object obj = this.f3779j;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        if (m) {
            aVar = new a(z10, new CancellationException("Future.cancel() was called."));
        } else {
            aVar = z10 ? a.c : a.d;
            Objects.requireNonNull(aVar);
        }
        p pVar = this;
        boolean z11 = false;
        while (true) {
            if (o.h(pVar, obj, aVar)) {
                e(pVar, z10);
                if (!(obj instanceof f)) {
                    break;
                }
                f0 f0Var = ((f) obj).k;
                if (!(f0Var instanceof h)) {
                    f0Var.cancel(z10);
                    break;
                }
                pVar = (p) f0Var;
                obj = pVar.f3779j;
                if (!(obj == null) && !(obj instanceof f)) {
                    break;
                }
                z11 = true;
            } else {
                obj = pVar.f3779j;
                if (!(obj instanceof f)) {
                    return z11;
                }
            }
        }
        return true;
    }

    public final void d(Object obj, StringBuilder sb) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z10;
        long j11;
        o oVar = o.c;
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f3779j;
        if ((obj != null) && (!(obj instanceof f))) {
            return g(obj);
        }
        long j12 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            o oVar2 = this.l;
            if (oVar2 != oVar) {
                o oVar3 = new o();
                z10 = true;
                while (true) {
                    pa.e eVar = o;
                    eVar.I(oVar3, oVar2);
                    if (eVar.i(this, oVar2, oVar3)) {
                        j11 = j12;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                k(oVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f3779j;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        k(oVar3);
                    } else {
                        long j13 = j12;
                        oVar2 = this.l;
                        if (oVar2 == oVar) {
                            break;
                        }
                        j12 = j13;
                    }
                }
            }
            Object obj3 = this.f3779j;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        z10 = true;
        j11 = 0;
        while (nanos > j11) {
            Object obj4 = this.f3779j;
            if ((obj4 != null ? z10 : false) && (!(obj4 instanceof f))) {
                return g(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbX = androidx.compose.foundation.b.x(j10, "Waited ", " ");
        sbX.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbX.toString();
        if (nanos + 1000 < j11) {
            String strS = androidx.compose.foundation.b.s(string3, " (plus ");
            long j14 = -nanos;
            long jConvert = timeUnit.convert(j14, TimeUnit.NANOSECONDS);
            long nanos2 = j14 - timeUnit.toNanos(jConvert);
            boolean z11 = (jConvert == j11 || nanos2 > 1000) ? z10 : false;
            if (jConvert > j11) {
                String strS2 = strS + jConvert + " " + lowerCase;
                if (z11) {
                    strS2 = androidx.compose.foundation.b.s(strS2, ",");
                }
                strS = androidx.compose.foundation.b.s(strS2, " ");
            }
            if (z11) {
                strS = strS + nanos2 + " nanoseconds ";
            }
            string3 = androidx.compose.foundation.b.s(strS, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(androidx.compose.foundation.b.s(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(androidx.compose.foundation.b.t(string3, " for ", string));
    }

    public void i() {
    }

    public boolean isCancelled() {
        return this.f3779j instanceof a;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof f)) & (this.f3779j != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String j() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void k(o oVar) {
        oVar.f3778a = null;
        while (true) {
            o oVar2 = this.l;
            if (oVar2 == o.c) {
                return;
            }
            o oVar3 = null;
            while (oVar2 != null) {
                o oVar4 = oVar2.b;
                if (oVar2.f3778a != null) {
                    oVar3 = oVar2;
                } else if (oVar3 != null) {
                    oVar3.b = oVar4;
                    if (oVar3.f3778a == null) {
                        break;
                    }
                } else if (!o.i(this, oVar2, oVar4)) {
                    break;
                }
                oVar2 = oVar4;
            }
            return;
        }
    }

    public boolean l(Object obj) {
        if (obj == null) {
            obj = p;
        }
        if (!o.h(this, null, obj)) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean m(Throwable th) {
        th.getClass();
        if (!o.h(this, null, new c(th))) {
            return false;
        }
        e(this, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.p.toString():java.lang.String");
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        o oVar = o.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f3779j;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return g(obj2);
            }
            o oVar2 = this.l;
            if (oVar2 != oVar) {
                o oVar3 = new o();
                do {
                    pa.e eVar = o;
                    eVar.I(oVar3, oVar2);
                    if (eVar.i(this, oVar2, oVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f3779j;
                            } else {
                                k(oVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return g(obj);
                    }
                    oVar2 = this.l;
                } while (oVar2 != oVar);
            }
            Object obj3 = this.f3779j;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        throw new InterruptedException();
    }
}
