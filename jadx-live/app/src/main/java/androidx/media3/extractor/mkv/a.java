package androidx.media3.extractor.mkv;

import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.text.SubtitleParser;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f745a;
    public final /* synthetic */ SubtitleParser.Factory b;

    public /* synthetic */ a(SubtitleParser.Factory factory, int i10) {
        this.f745a = i10;
        this.b = factory;
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public final Extractor[] createExtractors() {
        switch (this.f745a) {
            case 0:
                return MatroskaExtractor.lambda$newFactory$0(this.b);
            case 1:
                return FragmentedMp4Extractor.lambda$newFactory$0(this.b);
            default:
                return Mp4Extractor.lambda$newFactory$0(this.b);
        }
    }
}
