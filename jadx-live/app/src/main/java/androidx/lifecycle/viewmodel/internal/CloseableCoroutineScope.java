package androidx.lifecycle.viewmodel.internal;

import ea.c0;
import ea.f0;
import i9.j;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class CloseableCoroutineScope implements AutoCloseable, c0 {
    private final j coroutineContext;

    public CloseableCoroutineScope(j coroutineContext) {
        s.g(coroutineContext, "coroutineContext");
        this.coroutineContext = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        f0.k(getCoroutineContext(), null);
    }

    @Override // ea.c0
    public j getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CloseableCoroutineScope(c0 coroutineScope) {
        this(coroutineScope.getCoroutineContext());
        s.g(coroutineScope, "coroutineScope");
    }
}
