package u3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends p9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f3780a;

    public r(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f3780a = atomicIntegerFieldUpdater;
    }

    @Override // p9.a
    public final int p(w wVar) {
        return this.f3780a.decrementAndGet(wVar);
    }
}
