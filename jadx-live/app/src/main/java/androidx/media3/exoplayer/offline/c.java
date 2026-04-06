package androidx.media3.exoplayer.offline;

import android.os.Handler;
import android.os.Message;
import androidx.media3.exoplayer.offline.DownloadHelper;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f668j;
    public final /* synthetic */ Object k;

    public /* synthetic */ c(Object obj, int i10) {
        this.f668j = i10;
        this.k = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f668j) {
            case 0:
                return ((DownloadHelper.MediaPreparer) this.k).handleDownloadHelperCallbackMessage(message);
            default:
                return ((DownloadManager) this.k).handleMainMessage(message);
        }
    }
}
