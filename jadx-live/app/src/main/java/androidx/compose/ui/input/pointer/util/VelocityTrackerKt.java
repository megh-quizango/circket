package androidx.compose.ui.input.pointer.util;

import androidx.compose.ui.ExperimentalComposeUiApi;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.internal.InlineClassHelperKt;
import e9.t;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VelocityTrackerKt {
    private static final int AssumePointerMoveStoppedMilliseconds = 40;
    private static final float DefaultWeight = 1.0f;
    private static final int HistorySize = 20;
    private static final int HorizonMilliseconds = 100;
    private static boolean VelocityTrackerAddPointsFix = true;
    private static boolean VelocityTrackerStrategyUseImpulse;

    private static final float[][] Matrix(int i10, int i11) {
        float[][] fArr = new float[i10][];
        for (int i12 = 0; i12 < i10; i12++) {
            fArr[i12] = new float[i11];
        }
        return fArr;
    }

    public static final void addPointerInputChange(VelocityTracker velocityTracker, PointerInputChange pointerInputChange) {
        m5517addPointerInputChange0AR0LA0(velocityTracker, pointerInputChange, Offset.Companion.m3904getZeroF1C5BW0());
    }

    /* JADX INFO: renamed from: addPointerInputChange-0AR0LA0, reason: not valid java name */
    public static final void m5517addPointerInputChange0AR0LA0(VelocityTracker velocityTracker, PointerInputChange pointerInputChange, long j10) {
        if (VelocityTrackerAddPointsFix) {
            m5519addPointerInputChangeWithFix0AR0LA0(velocityTracker, pointerInputChange, j10);
        } else {
            m5518addPointerInputChangeLegacy0AR0LA0(velocityTracker, pointerInputChange, j10);
        }
    }

    /* JADX INFO: renamed from: addPointerInputChangeLegacy-0AR0LA0, reason: not valid java name */
    private static final void m5518addPointerInputChangeLegacy0AR0LA0(VelocityTracker velocityTracker, PointerInputChange pointerInputChange, long j10) {
        if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange)) {
            velocityTracker.m5516setCurrentPointerPositionAccumulatork4lQ0M$ui_release(pointerInputChange.m5415getPositionF1C5BW0());
            velocityTracker.resetTracking();
        }
        long jM5416getPreviousPositionF1C5BW0 = pointerInputChange.m5416getPreviousPositionF1C5BW0();
        List<HistoricalChange> historical = pointerInputChange.getHistorical();
        int size = historical.size();
        int i10 = 0;
        while (i10 < size) {
            HistoricalChange historicalChange = historical.get(i10);
            long jM3892minusMKHz9U = Offset.m3892minusMKHz9U(historicalChange.m5337getPositionF1C5BW0(), jM5416getPreviousPositionF1C5BW0);
            long jM5337getPositionF1C5BW0 = historicalChange.m5337getPositionF1C5BW0();
            velocityTracker.m5516setCurrentPointerPositionAccumulatork4lQ0M$ui_release(Offset.m3893plusMKHz9U(velocityTracker.m5515getCurrentPointerPositionAccumulatorF1C5BW0$ui_release(), jM3892minusMKHz9U));
            velocityTracker.m5512addPositionUv8p0NA(historicalChange.getUptimeMillis(), Offset.m3893plusMKHz9U(velocityTracker.m5515getCurrentPointerPositionAccumulatorF1C5BW0$ui_release(), j10));
            i10++;
            jM5416getPreviousPositionF1C5BW0 = jM5337getPositionF1C5BW0;
        }
        velocityTracker.m5516setCurrentPointerPositionAccumulatork4lQ0M$ui_release(Offset.m3893plusMKHz9U(velocityTracker.m5515getCurrentPointerPositionAccumulatorF1C5BW0$ui_release(), Offset.m3892minusMKHz9U(pointerInputChange.m5415getPositionF1C5BW0(), jM5416getPreviousPositionF1C5BW0)));
        velocityTracker.m5512addPositionUv8p0NA(pointerInputChange.getUptimeMillis(), Offset.m3893plusMKHz9U(velocityTracker.m5515getCurrentPointerPositionAccumulatorF1C5BW0$ui_release(), j10));
    }

    /* JADX INFO: renamed from: addPointerInputChangeWithFix-0AR0LA0, reason: not valid java name */
    private static final void m5519addPointerInputChangeWithFix0AR0LA0(VelocityTracker velocityTracker, PointerInputChange pointerInputChange, long j10) {
        if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange)) {
            velocityTracker.resetTracking();
        }
        if (!PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
            List<HistoricalChange> historical = pointerInputChange.getHistorical();
            int size = historical.size();
            for (int i10 = 0; i10 < size; i10++) {
                HistoricalChange historicalChange = historical.get(i10);
                velocityTracker.m5512addPositionUv8p0NA(historicalChange.getUptimeMillis(), Offset.m3893plusMKHz9U(historicalChange.m5336getOriginalEventPositionF1C5BW0$ui_release(), j10));
            }
            velocityTracker.m5512addPositionUv8p0NA(pointerInputChange.getUptimeMillis(), Offset.m3893plusMKHz9U(pointerInputChange.m5414getOriginalEventPositionF1C5BW0$ui_release(), j10));
        }
        if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange) && pointerInputChange.getUptimeMillis() - velocityTracker.getLastMoveEventTimeStamp$ui_release() > 40) {
            velocityTracker.resetTracking();
        }
        velocityTracker.setLastMoveEventTimeStamp$ui_release(pointerInputChange.getUptimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float calculateImpulseVelocity(float[] fArr, float[] fArr2, int i10, boolean z10) {
        int i11 = i10 - 1;
        float f = fArr2[i11];
        float f8 = 0.0f;
        int i12 = i11;
        while (i12 > 0) {
            int i13 = i12 - 1;
            float f10 = fArr2[i13];
            if (f != f10) {
                float f11 = (z10 ? -fArr[i13] : fArr[i12] - fArr[i13]) / (f - f10);
                float fAbs = (Math.abs(f11) * (f11 - (Math.signum(f8) * ((float) Math.sqrt(Math.abs(f8) * 2))))) + f8;
                if (i12 == i11) {
                    fAbs *= 0.5f;
                }
                f8 = fAbs;
            }
            i12--;
            f = f10;
        }
        return Math.signum(f8) * ((float) Math.sqrt(Math.abs(f8) * 2));
    }

    private static final float dot(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            f += fArr[i10] * fArr2[i10];
        }
        return f;
    }

    private static final float get(float[][] fArr, int i10, int i11) {
        return fArr[i10][i11];
    }

    public static final boolean getVelocityTrackerAddPointsFix() {
        return VelocityTrackerAddPointsFix;
    }

    @ExperimentalComposeUiApi
    public static /* synthetic */ void getVelocityTrackerAddPointsFix$annotations() {
    }

    public static final boolean getVelocityTrackerStrategyUseImpulse() {
        return VelocityTrackerStrategyUseImpulse;
    }

    @ExperimentalVelocityTrackerApi
    public static /* synthetic */ void getVelocityTrackerStrategyUseImpulse$annotations() {
    }

    private static final float kineticEnergyToVelocity(float f) {
        return Math.signum(f) * ((float) Math.sqrt(Math.abs(f) * 2));
    }

    private static final float norm(float[] fArr) {
        return (float) Math.sqrt(dot(fArr, fArr));
    }

    public static final float[] polyFitLeastSquares(float[] fArr, float[] fArr2, int i10, int i11, float[] fArr3) {
        int i12 = i11;
        if (i12 < 1) {
            InlineClassHelperKt.throwIllegalArgumentException("The degree must be at positive integer");
        }
        if (i10 == 0) {
            InlineClassHelperKt.throwIllegalArgumentException("At least one point must be provided");
        }
        if (i12 >= i10) {
            i12 = i10 - 1;
        }
        int i13 = i12 + 1;
        float[][] fArr4 = new float[i13][];
        for (int i14 = 0; i14 < i13; i14++) {
            fArr4[i14] = new float[i10];
        }
        for (int i15 = 0; i15 < i10; i15++) {
            fArr4[0][i15] = 1.0f;
            for (int i16 = 1; i16 < i13; i16++) {
                fArr4[i16][i15] = fArr4[i16 - 1][i15] * fArr[i15];
            }
        }
        float[][] fArr5 = new float[i13][];
        for (int i17 = 0; i17 < i13; i17++) {
            fArr5[i17] = new float[i10];
        }
        float[][] fArr6 = new float[i13][];
        for (int i18 = 0; i18 < i13; i18++) {
            fArr6[i18] = new float[i13];
        }
        int i19 = 0;
        while (i19 < i13) {
            float[] fArr7 = fArr5[i19];
            t.i(fArr4[i19], 0, fArr7, 0, i10);
            for (int i20 = 0; i20 < i19; i20++) {
                float[] fArr8 = fArr5[i20];
                float fDot = dot(fArr7, fArr8);
                for (int i21 = 0; i21 < i10; i21++) {
                    fArr7[i21] = fArr7[i21] - (fArr8[i21] * fDot);
                }
            }
            float fSqrt = (float) Math.sqrt(dot(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i22 = 0; i22 < i10; i22++) {
                fArr7[i22] = fArr7[i22] * f;
            }
            float[] fArr9 = fArr6[i19];
            int i23 = 0;
            while (i23 < i13) {
                fArr9[i23] = i23 < i19 ? 0.0f : dot(fArr7, fArr4[i23]);
                i23++;
            }
            i19++;
        }
        for (int i24 = i12; -1 < i24; i24--) {
            float fDot2 = dot(fArr5[i24], fArr2);
            float[] fArr10 = fArr6[i24];
            int i25 = i24 + 1;
            if (i25 <= i12) {
                int i26 = i12;
                while (true) {
                    fDot2 -= fArr10[i26] * fArr3[i26];
                    if (i26 != i25) {
                        i26--;
                    }
                }
            }
            fArr3[i24] = fDot2 / fArr10[i24];
        }
        return fArr3;
    }

    public static float[] polyFitLeastSquares$default(float[] fArr, float[] fArr2, int i10, int i11, float[] fArr3, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            int i13 = i11 + 1;
            if (i13 < 0) {
                i13 = 0;
            }
            fArr3 = new float[i13];
        }
        return polyFitLeastSquares(fArr, fArr2, i10, i11, fArr3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set(DataPointAtTime[] dataPointAtTimeArr, int i10, long j10, float f) {
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i10];
        if (dataPointAtTime == null) {
            dataPointAtTimeArr[i10] = new DataPointAtTime(j10, f);
        } else {
            dataPointAtTime.setTime(j10);
            dataPointAtTime.setDataPoint(f);
        }
    }

    public static final void setVelocityTrackerAddPointsFix(boolean z10) {
        VelocityTrackerAddPointsFix = z10;
    }

    public static final void setVelocityTrackerStrategyUseImpulse(boolean z10) {
        VelocityTrackerStrategyUseImpulse = z10;
    }

    private static final void set(float[][] fArr, int i10, int i11, float f) {
        fArr[i10][i11] = f;
    }
}
