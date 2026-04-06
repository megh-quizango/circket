package ea;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends i9.a implements i1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final t1 f1965j = new t1(h1.f1945j);

    @Override // ea.i1
    public final o b(n1 n1Var) {
        return u1.f1968j;
    }

    @Override // ea.i1
    public final r0 c(s9.c cVar) {
        return u1.f1968j;
    }

    @Override // ea.i1
    public final void cancel(CancellationException cancellationException) {
    }

    @Override // ea.i1
    public final CancellationException d() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // ea.i1
    public final r0 i(boolean z10, boolean z11, l1 l1Var) {
        return u1.f1968j;
    }

    @Override // ea.i1
    public final boolean isActive() {
        return true;
    }

    @Override // ea.i1
    public final boolean isCancelled() {
        return false;
    }

    @Override // ea.i1
    public final Object j(i9.e eVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // ea.i1
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
