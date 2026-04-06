package ha;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 extends ia.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f2274a = new AtomicReference(null);

    @Override // ia.d
    public final boolean a(ia.b bVar) {
        AtomicReference atomicReference = this.f2274a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(o1.f2271a);
        return true;
    }

    @Override // ia.d
    public final i9.e[] b(ia.b bVar) {
        this.f2274a.set(null);
        return ia.c.f2343a;
    }
}
