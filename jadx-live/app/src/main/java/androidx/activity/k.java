package androidx.activity;

import androidx.activity.ComponentActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f193j;
    public final /* synthetic */ Object k;

    public /* synthetic */ k(Object obj, int i10) {
        this.f193j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f193j) {
            case 0:
                ComponentActivity.ReportFullyDrawnExecutorImpl.execute$lambda$0((ComponentActivity.ReportFullyDrawnExecutorImpl) this.k);
                break;
            case 1:
                super/*android.app.Dialog*/.onBackPressed();
                break;
            default:
                FullyDrawnReporter.reportRunnable$lambda$0((FullyDrawnReporter) this.k);
                break;
        }
    }
}
