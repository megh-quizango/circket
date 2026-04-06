package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.preload.RankingDataComparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements ListenerSet.Event, RankingDataComparator.InvalidationListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f697j;
    public final /* synthetic */ Object k;

    public /* synthetic */ c(Object obj, int i10) {
        this.f697j = i10;
        this.k = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f697j) {
            case 0:
                ((PreloadManagerListener) obj).onError((PreloadException) this.k);
                break;
            default:
                ((PreloadManagerListener) obj).onError((PreloadException) this.k);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.source.preload.RankingDataComparator.InvalidationListener
    public void onRankingDataComparatorInvalidated() {
        ((BasePreloadManager) this.k).invalidate();
    }
}
