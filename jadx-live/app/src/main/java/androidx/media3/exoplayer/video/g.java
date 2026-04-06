package androidx.media3.exoplayer.video;

import androidx.media3.exoplayer.video.VideoSink;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f733j;
    public final /* synthetic */ VideoSink.Listener k;

    public /* synthetic */ g(VideoSink.Listener listener, int i10) {
        this.f733j = i10;
        this.k = listener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f733j) {
            case 0:
                this.k.onFrameDropped();
                break;
            case 1:
                this.k.onFirstFrameRendered();
                break;
            default:
                this.k.onFrameAvailableForRendering();
                break;
        }
    }
}
