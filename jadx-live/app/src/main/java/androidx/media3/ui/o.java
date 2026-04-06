package androidx.media3.ui;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements o3.o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f765j;

    public /* synthetic */ o(int i10) {
        this.f765j = i10;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        switch (this.f765j) {
            case 0:
                return SubtitleViewUtils.lambda$removeAllEmbeddedStyling$0(obj);
            default:
                return SubtitleViewUtils.lambda$removeEmbeddedFontSizes$1(obj);
        }
    }
}
