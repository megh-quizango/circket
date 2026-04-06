package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f589j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ MediaLoadData l;

    public /* synthetic */ q(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData, int i10) {
        this.f589j = i10;
        this.k = eventTime;
        this.l = mediaLoadData;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f589j) {
            case 0:
                ((AnalyticsListener) obj).onDownstreamFormatChanged(this.k, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onUpstreamDiscarded(this.k, this.l);
                break;
        }
    }
}
