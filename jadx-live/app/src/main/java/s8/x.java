package s8;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends AtomicReference implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y f3545j;

    public x(y yVar) {
        this.f3545j = yVar;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
    }

    @Override // g8.r
    public final void onComplete() {
        lazySet(l8.c.f2560j);
        y yVar = this.f3545j;
        yVar.n.c(this);
        if (yVar.n.d() == 0) {
            l8.c.a(yVar.o);
            yVar.f3556q = true;
            yVar.b();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        lazySet(l8.c.f2560j);
        y yVar = this.f3545j;
        l8.c.a(yVar.o);
        yVar.n.c(this);
        yVar.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        y yVar = this.f3545j;
        yVar.getClass();
        try {
            Object objCall = yVar.k.call();
            m8.i.b(objCall, "The bufferSupplier returned a null Collection");
            Collection collection = (Collection) objCall;
            Object objApply = yVar.m.apply(obj);
            m8.i.b(objApply, "The bufferClose returned a null ObservableSource");
            g8.p pVar = (g8.p) objApply;
            long j10 = yVar.f3559t;
            yVar.f3559t = 1 + j10;
            synchronized (yVar) {
                try {
                    LinkedHashMap linkedHashMap = yVar.f3560u;
                    if (linkedHashMap == null) {
                        return;
                    }
                    linkedHashMap.put(Long.valueOf(j10), collection);
                    z zVar = new z(yVar, j10);
                    yVar.n.a(zVar);
                    pVar.subscribe(zVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            l8.c.a(yVar.o);
            yVar.onError(th2);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }
}
