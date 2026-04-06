package androidx.core.util;

import androidx.annotation.RequiresApi;
import d9.u;
import i9.e;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(24)
final class ContinuationConsumer<T> extends AtomicBoolean implements java.util.function.Consumer<T> {
    private final e<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationConsumer(e<? super T> eVar) {
        super(false);
        this.continuation = eVar;
    }

    @Override // java.util.function.Consumer
    public void accept(T t2) {
        if (compareAndSet(false, true)) {
            e<T> eVar = this.continuation;
            int i10 = u.f1836j;
            eVar.resumeWith(t2);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationConsumer(resultAccepted = " + get() + ')';
    }
}
