package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f584j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ int l;
    public final /* synthetic */ boolean m;

    public /* synthetic */ l(AnalyticsListener.EventTime eventTime, int i10, int i11, boolean z10) {
        this.f584j = i11;
        this.k = eventTime;
        this.m = z10;
        this.l = i10;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f584j) {
            case 0:
                ((AnalyticsListener) obj).onPlayerStateChanged(this.k, this.m, this.l);
                break;
            case 1:
                ((AnalyticsListener) obj).onDeviceVolumeChanged(this.k, this.l, this.m);
                break;
            default:
                ((AnalyticsListener) obj).onPlayWhenReadyChanged(this.k, this.m, this.l);
                break;
        }
    }

    public /* synthetic */ l(AnalyticsListener.EventTime eventTime, int i10, boolean z10) {
        this.f584j = 1;
        this.k = eventTime;
        this.l = i10;
        this.m = z10;
    }
}
