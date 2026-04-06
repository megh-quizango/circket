package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f574j;
    public final /* synthetic */ AnalyticsListener.EventTime k;

    public /* synthetic */ b(AnalyticsListener.EventTime eventTime, int i10) {
        this.f574j = i10;
        this.k = eventTime;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f574j) {
            case 0:
                ((AnalyticsListener) obj).onPlayerReleased(this.k);
                break;
            case 1:
                ((AnalyticsListener) obj).onDrmKeysRemoved(this.k);
                break;
            case 2:
                ((AnalyticsListener) obj).onDrmKeysRestored(this.k);
                break;
            case 3:
                ((AnalyticsListener) obj).onSeekStarted(this.k);
                break;
            default:
                ((AnalyticsListener) obj).onDrmSessionReleased(this.k);
                break;
        }
    }
}
