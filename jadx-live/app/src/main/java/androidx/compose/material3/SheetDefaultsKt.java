package androidx.compose.material3;

import androidx.compose.animation.core.AnimationConstants;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.Velocity;
import androidx.media3.exoplayer.RendererCapabilities;
import i9.e;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SheetDefaultsKt {
    private static final float DragHandleVerticalPadding = Dp.m6839constructorimpl(22);
    private static final AnimationSpec<Float> BottomSheetAnimationSpec = AnimationSpecKt.tween$default(AnimationConstants.DefaultDurationMillis, 0, EasingKt.getFastOutSlowInEasing(), 2, null);

    /* JADX INFO: renamed from: androidx.compose.material3.SheetDefaultsKt$rememberSheetState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C05511 extends t implements s9.c {
        public static final C05511 INSTANCE = new C05511();

        public C05511() {
            super(1);
        }

        @Override // s9.c
        public final Boolean invoke(SheetValue sheetValue) {
            return Boolean.TRUE;
        }
    }

    public static final NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(final SheetState sheetState, final Orientation orientation, final s9.c cVar) {
        return new NestedScrollConnection() { // from class: androidx.compose.material3.SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection.1
            private final float offsetToFloat(long j10) {
                return orientation == Orientation.Horizontal ? Offset.m3888getXimpl(j10) : Offset.m3889getYimpl(j10);
            }

            private final long toOffset(float f) {
                Orientation orientation2 = orientation;
                float f8 = orientation2 == Orientation.Horizontal ? f : 0.0f;
                if (orientation2 != Orientation.Vertical) {
                    f = 0.0f;
                }
                return OffsetKt.Offset(f8, f);
            }

            private final float velocityToFloat(long j10) {
                return orientation == Orientation.Horizontal ? Velocity.m7077getXimpl(j10) : Velocity.m7078getYimpl(j10);
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
            public Object mo493onPostFlingRZ2iAVY(long j10, long j11, e<? super Velocity> eVar) {
                cVar.invoke(new Float(velocityToFloat(j11)));
                return Velocity.m7068boximpl(j11);
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
            public long mo494onPostScrollDzOQY0M(long j10, long j11, int i10) {
                return NestedScrollSource.m5294equalsimpl0(i10, NestedScrollSource.Companion.m5306getUserInputWNlRxjI()) ? toOffset(sheetState.getAnchoredDraggableState$material3_release().dispatchRawDelta(offsetToFloat(j11))) : Offset.Companion.m3904getZeroF1C5BW0();
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPreFling-QWom1Mo */
            public Object mo768onPreFlingQWom1Mo(long j10, e<? super Velocity> eVar) {
                float fVelocityToFloat = velocityToFloat(j10);
                float fRequireOffset = sheetState.requireOffset();
                float fMinAnchor = sheetState.getAnchoredDraggableState$material3_release().getAnchors().minAnchor();
                if (fVelocityToFloat >= 0.0f || fRequireOffset <= fMinAnchor) {
                    j10 = Velocity.Companion.m7088getZero9UxMQ8M();
                } else {
                    cVar.invoke(new Float(fVelocityToFloat));
                }
                return Velocity.m7068boximpl(j10);
            }

            @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
            public long mo769onPreScrollOzD1aCk(long j10, int i10) {
                float fOffsetToFloat = offsetToFloat(j10);
                return (fOffsetToFloat >= 0.0f || !NestedScrollSource.m5294equalsimpl0(i10, NestedScrollSource.Companion.m5306getUserInputWNlRxjI())) ? Offset.Companion.m3904getZeroF1C5BW0() : toOffset(sheetState.getAnchoredDraggableState$material3_release().dispatchRawDelta(fOffsetToFloat));
            }
        };
    }

    @Composable
    @ExperimentalMaterial3Api
    public static final SheetState rememberSheetState(boolean z10, s9.c cVar, SheetValue sheetValue, boolean z11, Composer composer, int i10, int i11) {
        boolean z12 = (i11 & 1) != 0 ? false : z10;
        if ((i11 & 2) != 0) {
            cVar = C05511.INSTANCE;
        }
        s9.c cVar2 = cVar;
        SheetValue sheetValue2 = (i11 & 4) != 0 ? SheetValue.Hidden : sheetValue;
        boolean z13 = (i11 & 8) != 0 ? false : z11;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1032784200, i10, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:407)");
        }
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        Object[] objArr = {Boolean.valueOf(z12), cVar2, Boolean.valueOf(z13)};
        Saver<SheetState, SheetValue> Saver = SheetState.Companion.Saver(z12, cVar2, density, z13);
        boolean zChanged = ((((i10 & 14) ^ 6) > 4 && composer.changed(z12)) || (i10 & 6) == 4) | composer.changed(density) | ((((i10 & 896) ^ RendererCapabilities.DECODER_SUPPORT_MASK) > 256 && composer.changed(sheetValue2)) || (i10 & RendererCapabilities.DECODER_SUPPORT_MASK) == 256) | ((((i10 & 112) ^ 48) > 32 && composer.changed(cVar2)) || (i10 & 48) == 32) | ((((i10 & 7168) ^ 3072) > 2048 && composer.changed(z13)) || (i10 & 3072) == 2048);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            Object sheetDefaultsKt$rememberSheetState$2$1 = new SheetDefaultsKt$rememberSheetState$2$1(z12, density, sheetValue2, cVar2, z13);
            composer.updateRememberedValue(sheetDefaultsKt$rememberSheetState$2$1);
            objRememberedValue = sheetDefaultsKt$rememberSheetState$2$1;
        }
        SheetState sheetState = (SheetState) RememberSaveableKt.m3583rememberSaveable(objArr, (Saver) Saver, (String) null, (s9.a) objRememberedValue, composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return sheetState;
    }
}
