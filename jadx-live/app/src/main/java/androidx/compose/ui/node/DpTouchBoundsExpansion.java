package androidx.compose.ui.node;

import androidx.compose.foundation.b;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class DpTouchBoundsExpansion {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final float bottom;
    private final float end;
    private final boolean isLayoutDirectionAware;
    private final float start;
    private final float top;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: Absolute-a9UjIt4$default, reason: not valid java name */
        public static /* synthetic */ DpTouchBoundsExpansion m5733Absolutea9UjIt4$default(Companion companion, float f, float f8, float f10, float f11, int i10, Object obj) {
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
            return companion.m5734Absolutea9UjIt4(f, f8, f10, f11);
        }

        /* JADX INFO: renamed from: Absolute-a9UjIt4, reason: not valid java name */
        public final DpTouchBoundsExpansion m5734Absolutea9UjIt4(float f, float f8, float f10, float f11) {
            return new DpTouchBoundsExpansion(f, f8, f10, f11, false, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ DpTouchBoundsExpansion(float f, float f8, float f10, float f11, boolean z10, k kVar) {
        this(f, f8, f10, f11, z10);
    }

    /* JADX INFO: renamed from: copy-lDy3nrA$default, reason: not valid java name */
    public static /* synthetic */ DpTouchBoundsExpansion m5722copylDy3nrA$default(DpTouchBoundsExpansion dpTouchBoundsExpansion, float f, float f8, float f10, float f11, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = dpTouchBoundsExpansion.start;
        }
        if ((i10 & 2) != 0) {
            f8 = dpTouchBoundsExpansion.top;
        }
        if ((i10 & 4) != 0) {
            f10 = dpTouchBoundsExpansion.end;
        }
        if ((i10 & 8) != 0) {
            f11 = dpTouchBoundsExpansion.bottom;
        }
        if ((i10 & 16) != 0) {
            z10 = dpTouchBoundsExpansion.isLayoutDirectionAware;
        }
        boolean z11 = z10;
        float f12 = f10;
        return dpTouchBoundsExpansion.m5727copylDy3nrA(f, f8, f12, f11, z11);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m5723component1D9Ej5fM() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public final float m5724component2D9Ej5fM() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name */
    public final float m5725component3D9Ej5fM() {
        return this.end;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    public final float m5726component4D9Ej5fM() {
        return this.bottom;
    }

    public final boolean component5() {
        return this.isLayoutDirectionAware;
    }

    /* JADX INFO: renamed from: copy-lDy3nrA, reason: not valid java name */
    public final DpTouchBoundsExpansion m5727copylDy3nrA(float f, float f8, float f10, float f11, boolean z10) {
        return new DpTouchBoundsExpansion(f, f8, f10, f11, z10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpTouchBoundsExpansion)) {
            return false;
        }
        DpTouchBoundsExpansion dpTouchBoundsExpansion = (DpTouchBoundsExpansion) obj;
        return Dp.m6844equalsimpl0(this.start, dpTouchBoundsExpansion.start) && Dp.m6844equalsimpl0(this.top, dpTouchBoundsExpansion.top) && Dp.m6844equalsimpl0(this.end, dpTouchBoundsExpansion.end) && Dp.m6844equalsimpl0(this.bottom, dpTouchBoundsExpansion.bottom) && this.isLayoutDirectionAware == dpTouchBoundsExpansion.isLayoutDirectionAware;
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m5728getBottomD9Ej5fM() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m5729getEndD9Ej5fM() {
        return this.end;
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m5730getStartD9Ej5fM() {
        return this.start;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m5731getTopD9Ej5fM() {
        return this.top;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isLayoutDirectionAware) + b.b(this.bottom, b.b(this.end, b.b(this.top, Dp.m6845hashCodeimpl(this.start) * 31, 31), 31), 31);
    }

    public final boolean isLayoutDirectionAware() {
        return this.isLayoutDirectionAware;
    }

    /* JADX INFO: renamed from: roundToTouchBoundsExpansion-TW6G1oQ, reason: not valid java name */
    public final long m5732roundToTouchBoundsExpansionTW6G1oQ(Density density) {
        return TouchBoundsExpansion.m5940constructorimpl(TouchBoundsExpansion.Companion.pack$ui_release(density.mo368roundToPx0680j_4(this.start), density.mo368roundToPx0680j_4(this.top), density.mo368roundToPx0680j_4(this.end), density.mo368roundToPx0680j_4(this.bottom), this.isLayoutDirectionAware));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DpTouchBoundsExpansion(start=");
        a5.a.y(sb, ", top=", this.start);
        a5.a.y(sb, ", end=", this.top);
        a5.a.y(sb, ", bottom=", this.end);
        a5.a.y(sb, ", isLayoutDirectionAware=", this.bottom);
        return a5.a.n(sb, this.isLayoutDirectionAware, ')');
    }

    private DpTouchBoundsExpansion(float f, float f8, float f10, float f11, boolean z10) {
        this.start = f;
        this.top = f8;
        this.end = f10;
        this.bottom = f11;
        this.isLayoutDirectionAware = z10;
        if (!(f >= 0.0f)) {
            InlineClassHelperKt.throwIllegalArgumentException("Left must be non-negative");
        }
        if (!(f8 >= 0.0f)) {
            InlineClassHelperKt.throwIllegalArgumentException("Top must be non-negative");
        }
        if (!(f10 >= 0.0f)) {
            InlineClassHelperKt.throwIllegalArgumentException("Right must be non-negative");
        }
        if (f11 >= 0.0f) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Bottom must be non-negative");
    }
}
