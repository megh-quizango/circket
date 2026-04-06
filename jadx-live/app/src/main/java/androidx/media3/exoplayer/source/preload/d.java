package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements ListenerSet.Event {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f698j;
    public final /* synthetic */ BasePreloadManager.MediaSourceHolder k;

    public /* synthetic */ d(BasePreloadManager.MediaSourceHolder mediaSourceHolder, int i10) {
        this.f698j = i10;
        this.k = mediaSourceHolder;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f698j) {
            case 0:
                BasePreloadManager.lambda$onCompleted$0(this.k, (PreloadManagerListener) obj);
                break;
            default:
                BasePreloadManager.lambda$onCompleted$2(this.k, (PreloadManagerListener) obj);
                break;
        }
    }
}
