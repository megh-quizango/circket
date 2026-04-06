package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.text.ContextMenu_androidKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionState_androidKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt$contextMenuBuilder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ ContextMenuState $state;
        final /* synthetic */ TextFieldSelectionState $this_contextMenuBuilder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ContextMenuState contextMenuState, TextFieldSelectionState textFieldSelectionState) {
            super(1);
            this.$state = contextMenuState;
            this.$this_contextMenuBuilder = textFieldSelectionState;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ContextMenuScope) obj);
            return r0.f1833a;
        }

        public final void invoke(ContextMenuScope contextMenuScope) {
            ContextMenuState contextMenuState = this.$state;
            TextContextMenuItems textContextMenuItems = TextContextMenuItems.Cut;
            ContextMenuScope.item$default(contextMenuScope, new ContextMenu_androidKt.AnonymousClass1(textContextMenuItems), null, this.$this_contextMenuBuilder.canCut(), null, new TextFieldSelectionState_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$1(contextMenuState, this.$this_contextMenuBuilder), 10, null);
            ContextMenuState contextMenuState2 = this.$state;
            TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.Copy;
            ContextMenuScope.item$default(contextMenuScope, new ContextMenu_androidKt.AnonymousClass1(textContextMenuItems2), null, this.$this_contextMenuBuilder.canCopy(), null, new TextFieldSelectionState_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$2(contextMenuState2, this.$this_contextMenuBuilder), 10, null);
            ContextMenuState contextMenuState3 = this.$state;
            TextContextMenuItems textContextMenuItems3 = TextContextMenuItems.Paste;
            ContextMenuScope.item$default(contextMenuScope, new ContextMenu_androidKt.AnonymousClass1(textContextMenuItems3), null, this.$this_contextMenuBuilder.canPaste(), null, new TextFieldSelectionState_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$3(contextMenuState3, this.$this_contextMenuBuilder), 10, null);
            ContextMenuState contextMenuState4 = this.$state;
            TextContextMenuItems textContextMenuItems4 = TextContextMenuItems.SelectAll;
            ContextMenuScope.item$default(contextMenuScope, new ContextMenu_androidKt.AnonymousClass1(textContextMenuItems4), null, this.$this_contextMenuBuilder.canSelectAll(), null, new TextFieldSelectionState_androidKt$contextMenuBuilder$1$invoke$$inlined$TextItem$4(contextMenuState4, this.$this_contextMenuBuilder), 10, null);
        }
    }

    public static final c contextMenuBuilder(TextFieldSelectionState textFieldSelectionState, ContextMenuState contextMenuState) {
        return new AnonymousClass1(contextMenuState, textFieldSelectionState);
    }
}
