package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f657a;
    public final /* synthetic */ MediaCodecAdapter.OnFrameRenderedListener b;
    public final /* synthetic */ MediaCodecAdapter c;

    public /* synthetic */ b(MediaCodecAdapter mediaCodecAdapter, MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, int i10) {
        this.f657a = i10;
        this.c = mediaCodecAdapter;
        this.b = onFrameRenderedListener;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
        switch (this.f657a) {
            case 0:
                ((AsynchronousMediaCodecAdapter) this.c).lambda$setOnFrameRenderedListener$1(this.b, mediaCodec, j10, j11);
                break;
            default:
                ((SynchronousMediaCodecAdapter) this.c).lambda$setOnFrameRenderedListener$0(this.b, mediaCodec, j10, j11);
                break;
        }
    }
}
