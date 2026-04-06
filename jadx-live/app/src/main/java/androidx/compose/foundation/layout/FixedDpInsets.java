package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
final class FixedDpInsets implements WindowInsets {
    private final float bottomDp;
    private final float leftDp;
    private final float rightDp;
    private final float topDp;

    public /* synthetic */ FixedDpInsets(float f, float f8, float f10, float f11, k kVar) {
        this(f, f8, f10, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FixedDpInsets)) {
            return false;
        }
        FixedDpInsets fixedDpInsets = (FixedDpInsets) obj;
        return Dp.m6844equalsimpl0(this.leftDp, fixedDpInsets.leftDp) && Dp.m6844equalsimpl0(this.topDp, fixedDpInsets.topDp) && Dp.m6844equalsimpl0(this.rightDp, fixedDpInsets.rightDp) && Dp.m6844equalsimpl0(this.bottomDp, fixedDpInsets.bottomDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(Density density) {
        return density.mo368roundToPx0680j_4(this.bottomDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(Density density, LayoutDirection layoutDirection) {
        return density.mo368roundToPx0680j_4(this.leftDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(Density density, LayoutDirection layoutDirection) {
        return density.mo368roundToPx0680j_4(this.rightDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(Density density) {
        return density.mo368roundToPx0680j_4(this.topDp);
    }

    public int hashCode() {
        return Dp.m6845hashCodeimpl(this.bottomDp) + b.b(this.rightDp, b.b(this.topDp, Dp.m6845hashCodeimpl(this.leftDp) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        a5.a.y(sb, ", top=", this.leftDp);
        a5.a.y(sb, ", right=", this.topDp);
        a5.a.y(sb, ", bottom=", this.rightDp);
        sb.append((Object) Dp.m6850toStringimpl(this.bottomDp));
        sb.append(')');
        return sb.toString();
    }

    private FixedDpInsets(float f, float f8, float f10, float f11) {
        this.leftDp = f;
        this.topDp = f8;
        this.rightDp = f10;
        this.bottomDp = f11;
    }
}
