package aa;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f149a;

    public a(h sequence) {
        kotlin.jvm.internal.s.g(sequence, "sequence");
        this.f149a = new AtomicReference(sequence);
    }

    @Override // aa.h
    public final Iterator iterator() {
        h hVar = (h) this.f149a.getAndSet(null);
        if (hVar != null) {
            return hVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
