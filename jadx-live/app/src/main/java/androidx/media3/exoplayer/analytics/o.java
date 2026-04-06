package androidx.media3.exoplayer.analytics;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f587j;
    public final /* synthetic */ AnalyticsListener.EventTime k;
    public final /* synthetic */ PlaybackException l;

    public /* synthetic */ o(AnalyticsListener.EventTime eventTime, PlaybackException playbackException, int i10) {
        this.f587j = i10;
        this.k = eventTime;
        this.l = playbackException;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f587j) {
            case 0:
                ((AnalyticsListener) obj).onPlayerErrorChanged(this.k, this.l);
                break;
            default:
                ((AnalyticsListener) obj).onPlayerError(this.k, this.l);
                break;
        }
    }
}
