package androidx.media3.exoplayer;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements o3.a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f647j;
    public final /* synthetic */ MediaSource.Factory k;

    public /* synthetic */ i(MediaSource.Factory factory, int i10) {
        this.f647j = i10;
        this.k = factory;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f647j) {
            case 0:
                return ExoPlayer.Builder.lambda$new$7(this.k);
            case 1:
                return ExoPlayer.Builder.lambda$new$9(this.k);
            case 2:
                return ExoPlayer.Builder.lambda$new$5(this.k);
            default:
                return ExoPlayer.Builder.lambda$setMediaSourceFactory$17(this.k);
        }
    }
}
