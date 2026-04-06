package androidx.media3.exoplayer;

import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements o3.a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f626j;
    public final /* synthetic */ LoadControl k;

    public /* synthetic */ e(LoadControl loadControl, int i10) {
        this.f626j = i10;
        this.k = loadControl;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f626j) {
            case 0:
                return ExoPlayer.Builder.lambda$setLoadControl$19(this.k);
            default:
                return ExoPlayer.Builder.lambda$new$11(this.k);
        }
    }
}
