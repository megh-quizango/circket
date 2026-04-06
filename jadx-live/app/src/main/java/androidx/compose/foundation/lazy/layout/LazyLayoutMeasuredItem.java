package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface LazyLayoutMeasuredItem {
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    long mo804getConstraintsmsEJaDk();

    int getIndex();

    Object getKey();

    int getLane();

    int getMainAxisSizeWithSpacings();

    boolean getNonScrollableItem();

    /* JADX INFO: renamed from: getOffset-Bjo55l4 */
    long mo805getOffsetBjo55l4(int i10);

    Object getParentData(int i10);

    int getPlaceablesCount();

    int getSpan();

    boolean isVertical();

    void position(int i10, int i11, int i12, int i13);

    void setNonScrollableItem(boolean z10);
}
