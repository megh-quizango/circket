package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f577j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ boolean l;

    public /* synthetic */ e(AnalyticsListener.EventTime eventTime, int i10, boolean z10) {
        this.f577j = i10;
        this.k = eventTime;
        this.l = z10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f577j) {
            case 0:
                DefaultAnalyticsCollector.lambda$onIsLoadingChanged$35(this.k, this.l, (AnalyticsListener) obj);
                break;
            case 1:
                ((AnalyticsListener) obj).onSkipSilenceEnabledChanged(this.k, this.l);
                break;
            case 2:
                ((AnalyticsListener) obj).onIsPlayingChanged(this.k, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onShuffleModeChanged(this.k, this.l);
                break;
        }
    }
}
