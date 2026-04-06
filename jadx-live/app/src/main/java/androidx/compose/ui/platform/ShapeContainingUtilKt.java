package androidx.compose.ui.platform;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeContainingUtilKt {
    private static final boolean cornersFit(RoundRect roundRect) {
        if (Float.intBitsToFloat((int) (roundRect.m3939getTopRightCornerRadiuskKHJgLs() >> 32)) + Float.intBitsToFloat((int) (roundRect.m3938getTopLeftCornerRadiuskKHJgLs() >> 32)) > roundRect.getWidth()) {
            return false;
        }
        if (Float.intBitsToFloat((int) (roundRect.m3937getBottomRightCornerRadiuskKHJgLs() >> 32)) + Float.intBitsToFloat((int) (roundRect.m3936getBottomLeftCornerRadiuskKHJgLs() >> 32)) > roundRect.getWidth()) {
            return false;
        }
        if (Float.intBitsToFloat((int) (roundRect.m3936getBottomLeftCornerRadiuskKHJgLs() & 4294967295L)) + Float.intBitsToFloat((int) (roundRect.m3938getTopLeftCornerRadiuskKHJgLs() & 4294967295L)) <= roundRect.getHeight()) {
            return Float.intBitsToFloat((int) (roundRect.m3937getBottomRightCornerRadiuskKHJgLs() & 4294967295L)) + Float.intBitsToFloat((int) (roundRect.m3939getTopRightCornerRadiuskKHJgLs() & 4294967295L)) <= roundRect.getHeight();
        }
        return false;
    }

    public static final boolean isInOutline(Outline outline, float f, float f8, Path path, Path path2) {
        if (outline instanceof Outline.Rectangle) {
            return isInRectangle(((Outline.Rectangle) outline).getRect(), f, f8);
        }
        if (outline instanceof Outline.Rounded) {
            return isInRoundedRect((Outline.Rounded) outline, f, f8, path, path2);
        }
        if (outline instanceof Outline.Generic) {
            return isInPath(((Outline.Generic) outline).getPath(), f, f8, path, path2);
        }
        throw new d9.o();
    }

    public static /* synthetic */ boolean isInOutline$default(Outline outline, float f, float f8, Path path, Path path2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            path = null;
        }
        if ((i10 & 16) != 0) {
            path2 = null;
        }
        return isInOutline(outline, f, f8, path, path2);
    }

    private static final boolean isInPath(Path path, float f, float f8, Path path2, Path path3) {
        Rect rect = new Rect(f - 0.005f, f8 - 0.005f, f + 0.005f, f8 + 0.005f);
        if (path2 == null) {
            path2 = AndroidPath_androidKt.Path();
        }
        Path.addRect$default(path2, rect, null, 2, null);
        if (path3 == null) {
            path3 = AndroidPath_androidKt.Path();
        }
        path3.mo4022opN5in7k0(path, path2, PathOperation.Companion.m4436getIntersectb3I0S0c());
        boolean zIsEmpty = path3.isEmpty();
        path3.reset();
        path2.reset();
        return !zIsEmpty;
    }

    private static final boolean isInRectangle(Rect rect, float f, float f8) {
        return rect.getLeft() <= f && f < rect.getRight() && rect.getTop() <= f8 && f8 < rect.getBottom();
    }

    private static final boolean isInRoundedRect(Outline.Rounded rounded, float f, float f8, Path path, Path path2) {
        RoundRect roundRect = rounded.getRoundRect();
        if (f < roundRect.getLeft() || f >= roundRect.getRight() || f8 < roundRect.getTop() || f8 >= roundRect.getBottom()) {
            return false;
        }
        if (!cornersFit(roundRect)) {
            Path Path = path2 == null ? AndroidPath_androidKt.Path() : path2;
            Path.addRoundRect$default(Path, roundRect, null, 2, null);
            return isInPath(Path, f, f8, path, path2);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.m3938getTopLeftCornerRadiuskKHJgLs() >> 32)) + roundRect.getLeft();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (roundRect.m3938getTopLeftCornerRadiuskKHJgLs() & 4294967295L)) + roundRect.getTop();
        float right = roundRect.getRight() - Float.intBitsToFloat((int) (roundRect.m3939getTopRightCornerRadiuskKHJgLs() >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (roundRect.m3939getTopRightCornerRadiuskKHJgLs() & 4294967295L)) + roundRect.getTop();
        float right2 = roundRect.getRight() - Float.intBitsToFloat((int) (roundRect.m3937getBottomRightCornerRadiuskKHJgLs() >> 32));
        float bottom = roundRect.getBottom() - Float.intBitsToFloat((int) (roundRect.m3937getBottomRightCornerRadiuskKHJgLs() & 4294967295L));
        float bottom2 = roundRect.getBottom() - Float.intBitsToFloat((int) (4294967295L & roundRect.m3936getBottomLeftCornerRadiuskKHJgLs()));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (roundRect.m3936getBottomLeftCornerRadiuskKHJgLs() >> 32)) + roundRect.getLeft();
        if (f < fIntBitsToFloat && f8 < fIntBitsToFloat2) {
            return m6048isWithinEllipseVE1yxkc(f, f8, roundRect.m3938getTopLeftCornerRadiuskKHJgLs(), fIntBitsToFloat, fIntBitsToFloat2);
        }
        if (f < fIntBitsToFloat4 && f8 > bottom2) {
            return m6048isWithinEllipseVE1yxkc(f, f8, roundRect.m3936getBottomLeftCornerRadiuskKHJgLs(), fIntBitsToFloat4, bottom2);
        }
        if (f > right && f8 < fIntBitsToFloat3) {
            return m6048isWithinEllipseVE1yxkc(f, f8, roundRect.m3939getTopRightCornerRadiuskKHJgLs(), right, fIntBitsToFloat3);
        }
        if (f <= right2 || f8 <= bottom) {
            return true;
        }
        return m6048isWithinEllipseVE1yxkc(f, f8, roundRect.m3937getBottomRightCornerRadiuskKHJgLs(), right2, bottom);
    }

    /* JADX INFO: renamed from: isWithinEllipse-VE1yxkc, reason: not valid java name */
    private static final boolean m6048isWithinEllipseVE1yxkc(float f, float f8, long j10, float f10, float f11) {
        float f12 = f - f10;
        float f13 = f8 - f11;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return ((f13 * f13) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f12 * f12) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }
}
