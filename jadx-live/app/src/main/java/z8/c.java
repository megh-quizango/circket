package z8;

import g8.r;
import java.util.concurrent.atomic.AtomicReference;
import m8.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f4101j = new AtomicReference();

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.f4101j);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        AtomicReference atomicReference;
        Class<?> cls = getClass();
        i.b(bVar, "next is null");
        do {
            atomicReference = this.f4101j;
            if (atomicReference.compareAndSet(null, bVar)) {
                return;
            }
        } while (atomicReference.get() == null);
        bVar.dispose();
        if (atomicReference.get() != l8.c.f2560j) {
            pa.e.K(cls);
        }
    }
}
