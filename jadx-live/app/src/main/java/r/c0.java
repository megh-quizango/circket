package r;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends FutureTask {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d0 f2999j;

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        try {
            if (isCancelled()) {
                return;
            }
            try {
                d0 d0Var = this.f2999j;
                b0 b0Var = (b0) get();
                Executor executor = d0.e;
                d0Var.d(b0Var);
            } catch (InterruptedException | ExecutionException e) {
                d0 d0Var2 = this.f2999j;
                b0 b0Var2 = new b0(e);
                Executor executor2 = d0.e;
                d0Var2.d(b0Var2);
            }
        } finally {
            this.f2999j = null;
        }
    }
}
