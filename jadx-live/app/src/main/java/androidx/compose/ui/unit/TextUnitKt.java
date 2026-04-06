package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.util.MathHelpersKt;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TextUnitKt {
    private static final long UNIT_MASK = 1095216660480L;
    private static final long UNIT_TYPE_EM = 8589934592L;
    private static final long UNIT_TYPE_SP = 4294967296L;
    private static final long UNIT_TYPE_UNSPECIFIED = 0;

    /* JADX INFO: renamed from: TextUnit-anM5pPY, reason: not valid java name */
    public static final long m7045TextUnitanM5pPY(float f, long j10) {
        return pack(j10, f);
    }

    /* JADX INFO: renamed from: checkArithmetic--R2X_6o, reason: not valid java name */
    public static final void m7046checkArithmeticR2X_6o(long j10) {
        if (TextUnit.m7031getRawTypeimpl(j10) == 0) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    /* JADX INFO: renamed from: checkArithmetic-NB67dxo, reason: not valid java name */
    public static final void m7047checkArithmeticNB67dxo(long j10, long j11) {
        if (!((TextUnit.m7031getRawTypeimpl(j10) == 0 || TextUnit.m7031getRawTypeimpl(j11) == 0) ? false : true)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(j10), TextUnit.m7032getTypeUIouoOA(j11))) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for " + ((Object) TextUnitType.m7063toStringimpl(TextUnit.m7032getTypeUIouoOA(j10))) + " and " + ((Object) TextUnitType.m7063toStringimpl(TextUnit.m7032getTypeUIouoOA(j11))));
    }

    /* JADX INFO: renamed from: checkArithmetic-vU-0ePk, reason: not valid java name */
    public static final void m7048checkArithmeticvU0ePk(long j10, long j11, long j12) {
        boolean z10 = false;
        if (!((TextUnit.m7031getRawTypeimpl(j10) == 0 || TextUnit.m7031getRawTypeimpl(j11) == 0 || TextUnit.m7031getRawTypeimpl(j12) == 0) ? false : true)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(j10), TextUnit.m7032getTypeUIouoOA(j11)) && TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(j11), TextUnit.m7032getTypeUIouoOA(j12))) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for " + ((Object) TextUnitType.m7063toStringimpl(TextUnit.m7032getTypeUIouoOA(j10))) + " and " + ((Object) TextUnitType.m7063toStringimpl(TextUnit.m7032getTypeUIouoOA(j11))));
    }

    public static final long getEm(float f) {
        return pack(UNIT_TYPE_EM, f);
    }

    @Stable
    public static /* synthetic */ void getEm$annotations(double d) {
    }

    public static final long getSp(float f) {
        return pack(UNIT_TYPE_SP, f);
    }

    @Stable
    public static /* synthetic */ void getSp$annotations(double d) {
    }

    /* JADX INFO: renamed from: isSpecified--R2X_6o, reason: not valid java name */
    public static final boolean m7049isSpecifiedR2X_6o(long j10) {
        return !(TextUnit.m7031getRawTypeimpl(j10) == 0);
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified--R2X_6o$annotations, reason: not valid java name */
    public static /* synthetic */ void m7050isSpecifiedR2X_6o$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified--R2X_6o, reason: not valid java name */
    public static final boolean m7051isUnspecifiedR2X_6o(long j10) {
        return TextUnit.m7031getRawTypeimpl(j10) == 0;
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified--R2X_6o$annotations, reason: not valid java name */
    public static /* synthetic */ void m7052isUnspecifiedR2X_6o$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: lerp-C3pnCVY, reason: not valid java name */
    public static final long m7053lerpC3pnCVY(long j10, long j11, float f) {
        m7047checkArithmeticNB67dxo(j10, j11);
        return pack(TextUnit.m7031getRawTypeimpl(j10), MathHelpersKt.lerp(TextUnit.m7033getValueimpl(j10), TextUnit.m7033getValueimpl(j11), f));
    }

    public static final long pack(long j10, float f) {
        return TextUnit.m7025constructorimpl(j10 | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
    }

    /* JADX INFO: renamed from: takeOrElse-eAf_CNQ, reason: not valid java name */
    public static final long m7054takeOrElseeAf_CNQ(long j10, a aVar) {
        return !((TextUnit.m7031getRawTypeimpl(j10) > 0L ? 1 : (TextUnit.m7031getRawTypeimpl(j10) == 0L ? 0 : -1)) == 0) ? j10 : ((TextUnit) aVar.invoke()).m7042unboximpl();
    }

    @Stable
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m7056timesmpE4wyQ(float f, long j10) {
        m7046checkArithmeticR2X_6o(j10);
        return pack(TextUnit.m7031getRawTypeimpl(j10), TextUnit.m7033getValueimpl(j10) * f);
    }

    public static final long getEm(double d) {
        return pack(UNIT_TYPE_EM, (float) d);
    }

    @Stable
    public static /* synthetic */ void getEm$annotations(float f) {
    }

    public static final long getSp(double d) {
        return pack(UNIT_TYPE_SP, (float) d);
    }

    @Stable
    public static /* synthetic */ void getSp$annotations(float f) {
    }

    public static final long getEm(int i10) {
        return pack(UNIT_TYPE_EM, i10);
    }

    @Stable
    public static /* synthetic */ void getEm$annotations(int i10) {
    }

    public static final long getSp(int i10) {
        return pack(UNIT_TYPE_SP, i10);
    }

    @Stable
    public static /* synthetic */ void getSp$annotations(int i10) {
    }

    @Stable
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m7055timesmpE4wyQ(double d, long j10) {
        m7046checkArithmeticR2X_6o(j10);
        return pack(TextUnit.m7031getRawTypeimpl(j10), TextUnit.m7033getValueimpl(j10) * ((float) d));
    }

    @Stable
    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m7057timesmpE4wyQ(int i10, long j10) {
        m7046checkArithmeticR2X_6o(j10);
        return pack(TextUnit.m7031getRawTypeimpl(j10), TextUnit.m7033getValueimpl(j10) * i10);
    }
}
