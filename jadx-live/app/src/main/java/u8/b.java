package u8;

import java.util.concurrent.atomic.AtomicReference;
import n8.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f3791j;
    public final AtomicReference k;

    public b() {
        AtomicReference atomicReference = new AtomicReference();
        this.f3791j = atomicReference;
        AtomicReference atomicReference2 = new AtomicReference();
        this.k = atomicReference2;
        a aVar = new a();
        atomicReference2.lazySet(aVar);
    }

    @Override // n8.f
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return ((a) this.k.get()) == ((a) this.f3791j.get());
    }

    @Override // n8.f
    public final boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        a aVar = new a();
        aVar.f3790j = obj;
        ((a) this.f3791j.getAndSet(aVar)).lazySet(aVar);
        return true;
    }

    @Override // n8.f
    public final Object poll() {
        a aVar;
        AtomicReference atomicReference = this.k;
        a aVar2 = (a) atomicReference.get();
        a aVar3 = (a) aVar2.get();
        if (aVar3 != null) {
            Object obj = aVar3.f3790j;
            aVar3.f3790j = null;
            atomicReference.lazySet(aVar3);
            return obj;
        }
        if (aVar2 == ((a) this.f3791j.get())) {
            return null;
        }
        do {
            aVar = (a) aVar2.get();
        } while (aVar == null);
        Object obj2 = aVar.f3790j;
        aVar.f3790j = null;
        atomicReference.lazySet(aVar);
        return obj2;
    }
}
