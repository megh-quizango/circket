package o0;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2720j = 0;

    public /* synthetic */ a(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.f2720j) {
            case 0:
                Process.setThreadPriority(9);
                super.run();
                break;
            default:
                super.run();
                break;
        }
    }

    public /* synthetic */ a(String str, Runnable runnable) {
        super(runnable, str);
    }
}
