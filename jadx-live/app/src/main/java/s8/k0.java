package s8;

import g8.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends o8.p implements Runnable, i8.b {
    public final Callable p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f3368q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f3369r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TimeUnit f3370s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final v.a f3371t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinkedList f3372u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i8.b f3373v;

    public k0(z8.e eVar, Callable callable, long j10, long j11, TimeUnit timeUnit, v.a aVar) {
        super(eVar, new u8.b());
        this.p = callable;
        this.f3368q = j10;
        this.f3369r = j11;
        this.f3370s = timeUnit;
        this.f3371t = aVar;
        this.f3372u = new LinkedList();
    }

    @Override // i8.b
    public final void dispose() {
        if (this.m) {
            return;
        }
        this.m = true;
        synchronized (this) {
            this.f3372u.clear();
        }
        this.f3373v.dispose();
        this.f3371t.dispose();
    }

    @Override // o8.p
    public final void l0(g8.r rVar, Object obj) {
        rVar.onNext((Collection) obj);
    }

    @Override // g8.r
    public final void onComplete() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f3372u);
            this.f3372u.clear();
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            this.l.offer((Collection) obj);
        }
        this.n = true;
        if (m0()) {
            pa.e.v(this.l, this.k, this.f3371t, this);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.n = true;
        synchronized (this) {
            this.f3372u.clear();
        }
        this.k.onError(th);
        this.f3371t.dispose();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        synchronized (this) {
            try {
                Iterator it = this.f3372u.iterator();
                while (it.hasNext()) {
                    ((Collection) it.next()).add(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        v.a aVar = this.f3371t;
        g8.r rVar = this.k;
        if (l8.c.f(this.f3373v, bVar)) {
            this.f3373v = bVar;
            try {
                Object objCall = this.p.call();
                m8.i.b(objCall, "The buffer supplied is null");
                Collection collection = (Collection) objCall;
                this.f3372u.add(collection);
                rVar.onSubscribe(this);
                long j10 = this.f3369r;
                this.f3371t.c(this, j10, j10, this.f3370s);
                aVar.a(new j0(this, collection), this.f3368q, this.f3370s);
            } catch (Throwable th) {
                ea.f0.b0(th);
                bVar.dispose();
                l8.d.c(th, rVar);
                aVar.dispose();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.m) {
            return;
        }
        try {
            Object objCall = this.p.call();
            m8.i.b(objCall, "The bufferSupplier returned a null buffer");
            Collection collection = (Collection) objCall;
            synchronized (this) {
                try {
                    if (this.m) {
                        return;
                    }
                    this.f3372u.add(collection);
                    this.f3371t.a(new i0(this, collection), this.f3368q, this.f3370s);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            this.k.onError(th2);
            dispose();
        }
    }
}
