package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ModifierUtilsKt {
    /* JADX INFO: renamed from: maxWidthForTextLayout-R2G3SPE, reason: not valid java name */
    public static final int m1345maxWidthForTextLayoutR2G3SPE(long j10, boolean z10, int i10) {
        if ((z10 || TextOverflow.m6765equalsimpl0(i10, TextOverflow.Companion.m6775getEllipsisgIe3tQ8())) && Constraints.m6788getHasBoundedWidthimpl(j10)) {
            return Constraints.m6792getMaxWidthimpl(j10);
        }
        return Integer.MAX_VALUE;
    }
}
