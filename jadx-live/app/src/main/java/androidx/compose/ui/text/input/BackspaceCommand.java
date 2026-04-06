package androidx.compose.ui.text.input;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.JvmCharHelpers_androidKt;
import kotlin.jvm.internal.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
public final class BackspaceCommand implements EditCommand {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(EditingBuffer editingBuffer) {
        if (editingBuffer.hasComposition$ui_text()) {
            editingBuffer.delete$ui_text(editingBuffer.getCompositionStart$ui_text(), editingBuffer.getCompositionEnd$ui_text());
            return;
        }
        if (editingBuffer.getCursor$ui_text() != -1) {
            if (editingBuffer.getCursor$ui_text() == 0) {
                return;
            }
            editingBuffer.delete$ui_text(JvmCharHelpers_androidKt.findPrecedingBreak(editingBuffer.toString(), editingBuffer.getCursor$ui_text()), editingBuffer.getCursor$ui_text());
        } else {
            int selectionStart$ui_text = editingBuffer.getSelectionStart$ui_text();
            int selectionEnd$ui_text = editingBuffer.getSelectionEnd$ui_text();
            editingBuffer.setCursor$ui_text(editingBuffer.getSelectionStart$ui_text());
            editingBuffer.delete$ui_text(selectionStart$ui_text, selectionEnd$ui_text);
        }
    }

    public boolean equals(Object obj) {
        return obj instanceof BackspaceCommand;
    }

    public int hashCode() {
        return m0.a(BackspaceCommand.class).hashCode();
    }

    public String toString() {
        return "BackspaceCommand()";
    }
}
