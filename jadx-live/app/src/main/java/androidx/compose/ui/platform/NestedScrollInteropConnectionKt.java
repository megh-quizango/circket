package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.ComposeUiFlags;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NestedScrollInteropConnectionKt {
    private static final float ScrollingAxesThreshold = 0.5f;

    private static final float ceilAwayFromZero(float f) {
        return (float) (f >= 0.0f ? Math.ceil(f) : Math.floor(f));
    }

    public static final int composeToViewOffset(float f) {
        return ((int) ceilAwayFromZero(f)) * (-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getScrollAxes-k-4lQ0M, reason: not valid java name */
    public static final int m6038getScrollAxesk4lQ0M(long j10) {
        int i10 = Math.abs(Float.intBitsToFloat((int) (j10 >> 32))) >= 0.5f ? 1 : 0;
        return Math.abs(Float.intBitsToFloat((int) (j10 & 4294967295L))) >= 0.5f ? i10 | 2 : i10;
    }

    @Composable
    public static final NestedScrollConnection rememberNestedScrollInteropConnection(View view, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            view = (View) composer.consume(AndroidCompositionLocals_androidKt.getLocalView());
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1075877987, i10, -1, "androidx.compose.ui.platform.rememberNestedScrollInteropConnection (NestedScrollInteropConnection.android.kt:354)");
        }
        ViewConfiguration viewConfiguration = (ViewConfiguration) composer.consume(CompositionLocalsKt.getLocalViewConfiguration());
        boolean zChanged = composer.changed(view) | composer.changed(viewConfiguration);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = ComposeUiFlags.isNestedScrollInteropPostFlingFixEnabled ? new NestedScrollInteropConnection(view, viewConfiguration.getMinimumFlingVelocity()) : new LegacyNestedScrollInteropConnection(view);
            composer.updateRememberedValue(objRememberedValue);
        }
        NestedScrollConnection nestedScrollConnection = (NestedScrollConnection) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return nestedScrollConnection;
    }

    private static final float reverseAxis(int i10) {
        return i10 * (-1.0f);
    }

    /* JADX INFO: renamed from: scrollAxes-sF-c-tU, reason: not valid java name */
    private static final int m6039scrollAxessFctU(long j10, float f) {
        int i10 = Math.abs(Velocity.m7077getXimpl(j10)) >= f ? 1 : 0;
        return Math.abs(Velocity.m7078getYimpl(j10)) >= f ? i10 | 2 : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[PHI: r7
  0x004c: PHI (r7v6 float) = (r7v3 float), (r7v7 float) binds: [B:16:0x005a, B:13:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001d A[PHI: r1
  0x001d: PHI (r1v5 float) = (r1v2 float), (r1v6 float) binds: [B:8:0x002b, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: toOffset-Uv8p0NA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m6040toOffsetUv8p0NA(int[] r6, long r7) {
        /*
            r0 = 32
            long r1 = r7 >> r0
            int r1 = (int) r1
            float r2 = java.lang.Float.intBitsToFloat(r1)
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r4 = 0
            if (r2 < 0) goto L1f
            r2 = r6[r4]
            float r2 = reverseAxis(r2)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L2e
        L1d:
            r2 = r1
            goto L2e
        L1f:
            r2 = r6[r4]
            float r2 = reverseAxis(r2)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 >= 0) goto L2e
            goto L1d
        L2e:
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r4
            int r7 = (int) r7
            float r8 = java.lang.Float.intBitsToFloat(r7)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            r1 = 1
            if (r8 < 0) goto L4e
            r6 = r6[r1]
            float r6 = reverseAxis(r6)
            float r7 = java.lang.Float.intBitsToFloat(r7)
            int r8 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r8 <= 0) goto L5d
        L4c:
            r6 = r7
            goto L5d
        L4e:
            r6 = r6[r1]
            float r6 = reverseAxis(r6)
            float r7 = java.lang.Float.intBitsToFloat(r7)
            int r8 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r8 >= 0) goto L5d
            goto L4c
        L5d:
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r1 = (long) r6
            long r6 = r7 << r0
            long r0 = r1 & r4
            long r6 = r6 | r0
            long r6 = androidx.compose.ui.geometry.Offset.m3880constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m6040toOffsetUv8p0NA(int[], long):long");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toViewType-GyEprt8, reason: not valid java name */
    public static final int m6041toViewTypeGyEprt8(int i10) {
        return !NestedScrollSource.m5294equalsimpl0(i10, NestedScrollSource.Companion.m5306getUserInputWNlRxjI()) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float toViewVelocity(float f) {
        return f * (-1.0f);
    }
}
