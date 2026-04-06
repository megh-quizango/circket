package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.preload.PreCacheHelper;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements Consumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f707j;
    public final /* synthetic */ PreCacheHelper.DownloadCallback k;
    public final /* synthetic */ Object l;

    public /* synthetic */ n(PreCacheHelper.DownloadCallback downloadCallback, Object obj, int i10) {
        this.f707j = i10;
        this.k = downloadCallback;
        this.l = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f707j) {
            case 0:
                this.k.lambda$onPrepared$0((MediaItem) this.l, (PreCacheHelper.Listener) obj);
                break;
            default:
                this.k.lambda$onDownloadProgress$4((PreCacheHelper.Task) this.l, (PreCacheHelper.Listener) obj);
                break;
        }
    }
}
