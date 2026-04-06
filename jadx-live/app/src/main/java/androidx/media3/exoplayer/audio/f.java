package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.source.preload.PreCacheHelper;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f602j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Object l;

    public /* synthetic */ f(int i10, Object obj, boolean z10) {
        this.f602j = i10;
        this.l = obj;
        this.k = z10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f602j) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.l).lambda$skipSilenceEnabledChanged$7(this.k);
                break;
            case 1:
                ((DownloadHelper) this.l).lambda$onMediaPrepared$2(this.k);
                break;
            default:
                ((PreCacheHelper) this.l).lambda$release$2(this.k);
                break;
        }
    }
}
