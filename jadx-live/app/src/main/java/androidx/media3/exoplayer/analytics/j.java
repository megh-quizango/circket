package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f582j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ Exception l;

    public /* synthetic */ j(AnalyticsListener.EventTime eventTime, Exception exc, int i10) {
        this.f582j = i10;
        this.k = eventTime;
        this.l = exc;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f582j) {
            case 0:
                ((AnalyticsListener) obj).onVideoCodecError(this.k, this.l);
                break;
            case 1:
                ((AnalyticsListener) obj).onDrmSessionManagerError(this.k, this.l);
                break;
            case 2:
                ((AnalyticsListener) obj).onAudioCodecError(this.k, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onAudioSinkError(this.k, this.l);
                break;
        }
    }
}
