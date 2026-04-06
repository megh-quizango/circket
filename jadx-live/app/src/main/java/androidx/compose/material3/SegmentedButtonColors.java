package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class SegmentedButtonColors {
    public static final int $stable = 0;
    private final long activeBorderColor;
    private final long activeContainerColor;
    private final long activeContentColor;
    private final long disabledActiveBorderColor;
    private final long disabledActiveContainerColor;
    private final long disabledActiveContentColor;
    private final long disabledInactiveBorderColor;
    private final long disabledInactiveContainerColor;
    private final long disabledInactiveContentColor;
    private final long inactiveBorderColor;
    private final long inactiveContainerColor;
    private final long inactiveContentColor;

    public /* synthetic */ SegmentedButtonColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, k kVar) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21);
    }

    /* JADX INFO: renamed from: copy-2qZNXz8$default, reason: not valid java name */
    public static /* synthetic */ SegmentedButtonColors m2192copy2qZNXz8$default(SegmentedButtonColors segmentedButtonColors, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, int i10, Object obj) {
        long j22;
        long j23;
        long j24 = (i10 & 1) != 0 ? segmentedButtonColors.activeContainerColor : j10;
        long j25 = (i10 & 2) != 0 ? segmentedButtonColors.activeContentColor : j11;
        long j26 = (i10 & 4) != 0 ? segmentedButtonColors.activeBorderColor : j12;
        long j27 = (i10 & 8) != 0 ? segmentedButtonColors.inactiveContainerColor : j13;
        long j28 = (i10 & 16) != 0 ? segmentedButtonColors.inactiveContentColor : j14;
        long j29 = (i10 & 32) != 0 ? segmentedButtonColors.inactiveBorderColor : j15;
        long j30 = (i10 & 64) != 0 ? segmentedButtonColors.disabledActiveContainerColor : j16;
        long j31 = j24;
        long j32 = (i10 & 128) != 0 ? segmentedButtonColors.disabledActiveContentColor : j17;
        long j33 = (i10 & 256) != 0 ? segmentedButtonColors.disabledActiveBorderColor : j18;
        long j34 = (i10 & 512) != 0 ? segmentedButtonColors.disabledInactiveContainerColor : j19;
        long j35 = (i10 & 1024) != 0 ? segmentedButtonColors.disabledInactiveContentColor : j20;
        if ((i10 & 2048) != 0) {
            j23 = j35;
            j22 = segmentedButtonColors.disabledInactiveBorderColor;
        } else {
            j22 = j21;
            j23 = j35;
        }
        return segmentedButtonColors.m2196copy2qZNXz8(j31, j25, j26, j27, j28, j29, j30, j32, j33, j34, j23, j22);
    }

    @Stable
    /* JADX INFO: renamed from: borderColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2193borderColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return (z10 && z11) ? this.activeBorderColor : (!z10 || z11) ? (z10 || !z11) ? this.disabledInactiveBorderColor : this.disabledActiveBorderColor : this.inactiveBorderColor;
    }

    @Stable
    /* JADX INFO: renamed from: containerColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2194containerColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return (z10 && z11) ? this.activeContainerColor : (!z10 || z11) ? (z10 || !z11) ? this.disabledInactiveContainerColor : this.disabledActiveContainerColor : this.inactiveContainerColor;
    }

    @Stable
    /* JADX INFO: renamed from: contentColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2195contentColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return (z10 && z11) ? this.activeContentColor : (!z10 || z11) ? (z10 || !z11) ? this.disabledInactiveContentColor : this.disabledActiveContentColor : this.inactiveContentColor;
    }

    /* JADX INFO: renamed from: copy-2qZNXz8, reason: not valid java name */
    public final SegmentedButtonColors m2196copy2qZNXz8(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        return new SegmentedButtonColors(j10 != 16 ? j10 : this.activeContainerColor, j11 != 16 ? j11 : this.activeContentColor, j12 != 16 ? j12 : this.activeBorderColor, j13 != 16 ? j13 : this.inactiveContainerColor, j14 != 16 ? j14 : this.inactiveContentColor, j15 != 16 ? j15 : this.inactiveBorderColor, j16 != 16 ? j16 : this.disabledActiveContainerColor, j17 != 16 ? j17 : this.disabledActiveContentColor, j18 != 16 ? j18 : this.disabledActiveBorderColor, j19 != 16 ? j19 : this.disabledInactiveContainerColor, j20 != 16 ? j20 : this.disabledInactiveContentColor, j21 != 16 ? j21 : this.disabledInactiveBorderColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SegmentedButtonColors.class != obj.getClass()) {
            return false;
        }
        SegmentedButtonColors segmentedButtonColors = (SegmentedButtonColors) obj;
        return Color.m4133equalsimpl0(this.activeBorderColor, segmentedButtonColors.activeBorderColor) && Color.m4133equalsimpl0(this.activeContentColor, segmentedButtonColors.activeContentColor) && Color.m4133equalsimpl0(this.activeContainerColor, segmentedButtonColors.activeContainerColor) && Color.m4133equalsimpl0(this.inactiveBorderColor, segmentedButtonColors.inactiveBorderColor) && Color.m4133equalsimpl0(this.inactiveContentColor, segmentedButtonColors.inactiveContentColor) && Color.m4133equalsimpl0(this.inactiveContainerColor, segmentedButtonColors.inactiveContainerColor) && Color.m4133equalsimpl0(this.disabledActiveBorderColor, segmentedButtonColors.disabledActiveBorderColor) && Color.m4133equalsimpl0(this.disabledActiveContentColor, segmentedButtonColors.disabledActiveContentColor) && Color.m4133equalsimpl0(this.disabledActiveContainerColor, segmentedButtonColors.disabledActiveContainerColor) && Color.m4133equalsimpl0(this.disabledInactiveBorderColor, segmentedButtonColors.disabledInactiveBorderColor) && Color.m4133equalsimpl0(this.disabledInactiveContentColor, segmentedButtonColors.disabledInactiveContentColor) && Color.m4133equalsimpl0(this.disabledInactiveContainerColor, segmentedButtonColors.disabledInactiveContainerColor);
    }

    /* JADX INFO: renamed from: getActiveBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2197getActiveBorderColor0d7_KjU() {
        return this.activeBorderColor;
    }

    /* JADX INFO: renamed from: getActiveContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2198getActiveContainerColor0d7_KjU() {
        return this.activeContainerColor;
    }

    /* JADX INFO: renamed from: getActiveContentColor-0d7_KjU, reason: not valid java name */
    public final long m2199getActiveContentColor0d7_KjU() {
        return this.activeContentColor;
    }

    /* JADX INFO: renamed from: getDisabledActiveBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2200getDisabledActiveBorderColor0d7_KjU() {
        return this.disabledActiveBorderColor;
    }

    /* JADX INFO: renamed from: getDisabledActiveContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2201getDisabledActiveContainerColor0d7_KjU() {
        return this.disabledActiveContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledActiveContentColor-0d7_KjU, reason: not valid java name */
    public final long m2202getDisabledActiveContentColor0d7_KjU() {
        return this.disabledActiveContentColor;
    }

    /* JADX INFO: renamed from: getDisabledInactiveBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2203getDisabledInactiveBorderColor0d7_KjU() {
        return this.disabledInactiveBorderColor;
    }

    /* JADX INFO: renamed from: getDisabledInactiveContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2204getDisabledInactiveContainerColor0d7_KjU() {
        return this.disabledInactiveContainerColor;
    }

    /* JADX INFO: renamed from: getDisabledInactiveContentColor-0d7_KjU, reason: not valid java name */
    public final long m2205getDisabledInactiveContentColor0d7_KjU() {
        return this.disabledInactiveContentColor;
    }

    /* JADX INFO: renamed from: getInactiveBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2206getInactiveBorderColor0d7_KjU() {
        return this.inactiveBorderColor;
    }

    /* JADX INFO: renamed from: getInactiveContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2207getInactiveContainerColor0d7_KjU() {
        return this.inactiveContainerColor;
    }

    /* JADX INFO: renamed from: getInactiveContentColor-0d7_KjU, reason: not valid java name */
    public final long m2208getInactiveContentColor0d7_KjU() {
        return this.inactiveContentColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.disabledInactiveContainerColor) + androidx.compose.foundation.b.e(this.disabledInactiveContentColor, androidx.compose.foundation.b.e(this.disabledInactiveBorderColor, androidx.compose.foundation.b.e(this.disabledActiveContainerColor, androidx.compose.foundation.b.e(this.disabledActiveContentColor, androidx.compose.foundation.b.e(this.disabledActiveBorderColor, androidx.compose.foundation.b.e(this.inactiveContainerColor, androidx.compose.foundation.b.e(this.inactiveContentColor, androidx.compose.foundation.b.e(this.inactiveBorderColor, androidx.compose.foundation.b.e(this.activeContainerColor, androidx.compose.foundation.b.e(this.activeContentColor, Color.m4139hashCodeimpl(this.activeBorderColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    private SegmentedButtonColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this.activeContainerColor = j10;
        this.activeContentColor = j11;
        this.activeBorderColor = j12;
        this.inactiveContainerColor = j13;
        this.inactiveContentColor = j14;
        this.inactiveBorderColor = j15;
        this.disabledActiveContainerColor = j16;
        this.disabledActiveContentColor = j17;
        this.disabledActiveBorderColor = j18;
        this.disabledInactiveContainerColor = j19;
        this.disabledInactiveContentColor = j20;
        this.disabledInactiveBorderColor = j21;
    }
}
