package u3;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements f0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b0 f3767j = new b0();
    public static final e0 k = new e0(b0.class);

    @Override // u3.f0
    public final void addListener(Runnable runnable, Executor executor) {
        com.bumptech.glide.d.v(runnable, "Runnable was null.");
        com.bumptech.glide.d.v(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            k.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return androidx.compose.foundation.b.w(new StringBuilder(), super.toString(), "[status=SUCCESS, result=[null]]");
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        return null;
    }
}
