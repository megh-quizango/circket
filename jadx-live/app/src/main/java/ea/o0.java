package ea;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y f1959j;

    public o0(y yVar) {
        this.f1959j = yVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        y yVar = this.f1959j;
        i9.k kVar = i9.k.f2339j;
        if (yVar.isDispatchNeeded(kVar)) {
            yVar.dispatch(kVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f1959j.toString();
    }
}
