package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public interface PaddingValues {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Immutable
    public static final class Absolute implements PaddingValues {
        public static final int $stable = 0;
        private final float bottom;
        private final float left;
        private final float right;
        private final float top;

        public /* synthetic */ Absolute(float f, float f8, float f10, float f11, k kVar) {
            this(f, f8, f10, f11);
        }

        @Stable
        /* JADX INFO: renamed from: getBottom-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m706getBottomD9Ej5fM$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getLeft-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m707getLeftD9Ej5fM$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getRight-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m708getRightD9Ej5fM$annotations() {
        }

        @Stable
        /* JADX INFO: renamed from: getTop-D9Ej5fM$annotations, reason: not valid java name */
        private static /* synthetic */ void m709getTopD9Ej5fM$annotations() {
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM */
        public float mo643calculateBottomPaddingD9Ej5fM() {
            return this.bottom;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM */
        public float mo644calculateLeftPaddingu2uoSUM(LayoutDirection layoutDirection) {
            return this.left;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM */
        public float mo645calculateRightPaddingu2uoSUM(LayoutDirection layoutDirection) {
            return this.right;
        }

        @Override // androidx.compose.foundation.layout.PaddingValues
        /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM */
        public float mo646calculateTopPaddingD9Ej5fM() {
            return this.top;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Absolute)) {
                return false;
            }
            Absolute absolute = (Absolute) obj;
            return Dp.m6844equalsimpl0(this.left, absolute.left) && Dp.m6844equalsimpl0(this.top, absolute.top) && Dp.m6844equalsimpl0(this.right, absolute.right) && Dp.m6844equalsimpl0(this.bottom, absolute.bottom);
        }

        public int hashCode() {
            return Dp.m6845hashCodeimpl(this.bottom) + b.b(this.right, b.b(this.top, Dp.m6845hashCodeimpl(this.left) * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PaddingValues.Absolute(left=");
            a5.a.y(sb, ", top=", this.left);
            a5.a.y(sb, ", right=", this.top);
            a5.a.y(sb, ", bottom=", this.right);
            sb.append((Object) Dp.m6850toStringimpl(this.bottom));
            sb.append(')');
            return sb.toString();
        }

        private Absolute(float f, float f8, float f10, float f11) {
            this.left = f;
            this.top = f8;
            this.right = f10;
            this.bottom = f11;
            if (f < 0.0f) {
                throw new IllegalArgumentException("Left padding must be non-negative");
            }
            if (f8 < 0.0f) {
                throw new IllegalArgumentException("Top padding must be non-negative");
            }
            if (f10 < 0.0f) {
                throw new IllegalArgumentException("Right padding must be non-negative");
            }
            if (f11 < 0.0f) {
                throw new IllegalArgumentException("Bottom padding must be non-negative");
            }
        }

        public /* synthetic */ Absolute(float f, float f8, float f10, float f11, int i10, k kVar) {
            this((i10 & 1) != 0 ? Dp.m6839constructorimpl(0) : f, (i10 & 2) != 0 ? Dp.m6839constructorimpl(0) : f8, (i10 & 4) != 0 ? Dp.m6839constructorimpl(0) : f10, (i10 & 8) != 0 ? Dp.m6839constructorimpl(0) : f11, null);
        }
    }

    /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM */
    float mo643calculateBottomPaddingD9Ej5fM();

    /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM */
    float mo644calculateLeftPaddingu2uoSUM(LayoutDirection layoutDirection);

    /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM */
    float mo645calculateRightPaddingu2uoSUM(LayoutDirection layoutDirection);

    /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM */
    float mo646calculateTopPaddingD9Ej5fM();
}
