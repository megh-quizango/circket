package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$1 extends t implements s9.a {
    final /* synthetic */ SelectionManager $manager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$1(SelectionManager selectionManager) {
        super(0);
        this.$manager = selectionManager;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return Offset.m3877boximpl(m1377invokeF1C5BW0());
    }

    /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
    public final long m1377invokeF1C5BW0() {
        Offset offsetM1413getStartHandlePosition_m7T9E = this.$manager.m1413getStartHandlePosition_m7T9E();
        return offsetM1413getStartHandlePosition_m7T9E != null ? offsetM1413getStartHandlePosition_m7T9E.m3898unboximpl() : Offset.Companion.m3903getUnspecifiedF1C5BW0();
    }
}
