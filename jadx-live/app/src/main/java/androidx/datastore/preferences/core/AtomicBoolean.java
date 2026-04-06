package androidx.datastore.preferences.core;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AtomicBoolean {
    private final java.util.concurrent.atomic.AtomicBoolean delegate;

    public AtomicBoolean(boolean z10) {
        this.delegate = new java.util.concurrent.atomic.AtomicBoolean(z10);
    }

    public final boolean get() {
        return this.delegate.get();
    }

    public final void set(boolean z10) {
        this.delegate.set(z10);
    }
}
