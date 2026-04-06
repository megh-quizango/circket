package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import d9.r0;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1$firstDragPastSlop$1 extends t implements e {
    final /* synthetic */ k0 $overSlop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1$firstDragPastSlop$1(k0 k0Var) {
        super(2);
        this.$overSlop = k0Var;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m1379invokeUv8p0NA((PointerInputChange) obj, ((Offset) obj2).m3898unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
    public final void m1379invokeUv8p0NA(PointerInputChange pointerInputChange, long j10) {
        pointerInputChange.consume();
        this.$overSlop.f2478j = j10;
    }
}
