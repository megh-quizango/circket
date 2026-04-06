package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f603j;
    public final /* synthetic */ String k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;
    public final /* synthetic */ Object n;

    public /* synthetic */ g(Object obj, String str, long j10, long j11, int i10) {
        this.f603j = i10;
        this.n = obj;
        this.k = str;
        this.l = j10;
        this.m = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f603j) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.n).lambda$decoderInitialized$1(this.k, this.l, this.m);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.n).lambda$decoderInitialized$1(this.k, this.l, this.m);
                break;
        }
    }
}
