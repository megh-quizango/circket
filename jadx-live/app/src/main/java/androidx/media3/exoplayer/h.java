package androidx.media3.exoplayer;

import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements o3.a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f632j;
    public final /* synthetic */ RenderersFactory k;

    public /* synthetic */ h(RenderersFactory renderersFactory, int i10) {
        this.f632j = i10;
        this.k = renderersFactory;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f632j) {
            case 0:
                return ExoPlayer.Builder.lambda$setRenderersFactory$16(this.k);
            case 1:
                return ExoPlayer.Builder.lambda$new$6(this.k);
            case 2:
                return ExoPlayer.Builder.lambda$new$2(this.k);
            default:
                return ExoPlayer.Builder.lambda$new$8(this.k);
        }
    }
}
