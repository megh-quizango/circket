package androidx.compose.ui.text.input;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
public final class DeleteSurroundingTextInCodePointsCommand implements EditCommand {
    public static final int $stable = 0;
    private final int lengthAfterCursor;
    private final int lengthBeforeCursor;

    public DeleteSurroundingTextInCodePointsCommand(int i10, int i11) {
        this.lengthBeforeCursor = i10;
        this.lengthAfterCursor = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(EditingBuffer editingBuffer) {
        int i10 = this.lengthBeforeCursor;
        int i11 = 0;
        int i12 = 0;
        int selectionStart$ui_text = 0;
        while (true) {
            if (i12 < i10) {
                int i13 = selectionStart$ui_text + 1;
                if (editingBuffer.getSelectionStart$ui_text() <= i13) {
                    selectionStart$ui_text = editingBuffer.getSelectionStart$ui_text();
                    break;
                } else {
                    selectionStart$ui_text = EditCommandKt.isSurrogatePair(editingBuffer.get$ui_text((editingBuffer.getSelectionStart$ui_text() - i13) + (-1)), editingBuffer.get$ui_text(editingBuffer.getSelectionStart$ui_text() - i13)) ? selectionStart$ui_text + 2 : i13;
                    i12++;
                }
            } else {
                break;
            }
        }
        int i14 = this.lengthAfterCursor;
        int length$ui_text = 0;
        while (true) {
            if (i11 >= i14) {
                break;
            }
            int i15 = length$ui_text + 1;
            if (editingBuffer.getSelectionEnd$ui_text() + i15 >= editingBuffer.getLength$ui_text()) {
                length$ui_text = editingBuffer.getLength$ui_text() - editingBuffer.getSelectionEnd$ui_text();
                break;
            } else {
                length$ui_text = EditCommandKt.isSurrogatePair(editingBuffer.get$ui_text((editingBuffer.getSelectionEnd$ui_text() + i15) + (-1)), editingBuffer.get$ui_text(editingBuffer.getSelectionEnd$ui_text() + i15)) ? length$ui_text + 2 : i15;
                i11++;
            }
        }
        editingBuffer.delete$ui_text(editingBuffer.getSelectionEnd$ui_text(), editingBuffer.getSelectionEnd$ui_text() + length$ui_text);
        editingBuffer.delete$ui_text(editingBuffer.getSelectionStart$ui_text() - selectionStart$ui_text, editingBuffer.getSelectionStart$ui_text());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteSurroundingTextInCodePointsCommand)) {
            return false;
        }
        DeleteSurroundingTextInCodePointsCommand deleteSurroundingTextInCodePointsCommand = (DeleteSurroundingTextInCodePointsCommand) obj;
        return this.lengthBeforeCursor == deleteSurroundingTextInCodePointsCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextInCodePointsCommand.lengthAfterCursor;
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
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return a5.a.m(sb, this.lengthAfterCursor, ')');
    }
}
