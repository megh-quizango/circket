package androidx.compose.ui;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class CombinedAlignment implements Alignment {
    private final Alignment.Horizontal horizontal;
    private final Alignment.Vertical vertical;

    public CombinedAlignment(Alignment.Horizontal horizontal, Alignment.Vertical vertical) {
        this.horizontal = horizontal;
        this.vertical = vertical;
    }

    @Override // androidx.compose.ui.Alignment
    /* JADX INFO: renamed from: align-KFBX0sM */
    public long mo3605alignKFBX0sM(long j10, long j11, LayoutDirection layoutDirection) {
        return IntOffset.m6961constructorimpl((((long) this.horizontal.align((int) (j10 >> 32), (int) (j11 >> 32), layoutDirection)) << 32) | (((long) this.vertical.align((int) (j10 & 4294967295L), (int) (j11 & 4294967295L))) & 4294967295L));
    }
}
