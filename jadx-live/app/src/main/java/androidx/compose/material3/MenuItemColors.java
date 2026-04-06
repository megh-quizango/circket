package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class MenuItemColors {
    public static final int $stable = 0;
    private final long disabledLeadingIconColor;
    private final long disabledTextColor;
    private final long disabledTrailingIconColor;
    private final long leadingIconColor;
    private final long textColor;
    private final long trailingIconColor;

    public /* synthetic */ MenuItemColors(long j10, long j11, long j12, long j13, long j14, long j15, k kVar) {
        this(j10, j11, j12, j13, j14, j15);
    }

    /* JADX INFO: renamed from: copy-tNS2XkQ$default, reason: not valid java name */
    public static /* synthetic */ MenuItemColors m1982copytNS2XkQ$default(MenuItemColors menuItemColors, long j10, long j11, long j12, long j13, long j14, long j15, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = menuItemColors.textColor;
        }
        return menuItemColors.m1983copytNS2XkQ(j10, (i10 & 2) != 0 ? menuItemColors.leadingIconColor : j11, (i10 & 4) != 0 ? menuItemColors.trailingIconColor : j12, (i10 & 8) != 0 ? menuItemColors.disabledTextColor : j13, (i10 & 16) != 0 ? menuItemColors.disabledLeadingIconColor : j14, (i10 & 32) != 0 ? menuItemColors.disabledTrailingIconColor : j15);
    }

    /* JADX INFO: renamed from: copy-tNS2XkQ, reason: not valid java name */
    public final MenuItemColors m1983copytNS2XkQ(long j10, long j11, long j12, long j13, long j14, long j15) {
        return new MenuItemColors(j10 != 16 ? j10 : this.textColor, j11 != 16 ? j11 : this.leadingIconColor, j12 != 16 ? j12 : this.trailingIconColor, j13 != 16 ? j13 : this.disabledTextColor, j14 != 16 ? j14 : this.disabledLeadingIconColor, j15 != 16 ? j15 : this.disabledTrailingIconColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MenuItemColors)) {
            return false;
        }
        MenuItemColors menuItemColors = (MenuItemColors) obj;
        return Color.m4133equalsimpl0(this.textColor, menuItemColors.textColor) && Color.m4133equalsimpl0(this.leadingIconColor, menuItemColors.leadingIconColor) && Color.m4133equalsimpl0(this.trailingIconColor, menuItemColors.trailingIconColor) && Color.m4133equalsimpl0(this.disabledTextColor, menuItemColors.disabledTextColor) && Color.m4133equalsimpl0(this.disabledLeadingIconColor, menuItemColors.disabledLeadingIconColor) && Color.m4133equalsimpl0(this.disabledTrailingIconColor, menuItemColors.disabledTrailingIconColor);
    }

    /* JADX INFO: renamed from: getDisabledLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1984getDisabledLeadingIconColor0d7_KjU() {
        return this.disabledLeadingIconColor;
    }

    /* JADX INFO: renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m1985getDisabledTextColor0d7_KjU() {
        return this.disabledTextColor;
    }

    /* JADX INFO: renamed from: getDisabledTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1986getDisabledTrailingIconColor0d7_KjU() {
        return this.disabledTrailingIconColor;
    }

    /* JADX INFO: renamed from: getLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1987getLeadingIconColor0d7_KjU() {
        return this.leadingIconColor;
    }

    /* JADX INFO: renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m1988getTextColor0d7_KjU() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: getTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1989getTrailingIconColor0d7_KjU() {
        return this.trailingIconColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.disabledTrailingIconColor) + androidx.compose.foundation.b.e(this.disabledLeadingIconColor, androidx.compose.foundation.b.e(this.disabledTextColor, androidx.compose.foundation.b.e(this.trailingIconColor, androidx.compose.foundation.b.e(this.leadingIconColor, Color.m4139hashCodeimpl(this.textColor) * 31, 31), 31), 31), 31);
    }

    @Stable
    /* JADX INFO: renamed from: leadingIconColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1990leadingIconColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.leadingIconColor : this.disabledLeadingIconColor;
    }

    @Stable
    /* JADX INFO: renamed from: textColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1991textColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.textColor : this.disabledTextColor;
    }

    @Stable
    /* JADX INFO: renamed from: trailingIconColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m1992trailingIconColorvNxB06k$material3_release(boolean z10) {
        return z10 ? this.trailingIconColor : this.disabledTrailingIconColor;
    }

    private MenuItemColors(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.textColor = j10;
        this.leadingIconColor = j11;
        this.trailingIconColor = j12;
        this.disabledTextColor = j13;
        this.disabledLeadingIconColor = j14;
        this.disabledTrailingIconColor = j15;
    }
}
