package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f586j = 0;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ long l;
    public final /* synthetic */ int m;

    public /* synthetic */ n(AnalyticsListener.EventTime eventTime, int i10, long j10) {
        this.k = eventTime;
        this.m = i10;
        this.l = j10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f586j) {
            case 0:
                ((AnalyticsListener) obj).onDroppedVideoFrames(this.k, this.m, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onVideoFrameProcessingOffset(this.k, this.l, this.m);
                break;
        }
    }

    public /* synthetic */ n(AnalyticsListener.EventTime eventTime, long j10, int i10) {
        this.k = eventTime;
        this.l = j10;
        this.m = i10;
    }
}
