package androidx.media3.exoplayer.offline;

import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.offline.DownloadService;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f669j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f669j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f669j) {
            case 0:
                ((DownloadService.DownloadManagerHelper) this.k).lambda$attachService$0((DownloadService) this.l);
                break;
            case 1:
                ((DownloadHelper) this.k).lambda$onMediaPreparationFailed$3((IOException) this.l);
                break;
            default:
                ((DownloadHelper) this.k).lambda$prepare$1((DownloadHelper.Callback) this.l);
                break;
        }
    }
}
