package androidx.media3.exoplayer;

import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.StreamVolumeManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements o3.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f714a;
    public final /* synthetic */ int b;

    public /* synthetic */ t(int i10, int i11) {
        this.f714a = i11;
        this.b = i10;
    }

    @Override // o3.l
    public final Object apply(Object obj) {
        switch (this.f714a) {
            case 0:
                return ExoPlayerImpl.lambda$setAudioSessionId$13(this.b, (Integer) obj);
            case 1:
                return ExoPlayerImpl.ComponentListener.lambda$onAudioSessionIdChanged$2(this.b, (Integer) obj);
            case 2:
                return ExoPlayerImpl.ComponentListener.lambda$onAudioSessionIdChanged$3(this.b, (Integer) obj);
            case 3:
                return StreamVolumeManager.lambda$setVolume$3(this.b, (StreamVolumeManager.StreamVolumeState) obj);
            default:
                return StreamVolumeManager.lambda$setStreamType$1(this.b, (StreamVolumeManager.StreamVolumeState) obj);
        }
    }
}
