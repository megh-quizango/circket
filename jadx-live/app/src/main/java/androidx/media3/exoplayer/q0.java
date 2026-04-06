package androidx.media3.exoplayer;

import androidx.media3.exoplayer.StreamVolumeManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q0 implements o3.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f674a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;

    public /* synthetic */ q0(Object obj, int i10, int i11) {
        this.f674a = i11;
        this.b = obj;
        this.c = i10;
    }

    @Override // o3.l
    public final Object apply(Object obj) {
        switch (this.f674a) {
            case 0:
                return ((StreamVolumeManager) this.b).lambda$increaseVolume$6(this.c, (StreamVolumeManager.StreamVolumeState) obj);
            case 1:
                return ((StreamVolumeManager) this.b).lambda$decreaseVolume$8(this.c, (StreamVolumeManager.StreamVolumeState) obj);
            case 2:
                return ((StreamVolumeManager) this.b).lambda$setStreamType$2(this.c, (StreamVolumeManager.StreamVolumeState) obj);
            default:
                return ((ExoPlayerImpl) this.b).lambda$setAudioSessionId$14(this.c, (Integer) obj);
        }
    }
}
