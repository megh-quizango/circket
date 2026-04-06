package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.e f3374j;
    public final k8.n k;
    public i8.b l;
    public final AtomicReference m = new AtomicReference();
    public volatile long n;
    public boolean o;

    public k1(z8.e eVar, k8.n nVar) {
        this.f3374j = eVar;
        this.k = nVar;
    }

    @Override // i8.b
    public final void dispose() {
        this.l.dispose();
        l8.c.a(this.m);
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.o) {
            return;
        }
        this.o = true;
        AtomicReference atomicReference = this.m;
        i8.b bVar = (i8.b) atomicReference.get();
        if (bVar != l8.c.f2560j) {
            j1 j1Var = (j1) bVar;
            if (j1Var != null) {
                j1Var.a();
            }
            l8.c.a(atomicReference);
            this.f3374j.onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        l8.c.a(this.m);
        this.f3374j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.o) {
            return;
        }
        long j10 = this.n + 1;
        this.n = j10;
        i8.b bVar = (i8.b) this.m.get();
        if (bVar != null) {
            bVar.dispose();
        }
        try {
            Object objApply = this.k.apply(obj);
            m8.i.b(objApply, "The ObservableSource supplied is null");
            g8.p pVar = (g8.p) objApply;
            j1 j1Var = new j1(this, j10, obj);
            AtomicReference atomicReference = this.m;
            while (!atomicReference.compareAndSet(bVar, j1Var)) {
                if (atomicReference.get() != bVar) {
                    return;
                }
            }
            pVar.subscribe(j1Var);
        } catch (Throwable th) {
            ea.f0.b0(th);
            dispose();
            this.f3374j.onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            this.f3374j.onSubscribe(this);
        }
    }
}
