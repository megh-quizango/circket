package androidx.media3.common;

import androidx.media3.common.SimpleBasePlayer;
import o3.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f550j;
    public final /* synthetic */ SimpleBasePlayer.State k;
    public final /* synthetic */ int l;

    public /* synthetic */ j(SimpleBasePlayer.State state, int i10, int i11) {
        this.f550j = i11;
        this.k = state;
        this.l = i10;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f550j) {
            case 0:
                return SimpleBasePlayer.lambda$setDeviceVolume$24(this.k, this.l);
            case 1:
                return SimpleBasePlayer.lambda$setDeviceVolume$25(this.k, this.l);
            default:
                return SimpleBasePlayer.lambda$setRepeatMode$8(this.k, this.l);
        }
    }
}
