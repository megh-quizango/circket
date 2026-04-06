package l0;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2486j;
    public final Runnable k;

    public /* synthetic */ a(Runnable runnable, int i10) {
        this.f2486j = i10;
        this.k = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2486j) {
            case 0:
                Process.setThreadPriority(10);
                this.k.run();
                break;
            default:
                try {
                    this.k.run();
                } catch (Exception e) {
                    pa.e.w("Executor", "Background execution failure.", e);
                    return;
                }
                break;
        }
    }
}
