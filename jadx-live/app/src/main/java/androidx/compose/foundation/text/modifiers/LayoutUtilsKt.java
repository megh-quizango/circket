package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutUtilsKt {
    /* JADX INFO: renamed from: finalConstraints-tfFHcEY, reason: not valid java name */
    public static final long m1341finalConstraintstfFHcEY(long j10, boolean z10, int i10, float f) {
        return Constraints.Companion.m6801fitPrioritizingWidthZbe2FdA(0, m1343finalMaxWidthtfFHcEY(j10, z10, i10, f), 0, Constraints.m6791getMaxHeightimpl(j10));
    }

    /* JADX INFO: renamed from: finalMaxLines-xdlQI24, reason: not valid java name */
    public static final int m1342finalMaxLinesxdlQI24(boolean z10, int i10, int i11) {
        if ((z10 || !TextOverflow.m6765equalsimpl0(i10, TextOverflow.Companion.m6775getEllipsisgIe3tQ8())) && i11 >= 1) {
            return i11;
        }
        return 1;
    }

    /* JADX INFO: renamed from: finalMaxWidth-tfFHcEY, reason: not valid java name */
    public static final int m1343finalMaxWidthtfFHcEY(long j10, boolean z10, int i10, float f) {
        int iM6792getMaxWidthimpl = ((z10 || TextOverflow.m6765equalsimpl0(i10, TextOverflow.Companion.m6775getEllipsisgIe3tQ8())) && Constraints.m6788getHasBoundedWidthimpl(j10)) ? Constraints.m6792getMaxWidthimpl(j10) : Integer.MAX_VALUE;
        return Constraints.m6794getMinWidthimpl(j10) == iM6792getMaxWidthimpl ? iM6792getMaxWidthimpl : h.c(TextDelegateKt.ceilToIntPx(f), Constraints.m6794getMinWidthimpl(j10), iM6792getMaxWidthimpl);
    }
}
