package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class IconButtonColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long contentColor;
    private final long disabledContainerColor;
    private final long disabledContentColor;

    public /* synthetic */ IconButtonColors(long j10, long j11, long j12, long j13, k kVar) {
        this(j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: copy-jRlVdoo$default, reason: not valid java name */
    public static /* synthetic */ IconButtonColors m1880copyjRlVdoo$default(IconButtonColors iconButtonColors, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = iconButtonColors.containerColor;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = iconButtonColors.contentColor;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = iconButtonColors.disabledContainerColor;
        }
        return iconButtonColors.m1883copyjRlVdoo(j14, j15, j12, (i10 & 8) != 0 ? iconButtonColors.disabledContentColor : j13);
    }

    @Stable
    /* JADX INFO: renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1881containerColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.containerColor : this.disabledContainerColor;
    }

    @Stable
    /* JADX INFO: renamed from: contentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1882contentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.contentColor : this.disabledContentColor;
    }

    /* JADX INFO: renamed from: copy-jRlVdoo, reason: not valid java name */
    public final IconButtonColors m1883copyjRlVdoo(long j10, long j11, long j12, long j13) {
        return new IconButtonColors(j10 != 16 ? j10 : this.containerColor, j11 != 16 ? j11 : this.contentColor, j12 != 16 ? j12 : this.disabledContainerColor, j13 != 16 ? j13 : this.disabledContentColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof IconButtonColors)) {
            return false;
        }
        IconButtonColors iconButtonColors = (IconButtonColors) obj;
        return Color.m4133equalsimpl0(this.containerColor, iconButtonColors.containerColor) && Color.m4133equalsimpl0(this.contentColor, iconButtonColors.contentColor) && Color.m4133equalsimpl0(this.disabledContainerColor, iconButtonColors.disabledContainerColor) && Color.m4133equalsimpl0(this.disabledContentColor, iconButtonColors.disabledContentColor);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1884getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m1885getContentColor0d7_KjU() {
        return this.contentColor;
    }

    /* JADX INFO: renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1886getDisabledContainerColor0d7_KjU() {
        return this.disabledContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledContentColor-0d7_KjU, reason: not valid java name */
    public final long m1887getDisabledContentColor0d7_KjU() {
        return this.disabledContentColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.disabledContentColor) + androidx.compose.foundation.b.e(this.disabledContainerColor, androidx.compose.foundation.b.e(this.contentColor, Color.m4139hashCodeimpl(this.containerColor) * 31, 31), 31);
    }

    private IconButtonColors(long j10, long j11, long j12, long j13) {
        this.containerColor = j10;
        this.contentColor = j11;
        this.disabledContainerColor = j12;
        this.disabledContentColor = j13;
    }
}
