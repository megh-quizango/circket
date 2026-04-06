package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@ExperimentalMaterial3Api
public final class TimePickerColors {
    public static final int $stable = 0;
    private final long clockDialColor;
    private final long clockDialSelectedContentColor;
    private final long clockDialUnselectedContentColor;
    private final long containerColor;
    private final long periodSelectorBorderColor;
    private final long periodSelectorSelectedContainerColor;
    private final long periodSelectorSelectedContentColor;
    private final long periodSelectorUnselectedContainerColor;
    private final long periodSelectorUnselectedContentColor;
    private final long selectorColor;
    private final long timeSelectorSelectedContainerColor;
    private final long timeSelectorSelectedContentColor;
    private final long timeSelectorUnselectedContainerColor;
    private final long timeSelectorUnselectedContentColor;

    public /* synthetic */ TimePickerColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, k kVar) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23);
    }

    /* JADX INFO: renamed from: copy-dVHXu7A$default, reason: not valid java name */
    public static /* synthetic */ TimePickerColors m2460copydVHXu7A$default(TimePickerColors timePickerColors, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, int i10, Object obj) {
        long j24;
        long j25;
        long j26 = (i10 & 1) != 0 ? timePickerColors.containerColor : j10;
        long j27 = (i10 & 2) != 0 ? timePickerColors.selectorColor : j11;
        long j28 = (i10 & 4) != 0 ? timePickerColors.containerColor : j12;
        long j29 = (i10 & 8) != 0 ? timePickerColors.periodSelectorBorderColor : j13;
        long j30 = (i10 & 16) != 0 ? timePickerColors.clockDialSelectedContentColor : j14;
        long j31 = (i10 & 32) != 0 ? timePickerColors.clockDialUnselectedContentColor : j15;
        long j32 = (i10 & 64) != 0 ? timePickerColors.periodSelectorSelectedContainerColor : j16;
        long j33 = j26;
        long j34 = (i10 & 128) != 0 ? timePickerColors.periodSelectorUnselectedContainerColor : j17;
        long j35 = (i10 & 256) != 0 ? timePickerColors.periodSelectorSelectedContentColor : j18;
        long j36 = (i10 & 512) != 0 ? timePickerColors.periodSelectorUnselectedContentColor : j19;
        long j37 = (i10 & 1024) != 0 ? timePickerColors.timeSelectorSelectedContainerColor : j20;
        long j38 = (i10 & 2048) != 0 ? timePickerColors.timeSelectorUnselectedContainerColor : j21;
        long j39 = (i10 & 4096) != 0 ? timePickerColors.timeSelectorSelectedContentColor : j22;
        if ((i10 & 8192) != 0) {
            j25 = j39;
            j24 = timePickerColors.timeSelectorUnselectedContentColor;
        } else {
            j24 = j23;
            j25 = j39;
        }
        return timePickerColors.m2462copydVHXu7A(j33, j27, j28, j29, j30, j31, j32, j34, j35, j36, j37, j38, j25, j24);
    }

    @Stable
    /* JADX INFO: renamed from: clockDialContentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m2461clockDialContentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.clockDialSelectedContentColor : this.clockDialUnselectedContentColor;
    }

    /* JADX INFO: renamed from: copy-dVHXu7A, reason: not valid java name */
    public final TimePickerColors m2462copydVHXu7A(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23) {
        return new TimePickerColors(j10 != 16 ? j10 : this.clockDialColor, j11 != 16 ? j11 : this.selectorColor, j12 != 16 ? j12 : this.containerColor, j13 != 16 ? j13 : this.periodSelectorBorderColor, j14 != 16 ? j14 : this.clockDialSelectedContentColor, j15 != 16 ? j15 : this.clockDialUnselectedContentColor, j16 != 16 ? j16 : this.periodSelectorSelectedContainerColor, j17 != 16 ? j17 : this.periodSelectorUnselectedContainerColor, j18 != 16 ? j18 : this.periodSelectorSelectedContentColor, j19 != 16 ? j19 : this.periodSelectorUnselectedContentColor, j20 != 16 ? j20 : this.timeSelectorSelectedContainerColor, j21 != 16 ? j21 : this.timeSelectorUnselectedContainerColor, j22 != 16 ? j22 : this.timeSelectorSelectedContentColor, j23 != 16 ? j23 : this.timeSelectorUnselectedContentColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TimePickerColors.class != obj.getClass()) {
            return false;
        }
        TimePickerColors timePickerColors = (TimePickerColors) obj;
        return Color.m4133equalsimpl0(this.clockDialColor, timePickerColors.clockDialColor) && Color.m4133equalsimpl0(this.selectorColor, timePickerColors.selectorColor) && Color.m4133equalsimpl0(this.containerColor, timePickerColors.containerColor) && Color.m4133equalsimpl0(this.periodSelectorBorderColor, timePickerColors.periodSelectorBorderColor) && Color.m4133equalsimpl0(this.periodSelectorSelectedContainerColor, timePickerColors.periodSelectorSelectedContainerColor) && Color.m4133equalsimpl0(this.periodSelectorUnselectedContainerColor, timePickerColors.periodSelectorUnselectedContainerColor) && Color.m4133equalsimpl0(this.periodSelectorSelectedContentColor, timePickerColors.periodSelectorSelectedContentColor) && Color.m4133equalsimpl0(this.periodSelectorUnselectedContentColor, timePickerColors.periodSelectorUnselectedContentColor) && Color.m4133equalsimpl0(this.timeSelectorSelectedContainerColor, timePickerColors.timeSelectorSelectedContainerColor) && Color.m4133equalsimpl0(this.timeSelectorUnselectedContainerColor, timePickerColors.timeSelectorUnselectedContainerColor) && Color.m4133equalsimpl0(this.timeSelectorSelectedContentColor, timePickerColors.timeSelectorSelectedContentColor) && Color.m4133equalsimpl0(this.timeSelectorUnselectedContentColor, timePickerColors.timeSelectorUnselectedContentColor);
    }

    /* JADX INFO: renamed from: getClockDialColor-0d7_KjU, reason: not valid java name */
    public final long m2463getClockDialColor0d7_KjU() {
        return this.clockDialColor;
    }

    /* JADX INFO: renamed from: getClockDialSelectedContentColor-0d7_KjU, reason: not valid java name */
    public final long m2464getClockDialSelectedContentColor0d7_KjU() {
        return this.clockDialSelectedContentColor;
    }

    /* JADX INFO: renamed from: getClockDialUnselectedContentColor-0d7_KjU, reason: not valid java name */
    public final long m2465getClockDialUnselectedContentColor0d7_KjU() {
        return this.clockDialUnselectedContentColor;
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2466getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getPeriodSelectorBorderColor-0d7_KjU, reason: not valid java name */
    public final long m2467getPeriodSelectorBorderColor0d7_KjU() {
        return this.periodSelectorBorderColor;
    }

    /* JADX INFO: renamed from: getPeriodSelectorSelectedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2468getPeriodSelectorSelectedContainerColor0d7_KjU() {
        return this.periodSelectorSelectedContainerColor;
    }

    /* JADX INFO: renamed from: getPeriodSelectorSelectedContentColor-0d7_KjU, reason: not valid java name */
    public final long m2469getPeriodSelectorSelectedContentColor0d7_KjU() {
        return this.periodSelectorSelectedContentColor;
    }

    /* JADX INFO: renamed from: getPeriodSelectorUnselectedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2470getPeriodSelectorUnselectedContainerColor0d7_KjU() {
        return this.periodSelectorUnselectedContainerColor;
    }

    /* JADX INFO: renamed from: getPeriodSelectorUnselectedContentColor-0d7_KjU, reason: not valid java name */
    public final long m2471getPeriodSelectorUnselectedContentColor0d7_KjU() {
        return this.periodSelectorUnselectedContentColor;
    }

    /* JADX INFO: renamed from: getSelectorColor-0d7_KjU, reason: not valid java name */
    public final long m2472getSelectorColor0d7_KjU() {
        return this.selectorColor;
    }

    /* JADX INFO: renamed from: getTimeSelectorSelectedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2473getTimeSelectorSelectedContainerColor0d7_KjU() {
        return this.timeSelectorSelectedContainerColor;
    }

    /* JADX INFO: renamed from: getTimeSelectorSelectedContentColor-0d7_KjU, reason: not valid java name */
    public final long m2474getTimeSelectorSelectedContentColor0d7_KjU() {
        return this.timeSelectorSelectedContentColor;
    }

    /* JADX INFO: renamed from: getTimeSelectorUnselectedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2475getTimeSelectorUnselectedContainerColor0d7_KjU() {
        return this.timeSelectorUnselectedContainerColor;
    }

    /* JADX INFO: renamed from: getTimeSelectorUnselectedContentColor-0d7_KjU, reason: not valid java name */
    public final long m2476getTimeSelectorUnselectedContentColor0d7_KjU() {
        return this.timeSelectorUnselectedContentColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.timeSelectorUnselectedContentColor) + androidx.compose.foundation.b.e(this.timeSelectorSelectedContentColor, androidx.compose.foundation.b.e(this.timeSelectorUnselectedContainerColor, androidx.compose.foundation.b.e(this.timeSelectorSelectedContainerColor, androidx.compose.foundation.b.e(this.periodSelectorUnselectedContentColor, androidx.compose.foundation.b.e(this.periodSelectorSelectedContentColor, androidx.compose.foundation.b.e(this.periodSelectorUnselectedContainerColor, androidx.compose.foundation.b.e(this.periodSelectorSelectedContainerColor, androidx.compose.foundation.b.e(this.periodSelectorBorderColor, androidx.compose.foundation.b.e(this.containerColor, androidx.compose.foundation.b.e(this.selectorColor, Color.m4139hashCodeimpl(this.clockDialColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Stable
    /* JADX INFO: renamed from: periodSelectorContainerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m2477periodSelectorContainerColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.periodSelectorSelectedContainerColor : this.periodSelectorUnselectedContainerColor;
    }

    @Stable
    /* JADX INFO: renamed from: periodSelectorContentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m2478periodSelectorContentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.periodSelectorSelectedContentColor : this.periodSelectorUnselectedContentColor;
    }

    @Stable
    /* JADX INFO: renamed from: timeSelectorContainerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m2479timeSelectorContainerColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.timeSelectorSelectedContainerColor : this.timeSelectorUnselectedContainerColor;
    }

    @Stable
    /* JADX INFO: renamed from: timeSelectorContentColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m2480timeSelectorContentColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.timeSelectorSelectedContentColor : this.timeSelectorUnselectedContentColor;
    }

    private TimePickerColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23) {
        this.clockDialColor = j10;
        this.selectorColor = j11;
        this.containerColor = j12;
        this.periodSelectorBorderColor = j13;
        this.clockDialSelectedContentColor = j14;
        this.clockDialUnselectedContentColor = j15;
        this.periodSelectorSelectedContainerColor = j16;
        this.periodSelectorUnselectedContainerColor = j17;
        this.periodSelectorSelectedContentColor = j18;
        this.periodSelectorUnselectedContentColor = j19;
        this.timeSelectorSelectedContainerColor = j20;
        this.timeSelectorUnselectedContainerColor = j21;
        this.timeSelectorSelectedContentColor = j22;
        this.timeSelectorUnselectedContentColor = j23;
    }
}
