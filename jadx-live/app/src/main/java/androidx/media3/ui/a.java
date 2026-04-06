package androidx.media3.ui;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f753j;
    public final /* synthetic */ View k;

    public /* synthetic */ a(View view, int i10) {
        this.f753j = i10;
        this.k = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f753j) {
            case 0:
                ((DefaultTimeBar) this.k).lambda$new$0();
                break;
            case 1:
                ((PlayerControlView) this.k).updateProgress();
                break;
            default:
                ((PlayerView) this.k).invalidate();
                break;
        }
    }
}
