package androidx.compose.foundation.shape;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class CutCornerShape extends CornerBasedShape {
    public static final int $stable = 0;

    public CutCornerShape(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        super(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public Outline mo963createOutlineLjSzlW0(long j10, float f, float f8, float f10, float f11, LayoutDirection layoutDirection) {
        if (f + f8 + f11 + f10 == 0.0f) {
            return new Outline.Rectangle(SizeKt.m3978toRectuvyYCjk(j10));
        }
        Path Path = AndroidPath_androidKt.Path();
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f12 = layoutDirection == layoutDirection2 ? f : f8;
        Path.moveTo(0.0f, f12);
        Path.lineTo(f12, 0.0f);
        if (layoutDirection == layoutDirection2) {
            f = f8;
        }
        Path.lineTo(Size.m3957getWidthimpl(j10) - f, 0.0f);
        Path.lineTo(Size.m3957getWidthimpl(j10), f);
        float f13 = layoutDirection == layoutDirection2 ? f10 : f11;
        Path.lineTo(Size.m3957getWidthimpl(j10), Size.m3954getHeightimpl(j10) - f13);
        Path.lineTo(Size.m3957getWidthimpl(j10) - f13, Size.m3954getHeightimpl(j10));
        if (layoutDirection == layoutDirection2) {
            f10 = f11;
        }
        Path.lineTo(f10, Size.m3954getHeightimpl(j10));
        Path.lineTo(0.0f, Size.m3954getHeightimpl(j10) - f10);
        Path.close();
        return new Outline.Generic(Path);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutCornerShape)) {
            return false;
        }
        CutCornerShape cutCornerShape = (CutCornerShape) obj;
        return s.b(getTopStart(), cutCornerShape.getTopStart()) && s.b(getTopEnd(), cutCornerShape.getTopEnd()) && s.b(getBottomEnd(), cutCornerShape.getBottomEnd()) && s.b(getBottomStart(), cutCornerShape.getBottomStart());
    }

    public int hashCode() {
        return getBottomStart().hashCode() + ((getBottomEnd().hashCode() + ((getTopEnd().hashCode() + (getTopStart().hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "CutCornerShape(topStart = " + getTopStart() + ", topEnd = " + getTopEnd() + ", bottomEnd = " + getBottomEnd() + ", bottomStart = " + getBottomStart() + ')';
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public CutCornerShape copy(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        return new CutCornerShape(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }
}
