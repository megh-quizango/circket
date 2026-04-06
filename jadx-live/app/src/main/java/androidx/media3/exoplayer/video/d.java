package androidx.media3.exoplayer.video;

import androidx.media3.exoplayer.video.DefaultVideoSink;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f730j;
    public final /* synthetic */ DefaultVideoSink.FrameRendererImpl k;

    public /* synthetic */ d(DefaultVideoSink.FrameRendererImpl frameRendererImpl, int i10) {
        this.f730j = i10;
        this.k = frameRendererImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f730j) {
            case 0:
                this.k.lambda$renderFrame$1();
                break;
            default:
                this.k.lambda$dropFrame$2();
                break;
        }
    }
}
