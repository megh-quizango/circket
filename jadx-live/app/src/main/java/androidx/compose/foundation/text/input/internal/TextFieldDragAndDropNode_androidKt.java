package androidx.compose.foundation.text.input.internal;

import android.content.ClipDescription;
import android.view.DragEvent;
import androidx.compose.foundation.content.MediaType;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.platform.AndroidClipboardManager_androidKt;
import java.util.Collection;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDragAndDropNode_androidKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.TextFieldDragAndDropNode_androidKt$textFieldDragAndDropNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ s9.a $hintMediaTypes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s9.a aVar) {
            super(1);
            this.$hintMediaTypes = aVar;
        }

        @Override // s9.c
        public final Boolean invoke(DragAndDropEvent dragAndDropEvent) {
            ClipDescription clipDescription = DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent).getClipDescription();
            Iterable<MediaType> iterable = (Iterable) this.$hintMediaTypes.invoke();
            boolean z10 = false;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (MediaType mediaType : iterable) {
                    if (s.b(mediaType, MediaType.Companion.getAll()) || clipDescription.hasMimeType(mediaType.getRepresentation())) {
                        z10 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z10);
        }
    }

    public static final DragAndDropModifierNode textFieldDragAndDropNode(s9.a aVar, final s9.e eVar, final s9.c cVar, final s9.c cVar2, final s9.c cVar3, final s9.c cVar4, final s9.c cVar5, final s9.c cVar6, final s9.c cVar7) {
        return DragAndDropNodeKt.DragAndDropModifierNode(new AnonymousClass1(aVar), new DragAndDropTarget() { // from class: androidx.compose.foundation.text.input.internal.TextFieldDragAndDropNode_androidKt.textFieldDragAndDropNode.2
            @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
            public void onChanged(DragAndDropEvent dragAndDropEvent) {
                s9.c cVar8 = cVar5;
                if (cVar8 != null) {
                    cVar8.invoke(dragAndDropEvent);
                }
            }

            @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
            public boolean onDrop(DragAndDropEvent dragAndDropEvent) {
                cVar.invoke(dragAndDropEvent);
                return ((Boolean) eVar.invoke(AndroidClipboardManager_androidKt.toClipEntry(DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent).getClipData()), AndroidClipboardManager_androidKt.toClipMetadata(DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent).getClipDescription()))).booleanValue();
            }

            @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
            public void onEnded(DragAndDropEvent dragAndDropEvent) {
                s9.c cVar8 = cVar7;
                if (cVar8 != null) {
                    cVar8.invoke(dragAndDropEvent);
                }
            }

            @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
            public void onEntered(DragAndDropEvent dragAndDropEvent) {
                s9.c cVar8 = cVar3;
                if (cVar8 != null) {
                    cVar8.invoke(dragAndDropEvent);
                }
            }

            @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
            public void onExited(DragAndDropEvent dragAndDropEvent) {
                s9.c cVar8 = cVar6;
                if (cVar8 != null) {
                    cVar8.invoke(dragAndDropEvent);
                }
            }

            @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
            public void onMoved(DragAndDropEvent dragAndDropEvent) {
                DragEvent androidDragEvent = DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent);
                s9.c cVar8 = cVar4;
                if (cVar8 != null) {
                    cVar8.invoke(Offset.m3877boximpl(OffsetKt.Offset(androidDragEvent.getX(), androidDragEvent.getY())));
                }
            }

            @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
            public void onStarted(DragAndDropEvent dragAndDropEvent) {
                s9.c cVar8 = cVar2;
                if (cVar8 != null) {
                    cVar8.invoke(dragAndDropEvent);
                }
            }
        });
    }

    public static /* synthetic */ DragAndDropModifierNode textFieldDragAndDropNode$default(s9.a aVar, s9.e eVar, s9.c cVar, s9.c cVar2, s9.c cVar3, s9.c cVar4, s9.c cVar5, s9.c cVar6, s9.c cVar7, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            cVar2 = null;
        }
        if ((i10 & 16) != 0) {
            cVar3 = null;
        }
        if ((i10 & 32) != 0) {
            cVar4 = null;
        }
        if ((i10 & 64) != 0) {
            cVar5 = null;
        }
        if ((i10 & 128) != 0) {
            cVar6 = null;
        }
        if ((i10 & 256) != 0) {
            cVar7 = null;
        }
        return textFieldDragAndDropNode(aVar, eVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7);
    }
}
