package androidx.compose.ui.draganddrop;

import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface DragAndDropManager {
    Modifier getModifier();

    boolean isInterestedTarget(DragAndDropTarget dragAndDropTarget);

    boolean isRequestDragAndDropTransferRequired();

    void registerTargetInterest(DragAndDropTarget dragAndDropTarget);

    /* JADX INFO: renamed from: requestDragAndDropTransfer-Uv8p0NA */
    void mo3635requestDragAndDropTransferUv8p0NA(DragAndDropNode dragAndDropNode, long j10);
}
