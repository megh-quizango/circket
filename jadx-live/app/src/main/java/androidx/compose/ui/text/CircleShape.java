package androidx.compose.ui.text;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class CircleShape implements Shape {
    public static final CircleShape INSTANCE = new CircleShape();

    private CircleShape() {
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public Outline mo282createOutlinePq9zytI(long j10, LayoutDirection layoutDirection, Density density) {
        float fM3956getMinDimensionimpl = Size.m3956getMinDimensionimpl(j10) / 2.0f;
        long jM3842constructorimpl = CornerRadius.m3842constructorimpl((((long) Float.floatToRawIntBits(fM3956getMinDimensionimpl)) & 4294967295L) | (Float.floatToRawIntBits(fM3956getMinDimensionimpl) << 32));
        return new Outline.Rounded(RoundRectKt.m3940RoundRectZAM2FJo(SizeKt.m3978toRectuvyYCjk(j10), jM3842constructorimpl, jM3842constructorimpl, jM3842constructorimpl, jM3842constructorimpl));
    }
}
