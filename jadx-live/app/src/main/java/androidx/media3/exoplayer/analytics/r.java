package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f590j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ LoadEventInfo l;
    public final /* synthetic */ MediaLoadData m;

    public /* synthetic */ r(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i10) {
        this.f590j = i10;
        this.k = eventTime;
        this.l = loadEventInfo;
        this.m = mediaLoadData;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f590j) {
            case 0:
                ((AnalyticsListener) obj).onLoadCanceled(this.k, this.l, this.m);
                break;
            default:
                ((AnalyticsListener) obj).onLoadCompleted(this.k, this.l, this.m);
                break;
        }
    }
}
