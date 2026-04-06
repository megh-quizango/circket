package r;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class d0 {
    public static final Executor e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f3001a;
    public final LinkedHashSet b;
    public final Handler c;
    public volatile b0 d;

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            e = new androidx.arch.core.executor.a(2);
        } else {
            e = Executors.newCachedThreadPool(new e0.f());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public d0(Callable<b0> callable) {
        this(callable, false);
    }

    public final synchronized void a(z zVar) {
        Throwable th;
        try {
            b0 b0Var = this.d;
            if (b0Var != null && (th = b0Var.b) != null) {
                zVar.onResult(th);
            }
            this.b.add(zVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(z zVar) {
        Object obj;
        try {
            b0 b0Var = this.d;
            if (b0Var != null && (obj = b0Var.f2998a) != null) {
                zVar.onResult(obj);
            }
            this.f3001a.add(zVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        b0 b0Var = this.d;
        if (b0Var == null) {
            return;
        }
        Object obj = b0Var.f2998a;
        int i10 = 0;
        if (obj != null) {
            synchronized (this) {
                ArrayList arrayList = new ArrayList(this.f3001a);
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    ((z) obj2).onResult(obj);
                }
            }
            return;
        }
        Throwable th = b0Var.b;
        synchronized (this) {
            ArrayList arrayList2 = new ArrayList(this.b);
            if (arrayList2.isEmpty()) {
                e0.e.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                ((z) obj3).onResult(th);
            }
        }
    }

    public final void d(b0 b0Var) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = b0Var;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c();
        } else {
            this.c.post(new q.a(this, 2));
        }
    }

    public d0(Object obj) {
        this.f3001a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        d(new b0(obj));
    }

    public d0(Callable callable, boolean z10) {
        this.f3001a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (z10) {
            try {
                d((b0) callable.call());
                return;
            } catch (Throwable th) {
                d(new b0(th));
                return;
            }
        }
        Executor executor = e;
        c0 c0Var = new c0(callable);
        c0Var.f2999j = this;
        executor.execute(c0Var);
    }
}
