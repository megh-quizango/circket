package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f579j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ int l;

    public /* synthetic */ g(AnalyticsListener.EventTime eventTime, int i10, int i11) {
        this.f579j = i11;
        this.k = eventTime;
        this.l = i10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f579j) {
            case 0:
                ((AnalyticsListener) obj).onTimelineChanged(this.k, this.l);
                break;
            case 1:
                ((AnalyticsListener) obj).onPlaybackSuppressionReasonChanged(this.k, this.l);
                break;
            case 2:
                ((AnalyticsListener) obj).onDroppedSeeksWhileScrubbing(this.k, this.l);
                break;
            case 3:
                ((AnalyticsListener) obj).onPlaybackStateChanged(this.k, this.l);
                break;
            case 4:
                DefaultAnalyticsCollector.lambda$onDrmSessionAcquired$64(this.k, this.l, (AnalyticsListener) obj);
                break;
            case 5:
                ((AnalyticsListener) obj).onAudioSessionIdChanged(this.k, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onRepeatModeChanged(this.k, this.l);
                break;
        }
    }
}
