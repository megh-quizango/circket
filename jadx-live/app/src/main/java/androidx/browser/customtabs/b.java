package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f215j;
    public final /* synthetic */ EngagementSignalsCallback k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Bundle m;

    public /* synthetic */ b(EngagementSignalsCallback engagementSignalsCallback, boolean z10, Bundle bundle, int i10) {
        this.f215j = i10;
        this.k = engagementSignalsCallback;
        this.l = z10;
        this.m = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f215j) {
            case 0:
                this.k.onSessionEnded(this.l, this.m);
                break;
            case 1:
                this.k.onVerticalScrollEvent(this.l, this.m);
                break;
            case 2:
                this.k.onVerticalScrollEvent(this.l, this.m);
                break;
            default:
                this.k.onSessionEnded(this.l, this.m);
                break;
        }
    }
}
