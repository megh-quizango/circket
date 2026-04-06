package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f575j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ DecoderCounters l;

    public /* synthetic */ c(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters, int i10) {
        this.f575j = i10;
        this.k = eventTime;
        this.l = decoderCounters;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f575j) {
            case 0:
                ((AnalyticsListener) obj).onAudioEnabled(this.k, this.l);
                break;
            case 1:
                ((AnalyticsListener) obj).onAudioDisabled(this.k, this.l);
                break;
            case 2:
                ((AnalyticsListener) obj).onVideoDisabled(this.k, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onVideoEnabled(this.k, this.l);
                break;
        }
    }
}
