package androidx.media3.common;

import androidx.media3.common.SimpleBasePlayer;
import o3.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f545j;
    public final /* synthetic */ SimpleBasePlayer.State k;

    public /* synthetic */ e(SimpleBasePlayer.State state, int i10) {
        this.f545j = i10;
        this.k = state;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f545j) {
            case 0:
                return SimpleBasePlayer.lambda$unmute$18(this.k);
            case 1:
                return SimpleBasePlayer.lambda$mute$17(this.k);
            case 2:
                return SimpleBasePlayer.lambda$setVideoSurface$19(this.k);
            case 3:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$27(this.k);
            case 4:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$28(this.k);
            case 5:
                return SimpleBasePlayer.lambda$release$13(this.k);
            case 6:
                return SimpleBasePlayer.lambda$clearVideoOutput$23(this.k);
            case 7:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$26(this.k);
            case 8:
                return SimpleBasePlayer.lambda$prepare$7(this.k);
            default:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$29(this.k);
        }
    }
}
