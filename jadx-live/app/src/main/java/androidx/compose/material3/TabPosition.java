package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class TabPosition {
    public static final int $stable = 0;
    private final float contentWidth;
    private final float left;
    private final float width;

    public /* synthetic */ TabPosition(float f, float f8, float f10, k kVar) {
        this(f, f8, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabPosition)) {
            return false;
        }
        TabPosition tabPosition = (TabPosition) obj;
        return Dp.m6844equalsimpl0(this.left, tabPosition.left) && Dp.m6844equalsimpl0(this.width, tabPosition.width) && Dp.m6844equalsimpl0(this.contentWidth, tabPosition.contentWidth);
    }

    /* JADX INFO: renamed from: getContentWidth-D9Ej5fM, reason: not valid java name */
    public final float m2346getContentWidthD9Ej5fM() {
        return this.contentWidth;
    }

    /* JADX INFO: renamed from: getLeft-D9Ej5fM, reason: not valid java name */
    public final float m2347getLeftD9Ej5fM() {
        return this.left;
    }

    /* JADX INFO: renamed from: getRight-D9Ej5fM, reason: not valid java name */
    public final float m2348getRightD9Ej5fM() {
        return Dp.m6839constructorimpl(this.left + this.width);
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m2349getWidthD9Ej5fM() {
        return this.width;
    }

    public int hashCode() {
        return Dp.m6845hashCodeimpl(this.contentWidth) + androidx.compose.foundation.b.b(this.width, Dp.m6845hashCodeimpl(this.left) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TabPosition(left=");
        sb.append((Object) Dp.m6850toStringimpl(this.left));
        sb.append(", right=");
        sb.append((Object) Dp.m6850toStringimpl(m2348getRightD9Ej5fM()));
        sb.append(", width=");
        a5.a.y(sb, ", contentWidth=", this.width);
        sb.append((Object) Dp.m6850toStringimpl(this.contentWidth));
        sb.append(')');
        return sb.toString();
    }

    private TabPosition(float f, float f8, float f10) {
        this.left = f;
        this.width = f8;
        this.contentWidth = f10;
    }
}
