package ea;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Future f1939j;

    public f(Future<?> future) {
        this.f1939j = future;
    }

    @Override // ea.h
    public final void a(Throwable th) {
        this.f1939j.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.f1939j + ']';
    }
}
