package androidx.compose.foundation.shape;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public abstract class CornerBasedShape implements Shape {
    public static final int $stable = 0;
    private final CornerSize bottomEnd;
    private final CornerSize bottomStart;
    private final CornerSize topEnd;
    private final CornerSize topStart;

    public CornerBasedShape(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        this.topStart = cornerSize;
        this.topEnd = cornerSize2;
        this.bottomEnd = cornerSize3;
        this.bottomStart = cornerSize4;
    }

    public static /* synthetic */ CornerBasedShape copy$default(CornerBasedShape cornerBasedShape, CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i10 & 1) != 0) {
            cornerSize = cornerBasedShape.topStart;
        }
        if ((i10 & 2) != 0) {
            cornerSize2 = cornerBasedShape.topEnd;
        }
        if ((i10 & 4) != 0) {
            cornerSize3 = cornerBasedShape.bottomEnd;
        }
        if ((i10 & 8) != 0) {
            cornerSize4 = cornerBasedShape.bottomStart;
        }
        return cornerBasedShape.copy(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    public final CornerBasedShape copy(CornerSize cornerSize) {
        return copy(cornerSize, cornerSize, cornerSize, cornerSize);
    }

    public abstract CornerBasedShape copy(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4);

    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public abstract Outline mo963createOutlineLjSzlW0(long j10, float f, float f8, float f10, float f11, LayoutDirection layoutDirection);

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final Outline mo282createOutlinePq9zytI(long j10, LayoutDirection layoutDirection, Density density) {
        float fMo971toPxTmRCtEA = this.topStart.mo971toPxTmRCtEA(j10, density);
        float fMo971toPxTmRCtEA2 = this.topEnd.mo971toPxTmRCtEA(j10, density);
        float fMo971toPxTmRCtEA3 = this.bottomEnd.mo971toPxTmRCtEA(j10, density);
        float fMo971toPxTmRCtEA4 = this.bottomStart.mo971toPxTmRCtEA(j10, density);
        float fM3956getMinDimensionimpl = Size.m3956getMinDimensionimpl(j10);
        float f = fMo971toPxTmRCtEA + fMo971toPxTmRCtEA4;
        if (f > fM3956getMinDimensionimpl) {
            float f8 = fM3956getMinDimensionimpl / f;
            fMo971toPxTmRCtEA *= f8;
            fMo971toPxTmRCtEA4 *= f8;
        }
        float f10 = fMo971toPxTmRCtEA2 + fMo971toPxTmRCtEA3;
        if (f10 > fM3956getMinDimensionimpl) {
            float f11 = fM3956getMinDimensionimpl / f10;
            fMo971toPxTmRCtEA2 *= f11;
            fMo971toPxTmRCtEA3 *= f11;
        }
        if (fMo971toPxTmRCtEA >= 0.0f && fMo971toPxTmRCtEA2 >= 0.0f && fMo971toPxTmRCtEA3 >= 0.0f && fMo971toPxTmRCtEA4 >= 0.0f) {
            return mo963createOutlineLjSzlW0(j10, fMo971toPxTmRCtEA, fMo971toPxTmRCtEA2, fMo971toPxTmRCtEA3, fMo971toPxTmRCtEA4, layoutDirection);
        }
        throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fMo971toPxTmRCtEA + ", topEnd = " + fMo971toPxTmRCtEA2 + ", bottomEnd = " + fMo971toPxTmRCtEA3 + ", bottomStart = " + fMo971toPxTmRCtEA4 + ")!").toString());
    }

    public final CornerSize getBottomEnd() {
        return this.bottomEnd;
    }

    public final CornerSize getBottomStart() {
        return this.bottomStart;
    }

    public final CornerSize getTopEnd() {
        return this.topEnd;
    }

    public final CornerSize getTopStart() {
        return this.topStart;
    }
}
