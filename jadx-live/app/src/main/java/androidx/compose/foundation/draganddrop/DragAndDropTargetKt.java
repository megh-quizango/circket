package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DragAndDropTargetKt {
    @ExperimentalFoundationApi
    public static final Modifier dragAndDropTarget(Modifier modifier, c cVar, DragAndDropTarget dragAndDropTarget) {
        return modifier.then(new DropTargetElement(cVar, dragAndDropTarget));
    }
}
