package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Format;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f591j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ Format l;
    public final /* synthetic */ DecoderReuseEvaluation m;

    public /* synthetic */ s(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, int i10) {
        this.f591j = i10;
        this.k = eventTime;
        this.l = format;
        this.m = decoderReuseEvaluation;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f591j) {
            case 0:
                ((AnalyticsListener) obj).onVideoInputFormatChanged(this.k, this.l, this.m);
                break;
            default:
                ((AnalyticsListener) obj).onAudioInputFormatChanged(this.k, this.l, this.m);
                break;
        }
    }
}
