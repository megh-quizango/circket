package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.util.MathHelpersKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class IntRectKt {
    @Stable
    /* JADX INFO: renamed from: IntRect-E1MhUcY, reason: not valid java name */
    public static final IntRect m6999IntRectE1MhUcY(long j10, long j11) {
        return new IntRect(IntOffset.m6967getXimpl(j10), IntOffset.m6968getYimpl(j10), IntOffset.m6967getXimpl(j11), IntOffset.m6968getYimpl(j11));
    }

    @Stable
    /* JADX INFO: renamed from: IntRect-VbeCjmY, reason: not valid java name */
    public static final IntRect m7000IntRectVbeCjmY(long j10, long j11) {
        return new IntRect(IntOffset.m6967getXimpl(j10), IntOffset.m6968getYimpl(j10), IntOffset.m6967getXimpl(j10) + ((int) (j11 >> 32)), IntOffset.m6968getYimpl(j10) + ((int) (j11 & 4294967295L)));
    }

    @Stable
    /* JADX INFO: renamed from: IntRect-ar5cAso, reason: not valid java name */
    public static final IntRect m7001IntRectar5cAso(long j10, int i10) {
        return new IntRect(IntOffset.m6967getXimpl(j10) - i10, IntOffset.m6968getYimpl(j10) - i10, IntOffset.m6967getXimpl(j10) + i10, IntOffset.m6968getYimpl(j10) + i10);
    }

    @Stable
    public static final IntRect lerp(IntRect intRect, IntRect intRect2, float f) {
        return new IntRect(MathHelpersKt.lerp(intRect.getLeft(), intRect2.getLeft(), f), MathHelpersKt.lerp(intRect.getTop(), intRect2.getTop(), f), MathHelpersKt.lerp(intRect.getRight(), intRect2.getRight(), f), MathHelpersKt.lerp(intRect.getBottom(), intRect2.getBottom(), f));
    }

    @Stable
    public static final IntRect roundToIntRect(Rect rect) {
        return new IntRect(Math.round(rect.getLeft()), Math.round(rect.getTop()), Math.round(rect.getRight()), Math.round(rect.getBottom()));
    }

    @Stable
    public static final Rect toRect(IntRect intRect) {
        return new Rect(intRect.getLeft(), intRect.getTop(), intRect.getRight(), intRect.getBottom());
    }
}
