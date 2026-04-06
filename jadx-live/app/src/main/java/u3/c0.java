package u3;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f3769j;

    public c0(d0 d0Var) {
        this.f3769j = d0Var;
    }

    public static void a(c0 c0Var, Thread thread) {
        c0Var.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.f3769j.toString();
    }
}
