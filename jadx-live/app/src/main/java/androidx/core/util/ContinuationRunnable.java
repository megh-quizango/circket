package androidx.core.util;

import d9.r0;
import d9.u;
import i9.e;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class ContinuationRunnable extends AtomicBoolean implements Runnable {
    private final e<r0> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationRunnable(e<? super r0> eVar) {
        super(false);
        this.continuation = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true)) {
            e<r0> eVar = this.continuation;
            int i10 = u.f1836j;
            eVar.resumeWith(r0.f1833a);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
