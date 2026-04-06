package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.CodecParameters;
import androidx.media3.exoplayer.video.DefaultVideoSink;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.VideoSink;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f731j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ e(int i10, Object obj, Object obj2) {
        this.f731j = i10;
        this.l = obj;
        this.k = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f731j) {
            case 0:
                ((DefaultVideoSink.FrameRendererImpl) this.l).lambda$onVideoSizeChanged$0((VideoSize) this.k);
                break;
            case 1:
                ((VideoSink.Listener) this.l).onVideoSizeChanged((VideoSize) this.k);
                break;
            case 2:
                ((VideoRendererEventListener.EventDispatcher) this.l).lambda$decoderReleased$7((String) this.k);
                break;
            case 3:
                ((VideoRendererEventListener.EventDispatcher) this.l).lambda$videoSizeChanged$5((VideoSize) this.k);
                break;
            case 4:
                ((VideoRendererEventListener.EventDispatcher) this.l).lambda$videoCodecError$9((Exception) this.k);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.l).lambda$videoCodecParametersChanged$10((CodecParameters) this.k);
                break;
        }
    }
}
