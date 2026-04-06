package androidx.compose.ui.unit;

import a5.a;
import androidx.compose.foundation.b;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class IntRect {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final IntRect Zero = new IntRect(0, 0, 0, 0);
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        @Stable
        public static /* synthetic */ void getZero$annotations() {
        }

        public final IntRect getZero() {
            return IntRect.Zero;
        }

        private Companion() {
        }
    }

    public IntRect(int i10, int i11, int i12, int i13) {
        this.left = i10;
        this.top = i11;
        this.right = i12;
        this.bottom = i13;
    }

    public static /* synthetic */ IntRect copy$default(IntRect intRect, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = intRect.left;
        }
        if ((i14 & 2) != 0) {
            i11 = intRect.top;
        }
        if ((i14 & 4) != 0) {
            i12 = intRect.right;
        }
        if ((i14 & 8) != 0) {
            i13 = intRect.bottom;
        }
        return intRect.copy(i10, i11, i12, i13);
    }

    @Stable
    public static /* synthetic */ void getBottom$annotations() {
    }

    @Stable
    public static /* synthetic */ void getHeight$annotations() {
    }

    @Stable
    public static /* synthetic */ void getLeft$annotations() {
    }

    @Stable
    public static /* synthetic */ void getRight$annotations() {
    }

    @Stable
    /* JADX INFO: renamed from: getSize-YbymL2g$annotations, reason: not valid java name */
    public static /* synthetic */ void m6986getSizeYbymL2g$annotations() {
    }

    @Stable
    public static /* synthetic */ void getTop$annotations() {
    }

    @Stable
    public static /* synthetic */ void getWidth$annotations() {
    }

    @Stable
    public static /* synthetic */ void isEmpty$annotations() {
    }

    public final int component1() {
        return this.left;
    }

    public final int component2() {
        return this.top;
    }

    public final int component3() {
        return this.right;
    }

    public final int component4() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: contains--gyyYBs, reason: not valid java name */
    public final boolean m6987containsgyyYBs(long j10) {
        return IntOffset.m6967getXimpl(j10) >= this.left && IntOffset.m6967getXimpl(j10) < this.right && IntOffset.m6968getYimpl(j10) >= this.top && IntOffset.m6968getYimpl(j10) < this.bottom;
    }

    public final IntRect copy(int i10, int i11, int i12, int i13) {
        return new IntRect(i10, i11, i12, i13);
    }

    @Stable
    public final IntRect deflate(int i10) {
        return inflate(-i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntRect)) {
            return false;
        }
        IntRect intRect = (IntRect) obj;
        return this.left == intRect.left && this.top == intRect.top && this.right == intRect.right && this.bottom == intRect.bottom;
    }

    public final int getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getBottomCenter-nOcc-ac, reason: not valid java name */
    public final long m6988getBottomCenternOccac() {
        return IntOffset.m6961constructorimpl((((long) ((getWidth() / 2) + this.left)) << 32) | (((long) this.bottom) & 4294967295L));
    }

    /* JADX INFO: renamed from: getBottomLeft-nOcc-ac, reason: not valid java name */
    public final long m6989getBottomLeftnOccac() {
        return IntOffset.m6961constructorimpl((((long) this.bottom) & 4294967295L) | (((long) this.left) << 32));
    }

    /* JADX INFO: renamed from: getBottomRight-nOcc-ac, reason: not valid java name */
    public final long m6990getBottomRightnOccac() {
        return IntOffset.m6961constructorimpl((((long) this.bottom) & 4294967295L) | (((long) this.right) << 32));
    }

    /* JADX INFO: renamed from: getCenter-nOcc-ac, reason: not valid java name */
    public final long m6991getCenternOccac() {
        return IntOffset.m6961constructorimpl((((long) ((getWidth() / 2) + this.left)) << 32) | (((long) ((getHeight() / 2) + this.top)) & 4294967295L));
    }

    /* JADX INFO: renamed from: getCenterLeft-nOcc-ac, reason: not valid java name */
    public final long m6992getCenterLeftnOccac() {
        return IntOffset.m6961constructorimpl((((long) this.left) << 32) | (((long) ((getHeight() / 2) + this.top)) & 4294967295L));
    }

    /* JADX INFO: renamed from: getCenterRight-nOcc-ac, reason: not valid java name */
    public final long m6993getCenterRightnOccac() {
        return IntOffset.m6961constructorimpl((((long) this.right) << 32) | (((long) ((getHeight() / 2) + this.top)) & 4294967295L));
    }

    public final int getHeight() {
        return this.bottom - this.top;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getMaxDimension() {
        return Math.max(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final int getMinDimension() {
        return Math.min(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final int getRight() {
        return this.right;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m6994getSizeYbymL2g() {
        return IntSize.m7005constructorimpl((((long) getHeight()) & 4294967295L) | (((long) getWidth()) << 32));
    }

    public final int getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: getTopCenter-nOcc-ac, reason: not valid java name */
    public final long m6995getTopCenternOccac() {
        return IntOffset.m6961constructorimpl((((long) ((getWidth() / 2) + this.left)) << 32) | (((long) this.top) & 4294967295L));
    }

    /* JADX INFO: renamed from: getTopLeft-nOcc-ac, reason: not valid java name */
    public final long m6996getTopLeftnOccac() {
        return IntOffset.m6961constructorimpl((((long) this.top) & 4294967295L) | (((long) this.left) << 32));
    }

    /* JADX INFO: renamed from: getTopRight-nOcc-ac, reason: not valid java name */
    public final long m6997getTopRightnOccac() {
        return IntOffset.m6961constructorimpl((((long) this.top) & 4294967295L) | (((long) this.right) << 32));
    }

    public final int getWidth() {
        return this.right - this.left;
    }

    public int hashCode() {
        return Integer.hashCode(this.bottom) + b.c(this.right, b.c(this.top, Integer.hashCode(this.left) * 31, 31), 31);
    }

    @Stable
    public final IntRect inflate(int i10) {
        return new IntRect(this.left - i10, this.top - i10, this.right + i10, this.bottom + i10);
    }

    @Stable
    public final IntRect intersect(IntRect intRect) {
        return new IntRect(Math.max(this.left, intRect.left), Math.max(this.top, intRect.top), Math.min(this.right, intRect.right), Math.min(this.bottom, intRect.bottom));
    }

    public final boolean isEmpty() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    public final boolean overlaps(IntRect intRect) {
        return this.right > intRect.left && intRect.right > this.left && this.bottom > intRect.top && intRect.bottom > this.top;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.left);
        sb.append(", ");
        sb.append(this.top);
        sb.append(", ");
        sb.append(this.right);
        sb.append(", ");
        return a.m(sb, this.bottom, ')');
    }

    @Stable
    public final IntRect translate(int i10, int i11) {
        return new IntRect(this.left + i10, this.top + i11, this.right + i10, this.bottom + i11);
    }

    @Stable
    /* JADX INFO: renamed from: translate--gyyYBs, reason: not valid java name */
    public final IntRect m6998translategyyYBs(long j10) {
        return new IntRect(IntOffset.m6967getXimpl(j10) + this.left, IntOffset.m6968getYimpl(j10) + this.top, IntOffset.m6967getXimpl(j10) + this.right, IntOffset.m6968getYimpl(j10) + this.bottom);
    }
}
