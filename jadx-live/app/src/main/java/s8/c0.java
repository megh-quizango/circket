package s8;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends o8.p implements i8.b {
    public final /* synthetic */ int p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Callable f3257q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i8.b f3258r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Collection f3259s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f3260t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f3261u;

    public c0(z8.e eVar, Callable callable, g8.p pVar) {
        super(eVar, new u8.b());
        this.f3257q = callable;
        this.f3260t = pVar;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.p) {
            case 0:
                if (!this.m) {
                    this.m = true;
                    this.f3258r.dispose();
                    l8.c.a((AtomicReference) this.f3261u);
                    if (m0()) {
                        this.l.clear();
                    }
                }
                break;
            default:
                if (!this.m) {
                    this.m = true;
                    ((e0) this.f3261u).dispose();
                    this.f3258r.dispose();
                    if (m0()) {
                        this.l.clear();
                    }
                }
                break;
        }
    }

    @Override // o8.p
    public final void l0(g8.r rVar, Object obj) {
        switch (this.p) {
            case 0:
                this.k.onNext((Collection) obj);
                break;
            default:
                this.k.onNext((Collection) obj);
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.p) {
            case 0:
                synchronized (this) {
                    try {
                        Collection collection = this.f3259s;
                        if (collection == null) {
                            return;
                        }
                        this.f3259s = null;
                        this.l.offer(collection);
                        this.n = true;
                        if (m0()) {
                            pa.e.v(this.l, this.k, this, this);
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        Collection collection2 = this.f3259s;
                        if (collection2 == null) {
                            return;
                        }
                        this.f3259s = null;
                        this.l.offer(collection2);
                        this.n = true;
                        if (m0()) {
                            pa.e.v(this.l, this.k, this, this);
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.p) {
            case 0:
                dispose();
                this.k.onError(th);
                break;
            default:
                dispose();
                this.k.onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.p) {
            case 0:
                synchronized (this) {
                    try {
                        Collection collection = this.f3259s;
                        if (collection == null) {
                            return;
                        }
                        collection.add(obj);
                        return;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        Collection collection2 = this.f3259s;
                        if (collection2 == null) {
                            return;
                        }
                        collection2.add(obj);
                        return;
                    } finally {
                    }
                }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.p) {
            case 0:
                if (l8.c.f(this.f3258r, bVar)) {
                    this.f3258r = bVar;
                    g8.r rVar = this.k;
                    try {
                        Object objCall = this.f3257q.call();
                        m8.i.b(objCall, "The buffer supplied is null");
                        this.f3259s = (Collection) objCall;
                        try {
                            Object objCall2 = ((Callable) this.f3260t).call();
                            m8.i.b(objCall2, "The boundary ObservableSource supplied is null");
                            g8.p pVar = (g8.p) objCall2;
                            b0 b0Var = new b0(this, 0);
                            ((AtomicReference) this.f3261u).set(b0Var);
                            rVar.onSubscribe(this);
                            if (!this.m) {
                                pVar.subscribe(b0Var);
                            }
                        } catch (Throwable th) {
                            ea.f0.b0(th);
                            this.m = true;
                            bVar.dispose();
                            l8.d.c(th, rVar);
                            return;
                        }
                    } catch (Throwable th2) {
                        ea.f0.b0(th2);
                        this.m = true;
                        bVar.dispose();
                        l8.d.c(th2, rVar);
                        return;
                    }
                }
                break;
            default:
                if (l8.c.f(this.f3258r, bVar)) {
                    this.f3258r = bVar;
                    try {
                        Object objCall3 = this.f3257q.call();
                        m8.i.b(objCall3, "The buffer supplied is null");
                        this.f3259s = (Collection) objCall3;
                        e0 e0Var = new e0(this, 0);
                        this.f3261u = e0Var;
                        this.k.onSubscribe(this);
                        if (!this.m) {
                            ((g8.p) this.f3260t).subscribe(e0Var);
                        }
                    } catch (Throwable th3) {
                        ea.f0.b0(th3);
                        this.m = true;
                        bVar.dispose();
                        l8.d.c(th3, this.k);
                    }
                }
                break;
        }
    }

    public void q0() {
        try {
            Object objCall = this.f3257q.call();
            m8.i.b(objCall, "The buffer supplied is null");
            Collection collection = (Collection) objCall;
            try {
                Object objCall2 = ((Callable) this.f3260t).call();
                m8.i.b(objCall2, "The boundary ObservableSource supplied is null");
                g8.p pVar = (g8.p) objCall2;
                b0 b0Var = new b0(this, 0);
                if (l8.c.c((AtomicReference) this.f3261u, b0Var)) {
                    synchronized (this) {
                        try {
                            Collection collection2 = this.f3259s;
                            if (collection2 == null) {
                                return;
                            }
                            this.f3259s = collection;
                            pVar.subscribe(b0Var);
                            o0(collection2, this);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                ea.f0.b0(th2);
                this.m = true;
                this.f3258r.dispose();
                this.k.onError(th2);
            }
        } catch (Throwable th3) {
            ea.f0.b0(th3);
            dispose();
            this.k.onError(th3);
        }
    }

    public c0(z8.e eVar, Callable callable, Callable callable2) {
        super(eVar, new u8.b());
        this.f3261u = new AtomicReference();
        this.f3257q = callable;
        this.f3260t = callable2;
    }
}
