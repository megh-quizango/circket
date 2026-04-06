package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.AudioRendererEventListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f601j;
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher k;
    public final /* synthetic */ Exception l;

    public /* synthetic */ e(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc, int i10) {
        this.f601j = i10;
        this.k = eventDispatcher;
        this.l = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f601j) {
            case 0:
                this.k.lambda$audioCodecError$9(this.l);
                break;
            default:
                this.k.lambda$audioSinkError$8(this.l);
                break;
        }
    }
}
