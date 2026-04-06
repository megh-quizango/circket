package androidx.media3.exoplayer;

import androidx.media3.common.util.BackgroundThreadStateHandler;
import androidx.media3.common.util.HandlerWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f614j;
    public final /* synthetic */ Object k;

    public /* synthetic */ d(Object obj, int i10) {
        this.f614j = i10;
        this.k = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f614j) {
            case 0:
                ((BackgroundThreadStateHandler) this.k).runInBackground(runnable);
                break;
            default:
                ((HandlerWrapper) this.k).post(runnable);
                break;
        }
    }
}
