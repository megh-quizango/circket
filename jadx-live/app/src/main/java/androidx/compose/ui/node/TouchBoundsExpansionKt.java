package androidx.compose.ui.node;

import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TouchBoundsExpansionKt {
    /* JADX INFO: renamed from: DpTouchBoundsExpansion-a9UjIt4, reason: not valid java name */
    public static final DpTouchBoundsExpansion m5954DpTouchBoundsExpansiona9UjIt4(float f, float f8, float f10, float f11) {
        return new DpTouchBoundsExpansion(f, f8, f10, f11, true, null);
    }

    /* JADX INFO: renamed from: DpTouchBoundsExpansion-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ DpTouchBoundsExpansion m5955DpTouchBoundsExpansiona9UjIt4$default(float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f10 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f11 = Dp.m6839constructorimpl(0);
        }
        return m5954DpTouchBoundsExpansiona9UjIt4(f, f8, f10, f11);
    }

    public static final long TouchBoundsExpansion(int i10, int i11, int i12, int i13) {
        if (!(i10 >= 0 && i10 < 32768)) {
            InlineClassHelperKt.throwIllegalArgumentException("Start must be in the range of 0 .. 32767");
        }
        if (!(i11 >= 0 && i11 < 32768)) {
            InlineClassHelperKt.throwIllegalArgumentException("Top must be in the range of 0 .. 32767");
        }
        if (!(i12 >= 0 && i12 < 32768)) {
            InlineClassHelperKt.throwIllegalArgumentException("End must be in the range of 0 .. 32767");
        }
        if (!(i13 >= 0 && i13 < 32768)) {
            InlineClassHelperKt.throwIllegalArgumentException("Bottom must be in the range of 0 .. 32767");
        }
        return TouchBoundsExpansion.m5940constructorimpl(TouchBoundsExpansion.Companion.pack$ui_release(i10, i11, i12, i13, true));
    }

    public static /* synthetic */ long TouchBoundsExpansion$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return TouchBoundsExpansion(i10, i11, i12, i13);
    }
}
