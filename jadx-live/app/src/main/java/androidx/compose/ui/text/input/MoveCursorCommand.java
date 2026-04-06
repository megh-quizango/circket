package androidx.compose.ui.text.input;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.JvmCharHelpers_androidKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
public final class MoveCursorCommand implements EditCommand {
    public static final int $stable = 0;
    private final int amount;

    public MoveCursorCommand(int i10) {
        this.amount = i10;
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public void applyTo(EditingBuffer editingBuffer) {
        if (editingBuffer.getCursor$ui_text() == -1) {
            editingBuffer.setCursor$ui_text(editingBuffer.getSelectionStart$ui_text());
        }
        int selectionStart$ui_text = editingBuffer.getSelectionStart$ui_text();
        String string = editingBuffer.toString();
        int i10 = this.amount;
        int i11 = 0;
        if (i10 <= 0) {
            int i12 = -i10;
            while (i11 < i12) {
                int iFindPrecedingBreak = JvmCharHelpers_androidKt.findPrecedingBreak(string, selectionStart$ui_text);
                if (iFindPrecedingBreak == -1) {
                    break;
                }
                i11++;
                selectionStart$ui_text = iFindPrecedingBreak;
            }
        } else {
            while (i11 < i10) {
                int iFindFollowingBreak = JvmCharHelpers_androidKt.findFollowingBreak(string, selectionStart$ui_text);
                if (iFindFollowingBreak == -1) {
                    break;
                }
                i11++;
                selectionStart$ui_text = iFindFollowingBreak;
            }
        }
        editingBuffer.setCursor$ui_text(selectionStart$ui_text);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MoveCursorCommand) && this.amount == ((MoveCursorCommand) obj).amount;
    }

    public final int getAmount() {
        return this.amount;
    }

    public int hashCode() {
        return this.amount;
    }

    public String toString() {
        return a5.a.m(new StringBuilder("MoveCursorCommand(amount="), this.amount, ')');
    }
}
