package s8;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3484j;
    public final int k;
    public final Callable l;
    public Collection m;
    public int n;
    public i8.b o;

    public u(g8.r rVar, int i10, Callable callable) {
        this.f3484j = rVar;
        this.k = i10;
        this.l = callable;
    }

    public final boolean a() {
        try {
            Object objCall = this.l.call();
            m8.i.b(objCall, "Empty buffer supplied");
            this.m = (Collection) objCall;
            return true;
        } catch (Throwable th) {
            ea.f0.b0(th);
            this.m = null;
            i8.b bVar = this.o;
            g8.r rVar = this.f3484j;
            if (bVar == null) {
                l8.d.c(th, rVar);
                return false;
            }
            bVar.dispose();
            rVar.onError(th);
            return false;
        }
    }

    @Override // i8.b
    public final void dispose() {
        this.o.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        Collection collection = this.m;
        if (collection != null) {
            this.m = null;
            boolean zIsEmpty = collection.isEmpty();
            g8.r rVar = this.f3484j;
            if (!zIsEmpty) {
                rVar.onNext(collection);
            }
            rVar.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.m = null;
        this.f3484j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        Collection collection = this.m;
        if (collection != null) {
            collection.add(obj);
            int i10 = this.n + 1;
            this.n = i10;
            if (i10 >= this.k) {
                this.f3484j.onNext(collection);
                this.n = 0;
                a();
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            this.f3484j.onSubscribe(this);
        }
    }
}
