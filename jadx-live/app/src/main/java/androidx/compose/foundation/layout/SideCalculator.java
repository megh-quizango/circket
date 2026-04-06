package androidx.compose.foundation.layout;

import android.graphics.Insets;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(30)
interface SideCalculator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SideCalculator$Companion$LeftSideCalculator$1 LeftSideCalculator = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            public Insets adjustInsets(Insets insets, int i10) {
                return Insets.of(i10, insets.top, insets.right, insets.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo719consumedOffsetsMKHz9U(long j10) {
                return androidx.compose.ui.geometry.OffsetKt.Offset(Offset.m3888getXimpl(j10), 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo720consumedVelocityQWom1Mo(long j10, float f) {
                return VelocityKt.Velocity(Velocity.m7077getXimpl(j10) - f, 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public float motionOf(float f, float f8) {
                return f;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public int valueOf(Insets insets) {
                return insets.left;
            }
        };
        private static final SideCalculator$Companion$TopSideCalculator$1 TopSideCalculator = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$TopSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            public Insets adjustInsets(Insets insets, int i10) {
                return Insets.of(insets.left, i10, insets.right, insets.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo719consumedOffsetsMKHz9U(long j10) {
                return androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, Offset.m3889getYimpl(j10));
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo720consumedVelocityQWom1Mo(long j10, float f) {
                return VelocityKt.Velocity(0.0f, Velocity.m7078getYimpl(j10) - f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public float motionOf(float f, float f8) {
                return f8;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public int valueOf(Insets insets) {
                return insets.top;
            }
        };
        private static final SideCalculator$Companion$RightSideCalculator$1 RightSideCalculator = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            public Insets adjustInsets(Insets insets, int i10) {
                return Insets.of(insets.left, insets.top, i10, insets.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo719consumedOffsetsMKHz9U(long j10) {
                return androidx.compose.ui.geometry.OffsetKt.Offset(Offset.m3888getXimpl(j10), 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo720consumedVelocityQWom1Mo(long j10, float f) {
                return VelocityKt.Velocity(Velocity.m7077getXimpl(j10) + f, 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public float motionOf(float f, float f8) {
                return -f;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public int valueOf(Insets insets) {
                return insets.right;
            }
        };
        private static final SideCalculator$Companion$BottomSideCalculator$1 BottomSideCalculator = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$BottomSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            public Insets adjustInsets(Insets insets, int i10) {
                return Insets.of(insets.left, insets.top, insets.right, i10);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo719consumedOffsetsMKHz9U(long j10) {
                return androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, Offset.m3889getYimpl(j10));
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo720consumedVelocityQWom1Mo(long j10, float f) {
                return VelocityKt.Velocity(0.0f, Velocity.m7078getYimpl(j10) + f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public float motionOf(float f, float f8) {
                return -f8;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public int valueOf(Insets insets) {
                return insets.bottom;
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: chooseCalculator-ni1skBw, reason: not valid java name */
        public final SideCalculator m721chooseCalculatorni1skBw(int i10, LayoutDirection layoutDirection) {
            WindowInsetsSides.Companion companion = WindowInsetsSides.Companion;
            if (WindowInsetsSides.m773equalsimpl0(i10, companion.m787getLeftJoeWqyM())) {
                return LeftSideCalculator;
            }
            if (WindowInsetsSides.m773equalsimpl0(i10, companion.m790getTopJoeWqyM())) {
                return TopSideCalculator;
            }
            if (WindowInsetsSides.m773equalsimpl0(i10, companion.m788getRightJoeWqyM())) {
                return RightSideCalculator;
            }
            if (WindowInsetsSides.m773equalsimpl0(i10, companion.m784getBottomJoeWqyM())) {
                return BottomSideCalculator;
            }
            if (WindowInsetsSides.m773equalsimpl0(i10, companion.m789getStartJoeWqyM())) {
                return layoutDirection == LayoutDirection.Ltr ? LeftSideCalculator : RightSideCalculator;
            }
            if (WindowInsetsSides.m773equalsimpl0(i10, companion.m785getEndJoeWqyM())) {
                return layoutDirection == LayoutDirection.Ltr ? RightSideCalculator : LeftSideCalculator;
            }
            throw new IllegalStateException("Only Left, Top, Right, Bottom, Start and End are allowed");
        }
    }

    Insets adjustInsets(Insets insets, int i10);

    /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U, reason: not valid java name */
    long mo719consumedOffsetsMKHz9U(long j10);

    /* JADX INFO: renamed from: consumedVelocity-QWom1Mo, reason: not valid java name */
    long mo720consumedVelocityQWom1Mo(long j10, float f);

    default float hideMotion(float f, float f8) {
        float fMotionOf = motionOf(f, f8);
        if (fMotionOf > 0.0f) {
            return 0.0f;
        }
        return fMotionOf;
    }

    float motionOf(float f, float f8);

    default float showMotion(float f, float f8) {
        float fMotionOf = motionOf(f, f8);
        if (fMotionOf < 0.0f) {
            return 0.0f;
        }
        return fMotionOf;
    }

    int valueOf(Insets insets);
}
