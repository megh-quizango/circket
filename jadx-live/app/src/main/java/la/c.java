package la;

import ea.f0;
import ea.y;
import ea.z0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends z0 implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f2573j = new c();
    public static final y k;

    static {
        l lVar = l.f2578j;
        int i10 = ja.y.f2441a;
        if (64 >= i10) {
            i10 = 64;
        }
        k = y.limitedParallelism$default(lVar, f0.Z(i10, 12, "kotlinx.coroutines.io.parallelism"), null, 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        k.dispatch(jVar, runnable);
    }

    @Override // ea.y
    public final void dispatchYield(i9.j jVar, Runnable runnable) {
        k.dispatchYield(jVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(i9.k.f2339j, runnable);
    }

    @Override // ea.y
    public final y limitedParallelism(int i10, String str) {
        return l.f2578j.limitedParallelism(i10, str);
    }

    @Override // ea.y
    public final String toString() {
        return "Dispatchers.IO";
    }
}
