package androidx.media3.extractor;

import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import o3.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f744j;

    public /* synthetic */ b(int i10) {
        this.f744j = i10;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        switch (this.f744j) {
            case 0:
                return GaplessInfoHolder.lambda$setFromMetadata$0((CommentFrame) obj);
            case 1:
                return GaplessInfoHolder.lambda$setFromMetadata$1((InternalFrame) obj);
            case 2:
                return Mp3Extractor.lambda$getId3TlenUs$2((TextInformationFrame) obj);
            case 3:
                return Mp4Extractor.lambda$maybeSetDefaultSampleOffsetForAuxiliaryTracks$4((MdtaMetadataEntry) obj);
            case 4:
                return Mp4Extractor.lambda$shouldSeekToAxteAtom$3((MdtaMetadataEntry) obj);
            default:
                return Mp4Extractor.lambda$getAuxiliaryTrackTypesForAuxiliaryTracks$5((MdtaMetadataEntry) obj);
        }
    }
}
