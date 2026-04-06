package androidx.media3.exoplayer;

import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements o3.a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f649j;
    public final /* synthetic */ BandwidthMeter k;

    public /* synthetic */ j(BandwidthMeter bandwidthMeter, int i10) {
        this.f649j = i10;
        this.k = bandwidthMeter;
    }

    @Override // o3.a0
    public final Object get() {
        switch (this.f649j) {
            case 0:
                return ExoPlayer.Builder.lambda$setBandwidthMeter$20(this.k);
            default:
                return ExoPlayer.Builder.lambda$new$12(this.k);
        }
    }
}
