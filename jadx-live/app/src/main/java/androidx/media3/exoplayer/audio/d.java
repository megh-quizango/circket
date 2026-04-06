package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f600j;
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher k;
    public final /* synthetic */ AudioSink.AudioTrackConfig l;

    public /* synthetic */ d(AudioRendererEventListener.EventDispatcher eventDispatcher, AudioSink.AudioTrackConfig audioTrackConfig, int i10) {
        this.f600j = i10;
        this.k = eventDispatcher;
        this.l = audioTrackConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f600j) {
            case 0:
                this.k.lambda$audioTrackInitialized$10(this.l);
                break;
            default:
                this.k.lambda$audioTrackReleased$11(this.l);
                break;
        }
    }
}
