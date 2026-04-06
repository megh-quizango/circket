package l3;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TaskCompletionSource f2553j;

    public h() {
        this.f2553j = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            TaskCompletionSource taskCompletionSource = this.f2553j;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(e);
            }
        }
    }

    public h(@Nullable TaskCompletionSource taskCompletionSource) {
        this.f2553j = taskCompletionSource;
    }
}
