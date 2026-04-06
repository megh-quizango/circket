package androidx.media3.extractor.text.ttml;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class TtmlRegion {
    public final float height;
    public final String id;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final float textSize;
    public final int textSizeType;
    public final int verticalType;
    public final float width;

    public TtmlRegion(String str) {
        this(str, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE);
    }

    public TtmlRegion(String str, float f, float f8, int i10, int i11, float f10, float f11, int i12, float f12, int i13) {
        this.id = str;
        this.position = f;
        this.line = f8;
        this.lineType = i10;
        this.lineAnchor = i11;
        this.width = f10;
        this.height = f11;
        this.textSizeType = i12;
        this.textSize = f12;
        this.verticalType = i13;
    }
}
