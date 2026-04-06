package androidx.media3.common;

import androidx.media3.common.SimpleBasePlayer;
import o3.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f548j;
    public final /* synthetic */ SimpleBasePlayer.State k;
    public final /* synthetic */ boolean l;

    public /* synthetic */ h(SimpleBasePlayer.State state, boolean z10, int i10) {
        this.f548j = i10;
        this.k = state;
        this.l = z10;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f548j) {
            case 0:
                return SimpleBasePlayer.lambda$setPlayWhenReady$1(this.k, this.l);
            case 1:
                return SimpleBasePlayer.lambda$setShuffleModeEnabled$9(this.k, this.l);
            case 2:
                return SimpleBasePlayer.lambda$setDeviceMuted$30(this.k, this.l);
            default:
                return SimpleBasePlayer.lambda$setDeviceMuted$31(this.k, this.l);
        }
    }
}
