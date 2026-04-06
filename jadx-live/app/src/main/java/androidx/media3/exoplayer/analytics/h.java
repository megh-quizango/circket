package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f580j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;
    public final /* synthetic */ long n;

    public /* synthetic */ h(AnalyticsListener.EventTime eventTime, int i10, long j10, long j11, int i11) {
        this.f580j = i11;
        this.k = eventTime;
        this.l = i10;
        this.m = j10;
        this.n = j11;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f580j) {
            case 0:
                ((AnalyticsListener) obj).onBandwidthEstimate(this.k, this.l, this.m, this.n);
                break;
            default:
                ((AnalyticsListener) obj).onAudioUnderrun(this.k, this.l, this.m, this.n);
                break;
        }
    }
}
