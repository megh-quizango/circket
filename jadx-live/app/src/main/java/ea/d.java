package ea;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends a {
    public final Thread m;
    public final v0 n;

    public d(i9.j jVar, Thread thread, v0 v0Var) {
        super(jVar, true, true);
        this.m = thread;
        this.n = v0Var;
    }

    @Override // ea.n1
    public final void t(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.m;
        if (kotlin.jvm.internal.s.b(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
