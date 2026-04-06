package androidx.media3.exoplayer.video;

import androidx.media3.common.Format;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.VideoSink;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f732j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i10) {
        this.f732j = i10;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f732j) {
            case 0:
                ((PlaybackVideoGraphWrapper.InputVideoSink) this.k).lambda$onError$1((VideoSink.Listener) this.l, (VideoFrameProcessingException) this.m);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.k).lambda$inputFormatChanged$2((Format) this.l, (DecoderReuseEvaluation) this.m);
                break;
        }
    }
}
