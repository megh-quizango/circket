package androidx.compose.ui.node;

import androidx.compose.ui.layout.LayoutCoordinates;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface LayoutAwareModifierNode extends DelegatableNode {
    default void onPlaced(LayoutCoordinates layoutCoordinates) {
    }

    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    default void mo364onRemeasuredozmzZPI(long j10) {
    }
}
