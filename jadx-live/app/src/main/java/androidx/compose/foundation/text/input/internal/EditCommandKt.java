package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.StringHelpers_androidKt;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EditCommandKt {
    public static final void backspace(EditingBuffer editingBuffer) {
        if (editingBuffer.hasComposition()) {
            editingBuffer.delete(editingBuffer.getCompositionStart(), editingBuffer.getCompositionEnd());
            return;
        }
        if (editingBuffer.getCursor() != -1) {
            if (editingBuffer.getCursor() != 0) {
                editingBuffer.delete(StringHelpers_androidKt.findPrecedingBreak(editingBuffer.toString(), editingBuffer.getCursor()), editingBuffer.getCursor());
            }
        } else {
            int selectionStart = editingBuffer.getSelectionStart();
            int selectionEnd = editingBuffer.getSelectionEnd();
            editingBuffer.setCursor(editingBuffer.getSelectionStart());
            editingBuffer.delete(selectionStart, selectionEnd);
        }
    }

    public static final void commitText(EditingBuffer editingBuffer, String str, int i10) {
        if (editingBuffer.hasComposition()) {
            editingBuffer.replace(editingBuffer.getCompositionStart(), editingBuffer.getCompositionEnd(), str);
        } else {
            editingBuffer.replace(editingBuffer.getSelectionStart(), editingBuffer.getSelectionEnd(), str);
        }
        editingBuffer.setCursor(h.c(i10 > 0 ? (r0 + i10) - 1 : (editingBuffer.getCursor() + i10) - str.length(), 0, editingBuffer.getLength()));
    }

    public static final void deleteAll(EditingBuffer editingBuffer) {
        editingBuffer.replace(0, editingBuffer.getLength(), "");
    }

    public static final void deleteSurroundingText(EditingBuffer editingBuffer, int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.o(i10, i11, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
        int selectionEnd = editingBuffer.getSelectionEnd();
        int length = selectionEnd + i11;
        if (((i11 ^ length) & (selectionEnd ^ length)) < 0) {
            length = editingBuffer.getLength();
        }
        editingBuffer.delete(editingBuffer.getSelectionEnd(), Math.min(length, editingBuffer.getLength()));
        int selectionStart = editingBuffer.getSelectionStart();
        int i12 = selectionStart - i10;
        if (((i10 ^ selectionStart) & (selectionStart ^ i12)) < 0) {
            i12 = 0;
        }
        editingBuffer.delete(Math.max(0, i12), editingBuffer.getSelectionStart());
    }

    public static final void deleteSurroundingTextInCodePoints(EditingBuffer editingBuffer, int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.o(i10, i11, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
        int i12 = 0;
        int i13 = 0;
        int selectionStart = 0;
        while (true) {
            if (i13 < i10) {
                int i14 = selectionStart + 1;
                if (editingBuffer.getSelectionStart() <= i14) {
                    selectionStart = editingBuffer.getSelectionStart();
                    break;
                } else {
                    selectionStart = isSurrogatePair(editingBuffer.get((editingBuffer.getSelectionStart() - i14) + (-1)), editingBuffer.get(editingBuffer.getSelectionStart() - i14)) ? selectionStart + 2 : i14;
                    i13++;
                }
            } else {
                break;
            }
        }
        int length = 0;
        while (true) {
            if (i12 >= i11) {
                break;
            }
            int i15 = length + 1;
            if (editingBuffer.getSelectionEnd() + i15 >= editingBuffer.getLength()) {
                length = editingBuffer.getLength() - editingBuffer.getSelectionEnd();
                break;
            } else {
                length = isSurrogatePair(editingBuffer.get((editingBuffer.getSelectionEnd() + i15) + (-1)), editingBuffer.get(editingBuffer.getSelectionEnd() + i15)) ? length + 2 : i15;
                i12++;
            }
        }
        editingBuffer.delete(editingBuffer.getSelectionEnd(), editingBuffer.getSelectionEnd() + length);
        editingBuffer.delete(editingBuffer.getSelectionStart() - selectionStart, editingBuffer.getSelectionStart());
    }

    public static final void finishComposingText(EditingBuffer editingBuffer) {
        editingBuffer.commitComposition();
    }

    private static final boolean isSurrogatePair(char c, char c10) {
        return Character.isHighSurrogate(c) && Character.isLowSurrogate(c10);
    }

    public static final void moveCursor(EditingBuffer editingBuffer, int i10) {
        if (editingBuffer.getCursor() == -1) {
            editingBuffer.setCursor(editingBuffer.getSelectionStart());
        }
        int selectionStart = editingBuffer.getSelectionStart();
        String string = editingBuffer.toString();
        int i11 = 0;
        if (i10 <= 0) {
            int i12 = -i10;
            while (i11 < i12) {
                int iFindPrecedingBreak = StringHelpers_androidKt.findPrecedingBreak(string, selectionStart);
                if (iFindPrecedingBreak == -1) {
                    break;
                }
                i11++;
                selectionStart = iFindPrecedingBreak;
            }
        } else {
            while (i11 < i10) {
                int iFindFollowingBreak = StringHelpers_androidKt.findFollowingBreak(string, selectionStart);
                if (iFindFollowingBreak == -1) {
                    break;
                }
                i11++;
                selectionStart = iFindFollowingBreak;
            }
        }
        editingBuffer.setCursor(selectionStart);
    }

    public static final void setComposingRegion(EditingBuffer editingBuffer, int i10, int i11) {
        if (editingBuffer.hasComposition()) {
            editingBuffer.commitComposition();
        }
        int iC = h.c(i10, 0, editingBuffer.getLength());
        int iC2 = h.c(i11, 0, editingBuffer.getLength());
        if (iC != iC2) {
            if (iC < iC2) {
                editingBuffer.setComposition(iC, iC2);
            } else {
                editingBuffer.setComposition(iC2, iC);
            }
        }
    }

    public static final void setComposingText(EditingBuffer editingBuffer, String str, int i10) {
        if (editingBuffer.hasComposition()) {
            int compositionStart = editingBuffer.getCompositionStart();
            editingBuffer.replace(compositionStart, editingBuffer.getCompositionEnd(), str);
            if (str.length() > 0) {
                editingBuffer.setComposition(compositionStart, str.length() + compositionStart);
            }
        } else {
            int selectionStart = editingBuffer.getSelectionStart();
            editingBuffer.replace(selectionStart, editingBuffer.getSelectionEnd(), str);
            if (str.length() > 0) {
                editingBuffer.setComposition(selectionStart, str.length() + selectionStart);
            }
        }
        editingBuffer.setCursor(h.c(i10 > 0 ? (r0 + i10) - 1 : (editingBuffer.getCursor() + i10) - str.length(), 0, editingBuffer.getLength()));
    }
}
