package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class ChipColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long disabledContainerColor;
    private final long disabledLabelColor;
    private final long disabledLeadingIconContentColor;
    private final long disabledTrailingIconContentColor;
    private final long labelColor;
    private final long leadingIconContentColor;
    private final long trailingIconContentColor;

    public /* synthetic */ ChipColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, k kVar) {
        this(j10, j11, j12, j13, j14, j15, j16, j17);
    }

    /* JADX INFO: renamed from: copy-FD3wquc$default, reason: not valid java name */
    public static /* synthetic */ ChipColors m1591copyFD3wquc$default(ChipColors chipColors, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, int i10, Object obj) {
        long j18;
        long j19;
        long j20 = (i10 & 1) != 0 ? chipColors.containerColor : j10;
        long j21 = (i10 & 2) != 0 ? chipColors.labelColor : j11;
        long j22 = (i10 & 4) != 0 ? chipColors.leadingIconContentColor : j12;
        long j23 = (i10 & 8) != 0 ? chipColors.trailingIconContentColor : j13;
        long j24 = (i10 & 16) != 0 ? chipColors.disabledContainerColor : j14;
        long j25 = (i10 & 32) != 0 ? chipColors.disabledLabelColor : j15;
        long j26 = (i10 & 64) != 0 ? chipColors.disabledLeadingIconContentColor : j16;
        if ((i10 & 128) != 0) {
            j18 = chipColors.disabledTrailingIconContentColor;
            j19 = j20;
        } else {
            j18 = j17;
            j19 = j20;
        }
        return chipColors.m1593copyFD3wquc(j19, j21, j22, j23, j24, j25, j26, j18);
    }

    @Stable
    /* JADX INFO: renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1592containerColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.containerColor : this.disabledContainerColor;
    }

    /* JADX INFO: renamed from: copy-FD3wquc, reason: not valid java name */
    public final ChipColors m1593copyFD3wquc(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        return new ChipColors(j10 != 16 ? j10 : this.containerColor, j11 != 16 ? j11 : this.labelColor, j12 != 16 ? j12 : this.leadingIconContentColor, j13 != 16 ? j13 : this.trailingIconContentColor, j14 != 16 ? j14 : this.disabledContainerColor, j15 != 16 ? j15 : this.disabledLabelColor, j16 != 16 ? j16 : this.disabledLeadingIconContentColor, j17 != 16 ? j17 : this.disabledTrailingIconContentColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ChipColors)) {
            return false;
        }
        ChipColors chipColors = (ChipColors) obj;
        return Color.m4133equalsimpl0(this.containerColor, chipColors.containerColor) && Color.m4133equalsimpl0(this.labelColor, chipColors.labelColor) && Color.m4133equalsimpl0(this.leadingIconContentColor, chipColors.leadingIconContentColor) && Color.m4133equalsimpl0(this.trailingIconContentColor, chipColors.trailingIconContentColor) && Color.m4133equalsimpl0(this.disabledContainerColor, chipColors.disabledContainerColor) && Color.m4133equalsimpl0(this.disabledLabelColor, chipColors.disabledLabelColor) && Color.m4133equalsimpl0(this.disabledLeadingIconContentColor, chipColors.disabledLeadingIconContentColor) && Color.m4133equalsimpl0(this.disabledTrailingIconContentColor, chipColors.disabledTrailingIconContentColor);
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1594getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1595getDisabledContainerColor0d7_KjU() {
        return this.disabledContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1596getDisabledLabelColor0d7_KjU() {
        return this.disabledLabelColor;
    }

    /* JADX INFO: renamed from: getDisabledLeadingIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1597getDisabledLeadingIconContentColor0d7_KjU() {
        return this.disabledLeadingIconContentColor;
    }

    /* JADX INFO: renamed from: getDisabledTrailingIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1598getDisabledTrailingIconContentColor0d7_KjU() {
        return this.disabledTrailingIconContentColor;
    }

    /* JADX INFO: renamed from: getLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1599getLabelColor0d7_KjU() {
        return this.labelColor;
    }

    /* JADX INFO: renamed from: getLeadingIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1600getLeadingIconContentColor0d7_KjU() {
        return this.leadingIconContentColor;
    }

    /* JADX INFO: renamed from: getTrailingIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m1601getTrailingIconContentColor0d7_KjU() {
        return this.trailingIconContentColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.disabledTrailingIconContentColor) + androidx.compose.foundation.b.e(this.disabledLeadingIconContentColor, androidx.compose.foundation.b.e(this.disabledLabelColor, androidx.compose.foundation.b.e(this.disabledContainerColor, androidx.compose.foundation.b.e(this.trailingIconContentColor, androidx.compose.foundation.b.e(this.leadingIconContentColor, androidx.compose.foundation.b.e(this.labelColor, Color.m4139hashCodeimpl(this.containerColor) * 31, 31), 31), 31), 31), 31), 31);
    }

    @Stable
    /* JADX INFO: renamed from: labelColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1602labelColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.labelColor : this.disabledLabelColor;
    }

    @Stable
    /* JADX INFO: renamed from: leadingIconContentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1603leadingIconContentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.leadingIconContentColor : this.disabledLeadingIconContentColor;
    }

    @Stable
    /* JADX INFO: renamed from: trailingIconContentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1604trailingIconContentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.trailingIconContentColor : this.disabledTrailingIconContentColor;
    }

    private ChipColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.containerColor = j10;
        this.labelColor = j11;
        this.leadingIconContentColor = j12;
        this.trailingIconContentColor = j13;
        this.disabledContainerColor = j14;
        this.disabledLabelColor = j15;
        this.disabledLeadingIconContentColor = j16;
        this.disabledTrailingIconContentColor = j17;
    }
}
