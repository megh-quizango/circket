package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f592j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ AudioSink.AudioTrackConfig l;

    public /* synthetic */ t(AnalyticsListener.EventTime eventTime, AudioSink.AudioTrackConfig audioTrackConfig, int i10) {
        this.f592j = i10;
        this.k = eventTime;
        this.l = audioTrackConfig;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f592j) {
            case 0:
                ((AnalyticsListener) obj).onAudioTrackInitialized(this.k, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onAudioTrackReleased(this.k, this.l);
                break;
        }
    }
}
