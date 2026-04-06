package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f594j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ v(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
        this.f594j = 0;
        this.k = eventTime;
        this.l = i10;
        this.m = positionInfo;
        this.n = positionInfo2;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((MediaSourceEventListener.EventDispatcher) this.k).lambda$loadStarted$0((LoadEventInfo) this.m, (MediaLoadData) this.n, this.l, (MediaSourceEventListener) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f594j) {
            case 0:
                DefaultAnalyticsCollector.lambda$onPositionDiscontinuity$46((AnalyticsListener.EventTime) this.k, this.l, (Player.PositionInfo) this.m, (Player.PositionInfo) this.n, (AnalyticsListener) obj);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onLoadStarted$26((AnalyticsListener.EventTime) this.k, (LoadEventInfo) this.m, (MediaLoadData) this.n, this.l, (AnalyticsListener) obj);
                break;
        }
    }

    public /* synthetic */ v(Object obj, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i10, int i11) {
        this.f594j = i11;
        this.k = obj;
        this.m = loadEventInfo;
        this.n = mediaLoadData;
        this.l = i10;
    }
}
