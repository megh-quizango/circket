package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Immutable
@ExperimentalMaterial3Api
public final class RichTooltipColors {
    public static final int $stable = 0;
    private final long actionContentColor;
    private final long containerColor;
    private final long contentColor;
    private final long titleContentColor;

    public /* synthetic */ RichTooltipColors(long j10, long j11, long j12, long j13, k kVar) {
        this(j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: copy-jRlVdoo$default, reason: not valid java name */
    public static /* synthetic */ RichTooltipColors m2154copyjRlVdoo$default(RichTooltipColors richTooltipColors, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = richTooltipColors.containerColor;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = richTooltipColors.contentColor;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = richTooltipColors.titleContentColor;
        }
        return richTooltipColors.m2155copyjRlVdoo(j14, j15, j12, (i10 & 8) != 0 ? richTooltipColors.actionContentColor : j13);
    }

    /* JADX INFO: renamed from: copy-jRlVdoo, reason: not valid java name */
    public final RichTooltipColors m2155copyjRlVdoo(long j10, long j11, long j12, long j13) {
        return new RichTooltipColors(j10 != 16 ? j10 : this.containerColor, j11 != 16 ? j11 : this.contentColor, j12 != 16 ? j12 : this.titleContentColor, j13 != 16 ? j13 : this.actionContentColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RichTooltipColors)) {
            return false;
        }
        RichTooltipColors richTooltipColors = (RichTooltipColors) obj;
        return Color.m4133equalsimpl0(this.containerColor, richTooltipColors.containerColor) && Color.m4133equalsimpl0(this.contentColor, richTooltipColors.contentColor) && Color.m4133equalsimpl0(this.titleContentColor, richTooltipColors.titleContentColor) && Color.m4133equalsimpl0(this.actionContentColor, richTooltipColors.actionContentColor);
    }

    /* JADX INFO: renamed from: getActionContentColor-0d7_KjU, reason: not valid java name */
    public final long m2156getActionContentColor0d7_KjU() {
        return this.actionContentColor;
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2157getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m2158getContentColor0d7_KjU() {
        return this.contentColor;
    }

    /* JADX INFO: renamed from: getTitleContentColor-0d7_KjU, reason: not valid java name */
    public final long m2159getTitleContentColor0d7_KjU() {
        return this.titleContentColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.actionContentColor) + androidx.compose.foundation.b.e(this.titleContentColor, androidx.compose.foundation.b.e(this.contentColor, Color.m4139hashCodeimpl(this.containerColor) * 31, 31), 31);
    }

    private RichTooltipColors(long j10, long j11, long j12, long j13) {
        this.containerColor = j10;
        this.contentColor = j11;
        this.titleContentColor = j12;
        this.actionContentColor = j13;
    }
}
