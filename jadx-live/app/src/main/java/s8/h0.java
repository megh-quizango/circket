package s8;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends o8.p implements Runnable, i8.b {
    public final Callable p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f3339q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TimeUnit f3340r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g8.v f3341s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i8.b f3342t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Collection f3343u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicReference f3344v;

    public h0(z8.e eVar, Callable callable, long j10, TimeUnit timeUnit, g8.v vVar) {
        super(eVar, new u8.b());
        this.f3344v = new AtomicReference();
        this.p = callable;
        this.f3339q = j10;
        this.f3340r = timeUnit;
        this.f3341s = vVar;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.f3344v);
        this.f3342t.dispose();
    }

    @Override // o8.p
    public final void l0(g8.r rVar, Object obj) {
        this.k.onNext((Collection) obj);
    }

    @Override // g8.r
    public final void onComplete() {
        Collection collection;
        synchronized (this) {
            collection = this.f3343u;
            this.f3343u = null;
        }
        if (collection != null) {
            this.l.offer(collection);
            this.n = true;
            if (m0()) {
                pa.e.v(this.l, this.k, null, this);
            }
        }
        l8.c.a(this.f3344v);
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        synchronized (this) {
            this.f3343u = null;
        }
        this.k.onError(th);
        l8.c.a(this.f3344v);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        synchronized (this) {
            try {
                Collection collection = this.f3343u;
                if (collection == null) {
                    return;
                }
                collection.add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3342t, bVar)) {
            this.f3342t = bVar;
            try {
                Object objCall = this.p.call();
                m8.i.b(objCall, "The buffer supplied is null");
                this.f3343u = (Collection) objCall;
                this.k.onSubscribe(this);
                if (!this.m) {
                    g8.v vVar = this.f3341s;
                    long j10 = this.f3339q;
                    i8.b bVarE = vVar.e(this, j10, j10, this.f3340r);
                    AtomicReference atomicReference = this.f3344v;
                    while (!atomicReference.compareAndSet(null, bVarE)) {
                        if (atomicReference.get() != null) {
                            bVarE.dispose();
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                ea.f0.b0(th);
                dispose();
                l8.d.c(th, this.k);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Collection collection;
        try {
            Object objCall = this.p.call();
            m8.i.b(objCall, "The bufferSupplier returned a null buffer");
            Collection collection2 = (Collection) objCall;
            synchronized (this) {
                try {
                    collection = this.f3343u;
                    if (collection != null) {
                        this.f3343u = collection2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (collection == null) {
                l8.c.a(this.f3344v);
            } else {
                o0(collection, this);
            }
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            this.k.onError(th2);
            dispose();
        }
    }
}
