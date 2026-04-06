package androidx.compose.foundation.contextmenu;

import androidx.annotation.VisibleForTesting;
import androidx.compose.foundation.b;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
@VisibleForTesting
public final class ContextMenuColors {
    public static final int $stable = 0;
    private final long backgroundColor;
    private final long disabledIconColor;
    private final long disabledTextColor;
    private final long iconColor;
    private final long textColor;

    public /* synthetic */ ContextMenuColors(long j10, long j11, long j12, long j13, long j14, k kVar) {
        this(j10, j11, j12, j13, j14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ContextMenuColors)) {
            return false;
        }
        ContextMenuColors contextMenuColors = (ContextMenuColors) obj;
        return Color.m4133equalsimpl0(this.backgroundColor, contextMenuColors.backgroundColor) && Color.m4133equalsimpl0(this.textColor, contextMenuColors.textColor) && Color.m4133equalsimpl0(this.iconColor, contextMenuColors.iconColor) && Color.m4133equalsimpl0(this.disabledTextColor, contextMenuColors.disabledTextColor) && Color.m4133equalsimpl0(this.disabledIconColor, contextMenuColors.disabledIconColor);
    }

    /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m339getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: getDisabledIconColor-0d7_KjU, reason: not valid java name */
    public final long m340getDisabledIconColor0d7_KjU() {
        return this.disabledIconColor;
    }

    /* JADX INFO: renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m341getDisabledTextColor0d7_KjU() {
        return this.disabledTextColor;
    }

    /* JADX INFO: renamed from: getIconColor-0d7_KjU, reason: not valid java name */
    public final long m342getIconColor0d7_KjU() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m343getTextColor0d7_KjU() {
        return this.textColor;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.disabledIconColor) + b.e(this.disabledTextColor, b.e(this.iconColor, b.e(this.textColor, Color.m4139hashCodeimpl(this.backgroundColor) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        b.z(this.backgroundColor, ", textColor=", sb);
        b.z(this.textColor, ", iconColor=", sb);
        b.z(this.iconColor, ", disabledTextColor=", sb);
        b.z(this.disabledTextColor, ", disabledIconColor=", sb);
        sb.append((Object) Color.m4140toStringimpl(this.disabledIconColor));
        sb.append(')');
        return sb.toString();
    }

    private ContextMenuColors(long j10, long j11, long j12, long j13, long j14) {
        this.backgroundColor = j10;
        this.textColor = j11;
        this.iconColor = j12;
        this.disabledTextColor = j13;
        this.disabledIconColor = j14;
    }
}
