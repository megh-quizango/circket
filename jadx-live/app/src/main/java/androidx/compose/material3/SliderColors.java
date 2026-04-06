package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class SliderColors {
    public static final int $stable = 0;
    private final long activeTickColor;
    private final long activeTrackColor;
    private final long disabledActiveTickColor;
    private final long disabledActiveTrackColor;
    private final long disabledInactiveTickColor;
    private final long disabledInactiveTrackColor;
    private final long disabledThumbColor;
    private final long inactiveTickColor;
    private final long inactiveTrackColor;
    private final long thumbColor;

    public /* synthetic */ SliderColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, k kVar) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19);
    }

    /* JADX INFO: renamed from: copy--K518z4$default, reason: not valid java name */
    public static /* synthetic */ SliderColors m2231copyK518z4$default(SliderColors sliderColors, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, int i10, Object obj) {
        long j20;
        long j21;
        long j22 = (i10 & 1) != 0 ? sliderColors.thumbColor : j10;
        long j23 = (i10 & 2) != 0 ? sliderColors.activeTrackColor : j11;
        long j24 = (i10 & 4) != 0 ? sliderColors.activeTickColor : j12;
        long j25 = (i10 & 8) != 0 ? sliderColors.inactiveTrackColor : j13;
        long j26 = (i10 & 16) != 0 ? sliderColors.inactiveTickColor : j14;
        long j27 = (i10 & 32) != 0 ? sliderColors.disabledThumbColor : j15;
        long j28 = (i10 & 64) != 0 ? sliderColors.disabledActiveTrackColor : j16;
        long j29 = j22;
        long j30 = (i10 & 128) != 0 ? sliderColors.disabledActiveTickColor : j17;
        long j31 = (i10 & 256) != 0 ? sliderColors.disabledInactiveTrackColor : j18;
        if ((i10 & 512) != 0) {
            j21 = j31;
            j20 = sliderColors.disabledInactiveTickColor;
        } else {
            j20 = j19;
            j21 = j31;
        }
        return sliderColors.m2232copyK518z4(j29, j23, j24, j25, j26, j27, j28, j30, j21, j20);
    }

    /* JADX INFO: renamed from: copy--K518z4, reason: not valid java name */
    public final SliderColors m2232copyK518z4(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        return new SliderColors(j10 != 16 ? j10 : this.thumbColor, j11 != 16 ? j11 : this.activeTrackColor, j12 != 16 ? j12 : this.activeTickColor, j13 != 16 ? j13 : this.inactiveTrackColor, j14 != 16 ? j14 : this.inactiveTickColor, j15 != 16 ? j15 : this.disabledThumbColor, j16 != 16 ? j16 : this.disabledActiveTrackColor, j17 != 16 ? j17 : this.disabledActiveTickColor, j18 != 16 ? j18 : this.disabledInactiveTrackColor, j19 != 16 ? j19 : this.disabledInactiveTickColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SliderColors)) {
            return false;
        }
        SliderColors sliderColors = (SliderColors) obj;
        return Color.m4133equalsimpl0(this.thumbColor, sliderColors.thumbColor) && Color.m4133equalsimpl0(this.activeTrackColor, sliderColors.activeTrackColor) && Color.m4133equalsimpl0(this.activeTickColor, sliderColors.activeTickColor) && Color.m4133equalsimpl0(this.inactiveTrackColor, sliderColors.inactiveTrackColor) && Color.m4133equalsimpl0(this.inactiveTickColor, sliderColors.inactiveTickColor) && Color.m4133equalsimpl0(this.disabledThumbColor, sliderColors.disabledThumbColor) && Color.m4133equalsimpl0(this.disabledActiveTrackColor, sliderColors.disabledActiveTrackColor) && Color.m4133equalsimpl0(this.disabledActiveTickColor, sliderColors.disabledActiveTickColor) && Color.m4133equalsimpl0(this.disabledInactiveTrackColor, sliderColors.disabledInactiveTrackColor) && Color.m4133equalsimpl0(this.disabledInactiveTickColor, sliderColors.disabledInactiveTickColor);
    }

    /* JADX INFO: renamed from: getActiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m2233getActiveTickColor0d7_KjU() {
        return this.activeTickColor;
    }

    /* JADX INFO: renamed from: getActiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m2234getActiveTrackColor0d7_KjU() {
        return this.activeTrackColor;
    }

    /* JADX INFO: renamed from: getDisabledActiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m2235getDisabledActiveTickColor0d7_KjU() {
        return this.disabledActiveTickColor;
    }

    /* JADX INFO: renamed from: getDisabledActiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m2236getDisabledActiveTrackColor0d7_KjU() {
        return this.disabledActiveTrackColor;
    }

    /* JADX INFO: renamed from: getDisabledInactiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m2237getDisabledInactiveTickColor0d7_KjU() {
        return this.disabledInactiveTickColor;
    }

    /* JADX INFO: renamed from: getDisabledInactiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m2238getDisabledInactiveTrackColor0d7_KjU() {
        return this.disabledInactiveTrackColor;
    }

    /* JADX INFO: renamed from: getDisabledThumbColor-0d7_KjU, reason: not valid java name */
    public final long m2239getDisabledThumbColor0d7_KjU() {
        return this.disabledThumbColor;
    }

    /* JADX INFO: renamed from: getInactiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m2240getInactiveTickColor0d7_KjU() {
        return this.inactiveTickColor;
    }

    /* JADX INFO: renamed from: getInactiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m2241getInactiveTrackColor0d7_KjU() {
        return this.inactiveTrackColor;
    }

    /* JADX INFO: renamed from: getThumbColor-0d7_KjU, reason: not valid java name */
    public final long m2242getThumbColor0d7_KjU() {
        return this.thumbColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.disabledInactiveTickColor) + androidx.compose.foundation.b.e(this.disabledInactiveTrackColor, androidx.compose.foundation.b.e(this.disabledActiveTickColor, androidx.compose.foundation.b.e(this.disabledActiveTrackColor, androidx.compose.foundation.b.e(this.disabledThumbColor, androidx.compose.foundation.b.e(this.inactiveTickColor, androidx.compose.foundation.b.e(this.inactiveTrackColor, androidx.compose.foundation.b.e(this.activeTickColor, androidx.compose.foundation.b.e(this.activeTrackColor, Color.m4139hashCodeimpl(this.thumbColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Stable
    /* JADX INFO: renamed from: thumbColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m2243thumbColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.thumbColor : this.disabledThumbColor;
    }

    @Stable
    /* JADX INFO: renamed from: tickColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2244tickColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return z10 ? z11 ? this.activeTickColor : this.inactiveTickColor : z11 ? this.disabledActiveTickColor : this.disabledInactiveTickColor;
    }

    @Stable
    /* JADX INFO: renamed from: trackColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2245trackColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return z10 ? z11 ? this.activeTrackColor : this.inactiveTrackColor : z11 ? this.disabledActiveTrackColor : this.disabledInactiveTrackColor;
    }

    private SliderColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19) {
        this.thumbColor = j10;
        this.activeTrackColor = j11;
        this.activeTickColor = j12;
        this.inactiveTrackColor = j13;
        this.inactiveTickColor = j14;
        this.disabledThumbColor = j15;
        this.disabledActiveTrackColor = j16;
        this.disabledActiveTickColor = j17;
        this.disabledInactiveTrackColor = j18;
        this.disabledInactiveTickColor = j19;
    }
}
