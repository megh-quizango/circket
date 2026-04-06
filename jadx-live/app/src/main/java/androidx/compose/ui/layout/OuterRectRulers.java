package androidx.compose.ui.layout;

import androidx.compose.ui.layout.HorizontalRuler;
import androidx.compose.ui.layout.VerticalRuler;
import e9.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class OuterRectRulers implements RectRulers {
    private final HorizontalRuler bottom;
    private final VerticalRuler left;
    private final VerticalRuler right;
    private final RectRulers[] rulers;
    private final HorizontalRuler top;

    public OuterRectRulers(RectRulers[] rectRulersArr) {
        this.rulers = rectRulersArr;
        VerticalRuler.Companion companion = VerticalRuler.Companion;
        int length = rectRulersArr.length;
        VerticalRuler[] verticalRulerArr = new VerticalRuler[length];
        for (int i10 = 0; i10 < length; i10++) {
            verticalRulerArr[i10] = this.rulers[i10].getLeft();
        }
        this.left = companion.minOf(verticalRulerArr);
        HorizontalRuler.Companion companion2 = HorizontalRuler.Companion;
        int length2 = this.rulers.length;
        HorizontalRuler[] horizontalRulerArr = new HorizontalRuler[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            horizontalRulerArr[i11] = this.rulers[i11].getTop();
        }
        this.top = companion2.minOf(horizontalRulerArr);
        VerticalRuler.Companion companion3 = VerticalRuler.Companion;
        int length3 = this.rulers.length;
        VerticalRuler[] verticalRulerArr2 = new VerticalRuler[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            verticalRulerArr2[i12] = this.rulers[i12].getRight();
        }
        this.right = companion3.maxOf(verticalRulerArr2);
        HorizontalRuler.Companion companion4 = HorizontalRuler.Companion;
        int length4 = this.rulers.length;
        HorizontalRuler[] horizontalRulerArr2 = new HorizontalRuler[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            horizontalRulerArr2[i13] = this.rulers[i13].getBottom();
        }
        this.bottom = companion4.maxOf(horizontalRulerArr2);
    }

    @Override // androidx.compose.ui.layout.RectRulers
    public HorizontalRuler getBottom() {
        return this.bottom;
    }

    @Override // androidx.compose.ui.layout.RectRulers
    public VerticalRuler getLeft() {
        return this.left;
    }

    @Override // androidx.compose.ui.layout.RectRulers
    public VerticalRuler getRight() {
        return this.right;
    }

    @Override // androidx.compose.ui.layout.RectRulers
    public HorizontalRuler getTop() {
        return this.top;
    }

    public String toString() {
        return a0.G(this.rulers, "outermostOf(", 57);
    }
}
