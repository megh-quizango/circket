package androidx.media3.exoplayer.hls;

import androidx.media3.extractor.metadata.id3.PrivFrame;
import o3.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f643j;

    public /* synthetic */ i(int i10) {
        this.f643j = i10;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        switch (this.f643j) {
            case 0:
                return HlsMediaChunk.lambda$peekId3PrivTimestamp$0((PrivFrame) obj);
            default:
                return DefaultHlsExtractorFactory.lambda$isFmp4Variant$0((HlsTrackMetadataEntry) obj);
        }
    }
}
