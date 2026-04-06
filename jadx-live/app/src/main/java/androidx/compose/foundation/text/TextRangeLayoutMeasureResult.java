package androidx.compose.foundation.text;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class TextRangeLayoutMeasureResult {
    public static final int $stable = 0;
    private final int height;
    private final s9.a place;
    private final int width;

    public TextRangeLayoutMeasureResult(int i10, int i11, s9.a aVar) {
        this.width = i10;
        this.height = i11;
        this.place = aVar;
    }

    public final int getHeight() {
        return this.height;
    }

    public final s9.a getPlace() {
        return this.place;
    }

    public final int getWidth() {
        return this.width;
    }
}
