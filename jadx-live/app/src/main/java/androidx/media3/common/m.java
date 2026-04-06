package androidx.media3.common;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.Size;
import o3.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f553j;
    public final /* synthetic */ SimpleBasePlayer.State k;
    public final /* synthetic */ Object l;

    public /* synthetic */ m(SimpleBasePlayer.State state, Object obj, int i10) {
        this.f553j = i10;
        this.k = state;
        this.l = obj;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f553j) {
            case 0:
                return SimpleBasePlayer.lambda$setVideoTextureView$22(this.k, (Size) this.l);
            case 1:
                return SimpleBasePlayer.lambda$setPlaylistMetadata$15(this.k, (MediaMetadata) this.l);
            case 2:
                return SimpleBasePlayer.lambda$setVideoSurfaceHolder$20(this.k, (SurfaceHolder) this.l);
            case 3:
                return SimpleBasePlayer.lambda$setVideoSurfaceView$21(this.k, (SurfaceView) this.l);
            case 4:
                return SimpleBasePlayer.lambda$setAudioAttributes$32(this.k, (AudioAttributes) this.l);
            case 5:
                return ((SimpleBasePlayer) this.l).lambda$stop$12(this.k);
            case 6:
                return SimpleBasePlayer.lambda$setPlaybackParameters$11(this.k, (PlaybackParameters) this.l);
            default:
                return SimpleBasePlayer.lambda$setTrackSelectionParameters$14(this.k, (TrackSelectionParameters) this.l);
        }
    }

    public /* synthetic */ m(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state) {
        this.f553j = 5;
        this.l = simpleBasePlayer;
        this.k = state;
    }
}
