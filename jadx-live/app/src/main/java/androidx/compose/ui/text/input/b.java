package androidx.compose.ui.text.input;

import android.view.Choreographer;
import androidx.media3.common.SimpleBasePlayer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f445j;
    public final /* synthetic */ Object k;

    public /* synthetic */ b(Object obj, int i10) {
        this.f445j = i10;
        this.k = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f445j) {
            case 0:
                TextInputServiceAndroid_androidKt.asExecutor$lambda$2((Choreographer) this.k, runnable);
                break;
            default:
                ((SimpleBasePlayer) this.k).postOrRunOnApplicationHandler(runnable);
                break;
        }
    }
}
