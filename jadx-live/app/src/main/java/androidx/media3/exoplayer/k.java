package androidx.media3.exoplayer;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.trackselection.TrackSelector;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements o3.a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f651j;
    public final /* synthetic */ TrackSelector k;

    public /* synthetic */ k(TrackSelector trackSelector, int i10) {
        this.f651j = i10;
        this.k = trackSelector;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f651j) {
            case 0:
                return ExoPlayer.Builder.lambda$new$10(this.k);
            default:
                return ExoPlayer.Builder.lambda$setTrackSelector$18(this.k);
        }
    }
}
