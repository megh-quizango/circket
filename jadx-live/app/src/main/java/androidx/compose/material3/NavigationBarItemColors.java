package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class NavigationBarItemColors {
    public static final int $stable = 0;
    private final long disabledIconColor;
    private final long disabledTextColor;
    private final long selectedIconColor;
    private final long selectedIndicatorColor;
    private final long selectedTextColor;
    private final long unselectedIconColor;
    private final long unselectedTextColor;

    public /* synthetic */ NavigationBarItemColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16, k kVar) {
        this(j10, j11, j12, j13, j14, j15, j16);
    }

    /* JADX INFO: renamed from: copy-4JmcsL4, reason: not valid java name */
    public final NavigationBarItemColors m2015copy4JmcsL4(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        return new NavigationBarItemColors(j10 != 16 ? j10 : this.selectedIconColor, j11 != 16 ? j11 : this.selectedTextColor, j12 != 16 ? j12 : this.selectedIndicatorColor, j13 != 16 ? j13 : this.unselectedIconColor, j14 != 16 ? j14 : this.unselectedTextColor, j15 != 16 ? j15 : this.disabledIconColor, j16 != 16 ? j16 : this.disabledTextColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NavigationBarItemColors)) {
            return false;
        }
        NavigationBarItemColors navigationBarItemColors = (NavigationBarItemColors) obj;
        return Color.m4133equalsimpl0(this.selectedIconColor, navigationBarItemColors.selectedIconColor) && Color.m4133equalsimpl0(this.unselectedIconColor, navigationBarItemColors.unselectedIconColor) && Color.m4133equalsimpl0(this.selectedTextColor, navigationBarItemColors.selectedTextColor) && Color.m4133equalsimpl0(this.unselectedTextColor, navigationBarItemColors.unselectedTextColor) && Color.m4133equalsimpl0(this.selectedIndicatorColor, navigationBarItemColors.selectedIndicatorColor) && Color.m4133equalsimpl0(this.disabledIconColor, navigationBarItemColors.disabledIconColor) && Color.m4133equalsimpl0(this.disabledTextColor, navigationBarItemColors.disabledTextColor);
    }

    /* JADX INFO: renamed from: getDisabledIconColor-0d7_KjU, reason: not valid java name */
    public final long m2016getDisabledIconColor0d7_KjU() {
        return this.disabledIconColor;
    }

    /* JADX INFO: renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m2017getDisabledTextColor0d7_KjU() {
        return this.disabledTextColor;
    }

    /* JADX INFO: renamed from: getIndicatorColor-0d7_KjU$material3_release, reason: not valid java name */
    public final long m2018getIndicatorColor0d7_KjU$material3_release() {
        return this.selectedIndicatorColor;
    }

    /* JADX INFO: renamed from: getSelectedIconColor-0d7_KjU, reason: not valid java name */
    public final long m2019getSelectedIconColor0d7_KjU() {
        return this.selectedIconColor;
    }

    /* JADX INFO: renamed from: getSelectedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m2020getSelectedIndicatorColor0d7_KjU() {
        return this.selectedIndicatorColor;
    }

    /* JADX INFO: renamed from: getSelectedTextColor-0d7_KjU, reason: not valid java name */
    public final long m2021getSelectedTextColor0d7_KjU() {
        return this.selectedTextColor;
    }

    /* JADX INFO: renamed from: getUnselectedIconColor-0d7_KjU, reason: not valid java name */
    public final long m2022getUnselectedIconColor0d7_KjU() {
        return this.unselectedIconColor;
    }

    /* JADX INFO: renamed from: getUnselectedTextColor-0d7_KjU, reason: not valid java name */
    public final long m2023getUnselectedTextColor0d7_KjU() {
        return this.unselectedTextColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.disabledTextColor) + androidx.compose.foundation.b.e(this.disabledIconColor, androidx.compose.foundation.b.e(this.selectedIndicatorColor, androidx.compose.foundation.b.e(this.unselectedTextColor, androidx.compose.foundation.b.e(this.selectedTextColor, androidx.compose.foundation.b.e(this.unselectedIconColor, Color.m4139hashCodeimpl(this.selectedIconColor) * 31, 31), 31), 31), 31), 31);
    }

    @Stable
    /* JADX INFO: renamed from: iconColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2024iconColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return !z11 ? this.disabledIconColor : z10 ? this.selectedIconColor : this.unselectedIconColor;
    }

    @Stable
    /* JADX INFO: renamed from: textColor-WaAFU9c$material3_release, reason: not valid java name */
    public final long m2025textColorWaAFU9c$material3_release(boolean z10, boolean z11) {
        return !z11 ? this.disabledTextColor : z10 ? this.selectedTextColor : this.unselectedTextColor;
    }

    private NavigationBarItemColors(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.selectedIconColor = j10;
        this.selectedTextColor = j11;
        this.selectedIndicatorColor = j12;
        this.unselectedIconColor = j13;
        this.unselectedTextColor = j14;
        this.disabledIconColor = j15;
        this.disabledTextColor = j16;
    }
}
