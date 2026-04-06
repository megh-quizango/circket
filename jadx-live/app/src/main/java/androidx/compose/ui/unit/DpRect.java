package androidx.compose.ui.unit;

import a5.a;
import androidx.compose.foundation.b;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class DpRect {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ DpRect(float f, float f8, float f10, float f11, k kVar) {
        this(f, f8, f10, f11);
    }

    /* JADX INFO: renamed from: copy-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ DpRect m6911copya9UjIt4$default(DpRect dpRect, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = dpRect.left;
        }
        if ((i10 & 2) != 0) {
            f8 = dpRect.top;
        }
        if ((i10 & 4) != 0) {
            f10 = dpRect.right;
        }
        if ((i10 & 8) != 0) {
            f11 = dpRect.bottom;
        }
        return dpRect.m6920copya9UjIt4(f, f8, f10, f11);
    }

    @Stable
    /* JADX INFO: renamed from: getBottom-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m6912getBottomD9Ej5fM$annotations() {
    }

    @Stable
    /* JADX INFO: renamed from: getLeft-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m6913getLeftD9Ej5fM$annotations() {
    }

    @Stable
    /* JADX INFO: renamed from: getRight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m6914getRightD9Ej5fM$annotations() {
    }

    @Stable
    /* JADX INFO: renamed from: getTop-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m6915getTopD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m6916component1D9Ej5fM() {
        return this.left;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public final float m6917component2D9Ej5fM() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name */
    public final float m6918component3D9Ej5fM() {
        return this.right;
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    public final float m6919component4D9Ej5fM() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: copy-a9UjIt4, reason: not valid java name */
    public final DpRect m6920copya9UjIt4(float f, float f8, float f10, float f11) {
        return new DpRect(f, f8, f10, f11, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DpRect)) {
            return false;
        }
        DpRect dpRect = (DpRect) obj;
        return Dp.m6844equalsimpl0(this.left, dpRect.left) && Dp.m6844equalsimpl0(this.top, dpRect.top) && Dp.m6844equalsimpl0(this.right, dpRect.right) && Dp.m6844equalsimpl0(this.bottom, dpRect.bottom);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m6921getBottomD9Ej5fM() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getLeft-D9Ej5fM, reason: not valid java name */
    public final float m6922getLeftD9Ej5fM() {
        return this.left;
    }

    /* JADX INFO: renamed from: getRight-D9Ej5fM, reason: not valid java name */
    public final float m6923getRightD9Ej5fM() {
        return this.right;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m6924getTopD9Ej5fM() {
        return this.top;
    }

    public int hashCode() {
        return Dp.m6845hashCodeimpl(this.bottom) + b.b(this.right, b.b(this.top, Dp.m6845hashCodeimpl(this.left) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DpRect(left=");
        a.y(sb, ", top=", this.left);
        a.y(sb, ", right=", this.top);
        a.y(sb, ", bottom=", this.right);
        sb.append((Object) Dp.m6850toStringimpl(this.bottom));
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ DpRect(long j10, long j11, k kVar) {
        this(j10, j11);
    }

    private DpRect(float f, float f8, float f10, float f11) {
        this.left = f;
        this.top = f8;
        this.right = f10;
        this.bottom = f11;
    }

    private DpRect(long j10, long j11) {
        this(DpOffset.m6900getXD9Ej5fM(j10), DpOffset.m6902getYD9Ej5fM(j10), Dp.m6839constructorimpl(DpSize.m6937getWidthD9Ej5fM(j11) + DpOffset.m6900getXD9Ej5fM(j10)), Dp.m6839constructorimpl(DpSize.m6935getHeightD9Ej5fM(j11) + DpOffset.m6902getYD9Ej5fM(j10)), null);
    }
}
