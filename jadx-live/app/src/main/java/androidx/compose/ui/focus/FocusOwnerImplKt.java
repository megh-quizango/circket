package androidx.compose.ui.focus;

import androidx.compose.ui.focus.FocusDirection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusOwnerImplKt {
    /* JADX INFO: renamed from: is1dFocusSearch-3ESFkO8, reason: not valid java name */
    public static final boolean m3790is1dFocusSearch3ESFkO8(int i10) {
        FocusDirection.Companion companion = FocusDirection.Companion;
        return FocusDirection.m3764equalsimpl0(i10, companion.m3772getNextdhqQ8s()) || FocusDirection.m3764equalsimpl0(i10, companion.m3773getPreviousdhqQ8s());
    }
}
