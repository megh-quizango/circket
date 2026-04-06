package androidx.media3.exoplayer.video;

import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f734j = 0;
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher k;
    public final /* synthetic */ long l;
    public final /* synthetic */ int m;

    public /* synthetic */ i(VideoRendererEventListener.EventDispatcher eventDispatcher, int i10, long j10) {
        this.k = eventDispatcher;
        this.m = i10;
        this.l = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f734j) {
            case 0:
                this.k.lambda$droppedFrames$3(this.m, this.l);
                break;
            default:
                this.k.lambda$reportVideoFrameProcessingOffset$4(this.l, this.m);
                break;
        }
    }

    public /* synthetic */ i(VideoRendererEventListener.EventDispatcher eventDispatcher, long j10, int i10) {
        this.k = eventDispatcher;
        this.l = j10;
        this.m = i10;
    }
}
