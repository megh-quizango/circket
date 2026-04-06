package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f576j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ long l;

    public /* synthetic */ d(AnalyticsListener.EventTime eventTime, long j10, int i10) {
        this.f576j = i10;
        this.k = eventTime;
        this.l = j10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f576j) {
            case 0:
                ((AnalyticsListener) obj).onSeekForwardIncrementChanged(this.k, this.l);
                break;
            case 1:
                ((AnalyticsListener) obj).onAudioPositionAdvancing(this.k, this.l);
                break;
            case 2:
                ((AnalyticsListener) obj).onSeekBackIncrementChanged(this.k, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onMaxSeekToPreviousPositionChanged(this.k, this.l);
                break;
        }
    }
}
