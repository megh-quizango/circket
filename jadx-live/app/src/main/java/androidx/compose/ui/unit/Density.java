package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public interface Density extends FontScaling {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Stable
        public static /* synthetic */ void getDensity$annotations() {
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m6825roundToPxR2X_6o(Density density, long j10) {
            return Density.super.mo367roundToPxR2X_6o(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m6826roundToPx0680j_4(Density density, float f) {
            return Density.super.mo368roundToPx0680j_4(f);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m6827toDpGaN1DYA(Density density, long j10) {
            return Density.super.mo369toDpGaN1DYA(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m6829toDpu2uoSUM(Density density, int i10) {
            return Density.super.mo371toDpu2uoSUM(i10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m6830toDpSizekrfVVM(Density density, long j10) {
            return Density.super.mo372toDpSizekrfVVM(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m6831toPxR2X_6o(Density density, long j10) {
            return Density.super.mo373toPxR2X_6o(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m6832toPx0680j_4(Density density, float f) {
            return Density.super.mo374toPx0680j_4(f);
        }

        @Stable
        @Deprecated
        public static Rect toRect(Density density, DpRect dpRect) {
            return Density.super.toRect(dpRect);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m6833toSizeXkaWNTQ(Density density, long j10) {
            return Density.super.mo375toSizeXkaWNTQ(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m6834toSp0xMU5do(Density density, float f) {
            return Density.super.mo376toSp0xMU5do(f);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m6836toSpkPz2Gy4(Density density, int i10) {
            return Density.super.mo378toSpkPz2Gy4(i10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m6828toDpu2uoSUM(Density density, float f) {
            return Density.super.mo370toDpu2uoSUM(f);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m6835toSpkPz2Gy4(Density density, float f) {
            return Density.super.mo377toSpkPz2Gy4(f);
        }
    }

    float getDensity();

    @Stable
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    default int mo367roundToPxR2X_6o(long j10) {
        return Math.round(mo373toPxR2X_6o(j10));
    }

    @Stable
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo368roundToPx0680j_4(float f) {
        float fMo374toPx0680j_4 = mo374toPx0680j_4(f);
        if (Float.isInfinite(fMo374toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo374toPx0680j_4);
    }

    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo371toDpu2uoSUM(int i10) {
        return Dp.m6839constructorimpl(i10 / getDensity());
    }

    @Stable
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo372toDpSizekrfVVM(long j10) {
        return j10 != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats ? DpKt.m6861DpSizeYgX7TsA(mo370toDpu2uoSUM(Float.intBitsToFloat((int) (j10 >> 32))), mo370toDpu2uoSUM(Float.intBitsToFloat((int) (j10 & 4294967295L)))) : DpSize.Companion.m6946getUnspecifiedMYxV2XQ();
    }

    @Stable
    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo373toPxR2X_6o(long j10) {
        if (!TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(j10), TextUnitType.Companion.m7066getSpUIouoOA())) {
            InlineClassHelperKt.throwIllegalStateException("Only Sp can convert to Px");
        }
        return mo374toPx0680j_4(mo369toDpGaN1DYA(j10));
    }

    @Stable
    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo374toPx0680j_4(float f) {
        return getDensity() * f;
    }

    @Stable
    default Rect toRect(DpRect dpRect) {
        return new Rect(mo374toPx0680j_4(dpRect.m6922getLeftD9Ej5fM()), mo374toPx0680j_4(dpRect.m6924getTopD9Ej5fM()), mo374toPx0680j_4(dpRect.m6923getRightD9Ej5fM()), mo374toPx0680j_4(dpRect.m6921getBottomD9Ej5fM()));
    }

    @Stable
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo375toSizeXkaWNTQ(long j10) {
        if (j10 == androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            return Size.Companion.m3965getUnspecifiedNHjbRc();
        }
        float fMo374toPx0680j_4 = mo374toPx0680j_4(DpSize.m6937getWidthD9Ej5fM(j10));
        return Size.m3948constructorimpl((((long) Float.floatToRawIntBits(mo374toPx0680j_4(DpSize.m6935getHeightD9Ej5fM(j10)))) & 4294967295L) | (Float.floatToRawIntBits(fMo374toPx0680j_4) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo378toSpkPz2Gy4(int i10) {
        return mo376toSp0xMU5do(mo371toDpu2uoSUM(i10));
    }

    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo377toSpkPz2Gy4(float f) {
        return mo376toSp0xMU5do(mo370toDpu2uoSUM(f));
    }

    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo370toDpu2uoSUM(float f) {
        return Dp.m6839constructorimpl(f / getDensity());
    }
}
