package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.preload.PreCacheHelper;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f708j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ o(int i10, Object obj, Object obj2) {
        this.f708j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f708j) {
            case 0:
                ((PreCacheHelper.DownloadCallback) this.k).lambda$notifyListeners$6((Consumer) this.l);
                break;
            default:
                ((PreloadMediaSource) this.k).lambda$onChildSourceInfoRefreshed$2((Timeline) this.l);
                break;
        }
    }
}
