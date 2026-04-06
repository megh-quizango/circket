package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f597j;
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher k;
    public final /* synthetic */ DecoderCounters l;

    public /* synthetic */ a(AudioRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters, int i10) {
        this.f597j = i10;
        this.k = eventDispatcher;
        this.l = decoderCounters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f597j) {
            case 0:
                this.k.lambda$enabled$0(this.l);
                break;
            default:
                this.k.lambda$disabled$6(this.l);
                break;
        }
    }
}
