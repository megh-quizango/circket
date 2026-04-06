package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f216j;
    public final /* synthetic */ EngagementSignalsCallback k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Bundle m;

    public /* synthetic */ c(EngagementSignalsCallback engagementSignalsCallback, int i10, Bundle bundle, int i11) {
        this.f216j = i11;
        this.k = engagementSignalsCallback;
        this.l = i10;
        this.m = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f216j) {
            case 0:
                this.k.onGreatestScrollPercentageIncreased(this.l, this.m);
                break;
            default:
                this.k.onGreatestScrollPercentageIncreased(this.l, this.m);
                break;
        }
    }
}
