package s8;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3555j;
    public final Callable k;
    public final g8.p l;
    public final k8.n m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3556q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3558s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3559t;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u8.d f3557r = new u8.d(g8.l.bufferSize());
    public final i8.a n = new i8.a();
    public final AtomicReference o = new AtomicReference();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LinkedHashMap f3560u = new LinkedHashMap();
    public final x8.c p = new x8.c();

    public y(g8.r rVar, g8.p pVar, k8.n nVar, Callable callable) {
        this.f3555j = rVar;
        this.k = callable;
        this.l = pVar;
        this.m = nVar;
    }

    public final void a(z zVar, long j10) {
        boolean z10;
        this.n.c(zVar);
        if (this.n.d() == 0) {
            l8.c.a(this.o);
            z10 = true;
        } else {
            z10 = false;
        }
        synchronized (this) {
            try {
                LinkedHashMap linkedHashMap = this.f3560u;
                if (linkedHashMap == null) {
                    return;
                }
                this.f3557r.offer(linkedHashMap.remove(Long.valueOf(j10)));
                if (z10) {
                    this.f3556q = true;
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        g8.r rVar = this.f3555j;
        u8.d dVar = this.f3557r;
        int iAddAndGet = 1;
        while (!this.f3558s) {
            boolean z10 = this.f3556q;
            if (z10 && this.p.get() != null) {
                dVar.clear();
                x8.c cVar = this.p;
                cVar.getClass();
                rVar.onError(x8.h.b(cVar));
                return;
            }
            Collection collection = (Collection) dVar.poll();
            boolean z11 = collection == null;
            if (z10 && z11) {
                rVar.onComplete();
                return;
            } else if (z11) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                rVar.onNext(collection);
            }
        }
        dVar.clear();
    }

    @Override // i8.b
    public final void dispose() {
        if (l8.c.a(this.o)) {
            this.f3558s = true;
            this.n.dispose();
            synchronized (this) {
                this.f3560u = null;
            }
            if (getAndIncrement() != 0) {
                this.f3557r.clear();
            }
        }
    }

    @Override // g8.r
    public final void onComplete() {
        this.n.dispose();
        synchronized (this) {
            try {
                LinkedHashMap linkedHashMap = this.f3560u;
                if (linkedHashMap == null) {
                    return;
                }
                Iterator it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    this.f3557r.offer((Collection) it.next());
                }
                this.f3560u = null;
                this.f3556q = true;
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        x8.c cVar = this.p;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.n.dispose();
        synchronized (this) {
            this.f3560u = null;
        }
        this.f3556q = true;
        b();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        synchronized (this) {
            try {
                LinkedHashMap linkedHashMap = this.f3560u;
                if (linkedHashMap == null) {
                    return;
                }
                Iterator it = linkedHashMap.values().iterator();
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
        if (l8.c.e(this.o, bVar)) {
            x xVar = new x(this);
            this.n.a(xVar);
            this.l.subscribe(xVar);
        }
    }
}
