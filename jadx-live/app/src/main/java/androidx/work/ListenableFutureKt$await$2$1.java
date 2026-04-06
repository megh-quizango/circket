package androidx.work;

import com.bumptech.glide.d;
import d9.u;
import ea.i;
import java.util.concurrent.CancellationException;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class ListenableFutureKt$await$2$1 implements Runnable {
    final /* synthetic */ i $cancellableContinuation;
    final /* synthetic */ f0 $this_await;

    public ListenableFutureKt$await$2$1(i iVar, f0 f0Var) {
        this.$cancellableContinuation = iVar;
        this.$this_await = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            i iVar = this.$cancellableContinuation;
            int i10 = u.f1836j;
            iVar.resumeWith(this.$this_await.get());
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                this.$cancellableContinuation.g(cause);
                return;
            }
            i iVar2 = this.$cancellableContinuation;
            int i11 = u.f1836j;
            iVar2.resumeWith(d.D(cause));
        }
    }
}
