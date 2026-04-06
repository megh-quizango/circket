package androidx.media3.exoplayer.video;

import androidx.media3.exoplayer.video.VideoFrameReleaseHelper;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f729j;
    public final /* synthetic */ Object k;

    public /* synthetic */ c(Object obj, int i10) {
        this.f729j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f729j) {
            case 0:
                ((DefaultVideoSink) this.k).lambda$handleInputFrame$2();
                break;
            case 1:
                ((VideoFrameReleaseHelper.VSyncSamplerV33) this.k).lambda$onVsync$0();
                break;
            default:
                ((PlaybackVideoGraphWrapper) this.k).lambda$flush$1();
                break;
        }
    }
}
