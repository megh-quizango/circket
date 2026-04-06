package androidx.lifecycle;

import androidx.annotation.RestrictTo;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AtomicReference<V> {
    private final java.util.concurrent.atomic.AtomicReference<V> base;

    public AtomicReference(V v10) {
        this.base = new java.util.concurrent.atomic.AtomicReference<>(v10);
    }

    public final boolean compareAndSet(V v10, V v11) {
        java.util.concurrent.atomic.AtomicReference<V> atomicReference = this.base;
        while (!atomicReference.compareAndSet(v10, v11)) {
            if (atomicReference.get() != v10) {
                return false;
            }
        }
        return true;
    }

    public final V get() {
        return this.base.get();
    }
}
