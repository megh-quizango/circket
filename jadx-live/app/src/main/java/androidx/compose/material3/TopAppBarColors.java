package androidx.compose.material3;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
@ExperimentalMaterial3Api
public final class TopAppBarColors {
    public static final int $stable = 0;
    private final long actionIconContentColor;
    private final long containerColor;
    private final long navigationIconContentColor;
    private final long scrolledContainerColor;
    private final long titleContentColor;

    public /* synthetic */ TopAppBarColors(long j10, long j11, long j12, long j13, long j14, k kVar) {
        this(j10, j11, j12, j13, j14);
    }

    /* JADX INFO: renamed from: copy-t635Npw$default, reason: not valid java name */
    public static /* synthetic */ TopAppBarColors m2615copyt635Npw$default(TopAppBarColors topAppBarColors, long j10, long j11, long j12, long j13, long j14, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = topAppBarColors.containerColor;
        }
        long j15 = j10;
        if ((i10 & 2) != 0) {
            j11 = topAppBarColors.scrolledContainerColor;
        }
        return topAppBarColors.m2617copyt635Npw(j15, j11, (i10 & 4) != 0 ? topAppBarColors.navigationIconContentColor : j12, (i10 & 8) != 0 ? topAppBarColors.titleContentColor : j13, (i10 & 16) != 0 ? topAppBarColors.actionIconContentColor : j14);
    }

    @Stable
    /* JADX INFO: renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m2616containerColorvNxB06k$material3_release(float f) {
        return ColorKt.m4183lerpjxsXWHM(this.containerColor, this.scrolledContainerColor, EasingKt.getFastOutLinearInEasing().transform(f));
    }

    /* JADX INFO: renamed from: copy-t635Npw, reason: not valid java name */
    public final TopAppBarColors m2617copyt635Npw(long j10, long j11, long j12, long j13, long j14) {
        return new TopAppBarColors(j10 != 16 ? j10 : this.containerColor, j11 != 16 ? j11 : this.scrolledContainerColor, j12 != 16 ? j12 : this.navigationIconContentColor, j13 != 16 ? j13 : this.titleContentColor, j14 != 16 ? j14 : this.actionIconContentColor, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TopAppBarColors)) {
            return false;
        }
        TopAppBarColors topAppBarColors = (TopAppBarColors) obj;
        return Color.m4133equalsimpl0(this.containerColor, topAppBarColors.containerColor) && Color.m4133equalsimpl0(this.scrolledContainerColor, topAppBarColors.scrolledContainerColor) && Color.m4133equalsimpl0(this.navigationIconContentColor, topAppBarColors.navigationIconContentColor) && Color.m4133equalsimpl0(this.titleContentColor, topAppBarColors.titleContentColor) && Color.m4133equalsimpl0(this.actionIconContentColor, topAppBarColors.actionIconContentColor);
    }

    /* JADX INFO: renamed from: getActionIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m2618getActionIconContentColor0d7_KjU() {
        return this.actionIconContentColor;
    }

    /* JADX INFO: renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2619getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: getNavigationIconContentColor-0d7_KjU, reason: not valid java name */
    public final long m2620getNavigationIconContentColor0d7_KjU() {
        return this.navigationIconContentColor;
    }

    /* JADX INFO: renamed from: getScrolledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m2621getScrolledContainerColor0d7_KjU() {
        return this.scrolledContainerColor;
    }

    /* JADX INFO: renamed from: getTitleContentColor-0d7_KjU, reason: not valid java name */
    public final long m2622getTitleContentColor0d7_KjU() {
        return this.titleContentColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.actionIconContentColor) + androidx.compose.foundation.b.e(this.titleContentColor, androidx.compose.foundation.b.e(this.navigationIconContentColor, androidx.compose.foundation.b.e(this.scrolledContainerColor, Color.m4139hashCodeimpl(this.containerColor) * 31, 31), 31), 31);
    }

    private TopAppBarColors(long j10, long j11, long j12, long j13, long j14) {
        this.containerColor = j10;
        this.scrolledContainerColor = j11;
        this.navigationIconContentColor = j12;
        this.titleContentColor = j13;
        this.actionIconContentColor = j14;
    }
}
