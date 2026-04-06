package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ha extends AtomicReference implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.e f3350j;
    public final k8.c k;
    public final AtomicReference l = new AtomicReference();
    public final AtomicReference m = new AtomicReference();

    public ha(z8.e eVar, k8.c cVar) {
        this.f3350j = eVar;
        this.k = cVar;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.l);
        l8.c.a(this.m);
    }

    @Override // g8.r
    public final void onComplete() {
        l8.c.a(this.m);
        this.f3350j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        l8.c.a(this.m);
        this.f3350j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        z8.e eVar = this.f3350j;
        Object obj2 = get();
        if (obj2 != null) {
            try {
                Object objApply = this.k.apply(obj, obj2);
                m8.i.b(objApply, "The combiner returned a null value");
                eVar.onNext(objApply);
            } catch (Throwable th) {
                ea.f0.b0(th);
                dispose();
                eVar.onError(th);
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.l, bVar);
    }
}
