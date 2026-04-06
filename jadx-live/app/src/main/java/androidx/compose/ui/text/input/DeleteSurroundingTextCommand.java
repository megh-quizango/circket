package androidx.compose.ui.text.input;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
public final class DeleteSurroundingTextCommand implements EditCommand {
    public static final int $stable = 0;
    private final int lengthAfterCursor;
    private final int lengthBeforeCursor;

    public DeleteSurroundingTextCommand(int i10, int i11) {
        this.lengthBeforeCursor = i10;
        this.lengthAfterCursor = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(EditingBuffer editingBuffer) {
        int selectionEnd$ui_text = editingBuffer.getSelectionEnd$ui_text();
        int i10 = this.lengthAfterCursor;
        int length$ui_text = selectionEnd$ui_text + i10;
        if (((selectionEnd$ui_text ^ length$ui_text) & (i10 ^ length$ui_text)) < 0) {
            length$ui_text = editingBuffer.getLength$ui_text();
        }
        editingBuffer.delete$ui_text(editingBuffer.getSelectionEnd$ui_text(), Math.min(length$ui_text, editingBuffer.getLength$ui_text()));
        int selectionStart$ui_text = editingBuffer.getSelectionStart$ui_text();
        int i11 = this.lengthBeforeCursor;
        int i12 = selectionStart$ui_text - i11;
        if (((selectionStart$ui_text ^ i12) & (i11 ^ selectionStart$ui_text)) < 0) {
            i12 = 0;
        }
        editingBuffer.delete$ui_text(Math.max(0, i12), editingBuffer.getSelectionStart$ui_text());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteSurroundingTextCommand)) {
            return false;
        }
        DeleteSurroundingTextCommand deleteSurroundingTextCommand = (DeleteSurroundingTextCommand) obj;
        return this.lengthBeforeCursor == deleteSurroundingTextCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextCommand.lengthAfterCursor;
    }

    public final int getLengthAfterCursor() {
        return this.lengthAfterCursor;
    }

    public final int getLengthBeforeCursor() {
        return this.lengthBeforeCursor;
    }

    public int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return a5.a.m(sb, this.lengthAfterCursor, ')');
    }
}
