package androidx.compose.ui.draganddrop;

import androidx.compose.ui.geometry.Offset;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DragAndDropNode$drag$1 extends t implements e {
    final /* synthetic */ long $decorationSize;
    final /* synthetic */ c $drawDragDecoration;
    final /* synthetic */ DragAndDropTransferData $transferData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragAndDropNode$drag$1(DragAndDropTransferData dragAndDropTransferData, long j10, c cVar) {
        super(2);
        this.$transferData = dragAndDropTransferData;
        this.$decorationSize = j10;
        this.$drawDragDecoration = cVar;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m3642invokeUv8p0NA((DragAndDropStartTransferScope) obj, ((Offset) obj2).m3898unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
    public final void m3642invokeUv8p0NA(DragAndDropStartTransferScope dragAndDropStartTransferScope, long j10) {
        dragAndDropStartTransferScope.mo3636startDragAndDropTransfer12SF9DM(this.$transferData, this.$decorationSize, this.$drawDragDecoration);
    }
}
