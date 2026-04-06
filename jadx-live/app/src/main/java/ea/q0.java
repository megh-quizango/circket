package ea;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 implements r0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Future f1963j;

    public q0(Future<?> future) {
        this.f1963j = future;
    }

    @Override // ea.r0
    public final void dispose() {
        this.f1963j.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f1963j + ']';
    }
}
