package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.preload.PreCacheHelper;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Consumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f706j;
    public final /* synthetic */ PreCacheHelper.DownloadCallback k;
    public final /* synthetic */ IOException l;

    public /* synthetic */ m(PreCacheHelper.DownloadCallback downloadCallback, IOException iOException, int i10) {
        this.f706j = i10;
        this.k = downloadCallback;
        this.l = iOException;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f706j) {
            case 0:
                this.k.lambda$onDownloadStopped$2(this.l, (PreCacheHelper.Listener) obj);
                break;
            default:
                this.k.lambda$onPrepareError$1(this.l, (PreCacheHelper.Listener) obj);
                break;
        }
    }
}
