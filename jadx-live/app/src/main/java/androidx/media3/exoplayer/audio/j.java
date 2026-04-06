package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import androidx.media3.exoplayer.CodecParameters;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioTrackAudioOutput;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f606j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ j(int i10, Object obj, Object obj2) {
        this.f606j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f606j) {
            case 0:
                ((AudioTrackAudioOutput.OnRoutingChangedListenerApi24) this.k).lambda$onRoutingChanged$0((AudioDeviceInfo) this.l);
                break;
            case 1:
                ((AudioTrackAudioOutput.OnRoutingChangedListenerApi24) this.k).lambda$onRoutingChanged$1((AudioRouting) this.l);
                break;
            case 2:
                ((AudioRendererEventListener.EventDispatcher) this.k).lambda$audioCodecParametersChanged$13((CodecParameters) this.l);
                break;
            default:
                ((AudioRendererEventListener.EventDispatcher) this.k).lambda$decoderReleased$5((String) this.l);
                break;
        }
    }
}
