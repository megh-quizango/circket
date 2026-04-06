package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class MathUtilsKt {
    public static final int addExactOrElse(int i10, int i11, s9.a aVar) {
        int i12 = i10 + i11;
        return ((i10 ^ i12) & (i11 ^ i12)) < 0 ? ((Number) aVar.invoke()).intValue() : i12;
    }

    /* JADX INFO: renamed from: distanceSquaredToClosestCornerFromOutside-3MmeM6k, reason: not valid java name */
    private static final float m1198distanceSquaredToClosestCornerFromOutside3MmeM6k(long j10, Rect rect) {
        if (SelectionManagerKt.m1425containsInclusiveUv8p0NA(rect, j10)) {
            return 0.0f;
        }
        float fM3887getDistanceSquaredimpl = Offset.m3887getDistanceSquaredimpl(Offset.m3892minusMKHz9U(rect.m3923getTopLeftF1C5BW0(), j10));
        if (fM3887getDistanceSquaredimpl >= Float.MAX_VALUE) {
            fM3887getDistanceSquaredimpl = Float.MAX_VALUE;
        }
        float fM3887getDistanceSquaredimpl2 = Offset.m3887getDistanceSquaredimpl(Offset.m3892minusMKHz9U(rect.m3924getTopRightF1C5BW0(), j10));
        if (fM3887getDistanceSquaredimpl2 < fM3887getDistanceSquaredimpl) {
            fM3887getDistanceSquaredimpl = fM3887getDistanceSquaredimpl2;
        }
        float fM3887getDistanceSquaredimpl3 = Offset.m3887getDistanceSquaredimpl(Offset.m3892minusMKHz9U(rect.m3916getBottomLeftF1C5BW0(), j10));
        if (fM3887getDistanceSquaredimpl3 < fM3887getDistanceSquaredimpl) {
            fM3887getDistanceSquaredimpl = fM3887getDistanceSquaredimpl3;
        }
        float fM3887getDistanceSquaredimpl4 = Offset.m3887getDistanceSquaredimpl(Offset.m3892minusMKHz9U(rect.m3917getBottomRightF1C5BW0(), j10));
        return fM3887getDistanceSquaredimpl4 < fM3887getDistanceSquaredimpl ? fM3887getDistanceSquaredimpl4 : fM3887getDistanceSquaredimpl;
    }

    /* JADX INFO: renamed from: findClosestRect-9KIMszo, reason: not valid java name */
    public static final int m1199findClosestRect9KIMszo(long j10, Rect rect, Rect rect2) {
        float fM1198distanceSquaredToClosestCornerFromOutside3MmeM6k = m1198distanceSquaredToClosestCornerFromOutside3MmeM6k(j10, rect);
        float fM1198distanceSquaredToClosestCornerFromOutside3MmeM6k2 = m1198distanceSquaredToClosestCornerFromOutside3MmeM6k(j10, rect2);
        if (fM1198distanceSquaredToClosestCornerFromOutside3MmeM6k == fM1198distanceSquaredToClosestCornerFromOutside3MmeM6k2) {
            return 0;
        }
        return fM1198distanceSquaredToClosestCornerFromOutside3MmeM6k < fM1198distanceSquaredToClosestCornerFromOutside3MmeM6k2 ? -1 : 1;
    }

    public static final int subtractExactOrElse(int i10, int i11, s9.a aVar) {
        int i12 = i10 - i11;
        return ((i10 ^ i12) & (i11 ^ i10)) < 0 ? ((Number) aVar.invoke()).intValue() : i12;
    }
}
