package androidx.compose.ui.text.input;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import e9.m0;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class EditProcessor {
    public static final int $stable = 8;
    private TextFieldValue mBufferState = new TextFieldValue(AnnotatedStringKt.emptyAnnotatedString(), TextRange.Companion.m6311getZerod9O1mEE(), (TextRange) null, (k) null);
    private EditingBuffer mBuffer = new EditingBuffer(this.mBufferState.getAnnotatedString(), this.mBufferState.m6554getSelectiond9O1mEE(), (k) (0 == true ? 1 : 0));

    private final String generateBatchErrorMessage(List<? extends EditCommand> list, EditCommand editCommand) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error while applying EditCommand batch to buffer (length=" + this.mBuffer.getLength$ui_text() + ", composition=" + this.mBuffer.m6466getCompositionMzsxiRA$ui_text() + ", selection=" + ((Object) TextRange.m6309toStringimpl(this.mBuffer.m6467getSelectiond9O1mEE$ui_text())) + "):");
        sb.append('\n');
        m0.F(list, sb, new androidx.compose.runtime.k(6, editCommand, this), 60);
        String string = sb.toString();
        s.f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateBatchErrorMessage$lambda$4$lambda$3(EditCommand editCommand, EditProcessor editProcessor, EditCommand editCommand2) {
        StringBuilder sbY = androidx.compose.foundation.b.y(editCommand == editCommand2 ? " > " : "   ");
        sbY.append(editProcessor.toStringForLog(editCommand2));
        return sbY.toString();
    }

    private final String toStringForLog(EditCommand editCommand) {
        if (editCommand instanceof CommitTextCommand) {
            StringBuilder sb = new StringBuilder("CommitTextCommand(text.length=");
            CommitTextCommand commitTextCommand = (CommitTextCommand) editCommand;
            sb.append(commitTextCommand.getText().length());
            sb.append(", newCursorPosition=");
            sb.append(commitTextCommand.getNewCursorPosition());
            sb.append(')');
            return sb.toString();
        }
        if (editCommand instanceof SetComposingTextCommand) {
            StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text.length=");
            SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) editCommand;
            sb2.append(setComposingTextCommand.getText().length());
            sb2.append(", newCursorPosition=");
            sb2.append(setComposingTextCommand.getNewCursorPosition());
            sb2.append(')');
            return sb2.toString();
        }
        if (editCommand instanceof SetComposingRegionCommand) {
            return ((SetComposingRegionCommand) editCommand).toString();
        }
        if (editCommand instanceof DeleteSurroundingTextCommand) {
            return ((DeleteSurroundingTextCommand) editCommand).toString();
        }
        if (editCommand instanceof DeleteSurroundingTextInCodePointsCommand) {
            return ((DeleteSurroundingTextInCodePointsCommand) editCommand).toString();
        }
        if (editCommand instanceof SetSelectionCommand) {
            return ((SetSelectionCommand) editCommand).toString();
        }
        if (editCommand instanceof FinishComposingTextCommand) {
            return ((FinishComposingTextCommand) editCommand).toString();
        }
        if (editCommand instanceof BackspaceCommand) {
            return ((BackspaceCommand) editCommand).toString();
        }
        if (editCommand instanceof MoveCursorCommand) {
            return ((MoveCursorCommand) editCommand).toString();
        }
        if (editCommand instanceof DeleteAllCommand) {
            return ((DeleteAllCommand) editCommand).toString();
        }
        String strC = kotlin.jvm.internal.m0.a(editCommand.getClass()).c();
        if (strC == null) {
            strC = "{anonymous EditCommand}";
        }
        return "Unknown EditCommand: ".concat(strC);
    }

    public final TextFieldValue apply(List<? extends EditCommand> list) {
        EditCommand editCommand;
        EditCommand editCommand2 = null;
        try {
            int size = list.size();
            int i10 = 0;
            EditCommand editCommand3 = null;
            while (i10 < size) {
                try {
                    editCommand = list.get(i10);
                } catch (Exception e) {
                    e = e;
                    editCommand2 = editCommand3;
                }
                try {
                    editCommand.applyTo(this.mBuffer);
                    i10++;
                    editCommand3 = editCommand;
                } catch (Exception e10) {
                    e = e10;
                    editCommand2 = editCommand;
                    throw new RuntimeException(generateBatchErrorMessage(list, editCommand2), e);
                }
            }
            AnnotatedString annotatedString$ui_text = this.mBuffer.toAnnotatedString$ui_text();
            long jM6467getSelectiond9O1mEE$ui_text = this.mBuffer.m6467getSelectiond9O1mEE$ui_text();
            TextRange textRangeM6294boximpl = TextRange.m6294boximpl(jM6467getSelectiond9O1mEE$ui_text);
            textRangeM6294boximpl.m6310unboximpl();
            TextRange textRange = TextRange.m6305getReversedimpl(this.mBufferState.m6554getSelectiond9O1mEE()) ? null : textRangeM6294boximpl;
            TextFieldValue textFieldValue = new TextFieldValue(annotatedString$ui_text, textRange != null ? textRange.m6310unboximpl() : TextRangeKt.TextRange(TextRange.m6303getMaximpl(jM6467getSelectiond9O1mEE$ui_text), TextRange.m6304getMinimpl(jM6467getSelectiond9O1mEE$ui_text)), this.mBuffer.m6466getCompositionMzsxiRA$ui_text(), (k) null);
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final EditingBuffer getMBuffer$ui_text() {
        return this.mBuffer;
    }

    public final TextFieldValue getMBufferState$ui_text() {
        return this.mBufferState;
    }

    public final void reset(TextFieldValue textFieldValue, TextInputSession textInputSession) {
        boolean zB = s.b(textFieldValue.m6553getCompositionMzsxiRA(), this.mBuffer.m6466getCompositionMzsxiRA$ui_text());
        boolean z10 = true;
        boolean z11 = false;
        if (!s.b(this.mBufferState.getAnnotatedString().getText(), textFieldValue.getAnnotatedString().getText())) {
            this.mBuffer = new EditingBuffer(textFieldValue.getAnnotatedString(), textFieldValue.m6554getSelectiond9O1mEE(), (k) null);
        } else if (TextRange.m6299equalsimpl0(this.mBufferState.m6554getSelectiond9O1mEE(), textFieldValue.m6554getSelectiond9O1mEE())) {
            z10 = false;
        } else {
            this.mBuffer.setSelection$ui_text(TextRange.m6304getMinimpl(textFieldValue.m6554getSelectiond9O1mEE()), TextRange.m6303getMaximpl(textFieldValue.m6554getSelectiond9O1mEE()));
            z11 = true;
            z10 = false;
        }
        if (textFieldValue.m6553getCompositionMzsxiRA() == null) {
            this.mBuffer.commitComposition$ui_text();
        } else if (!TextRange.m6300getCollapsedimpl(textFieldValue.m6553getCompositionMzsxiRA().m6310unboximpl())) {
            this.mBuffer.setComposition$ui_text(TextRange.m6304getMinimpl(textFieldValue.m6553getCompositionMzsxiRA().m6310unboximpl()), TextRange.m6303getMaximpl(textFieldValue.m6553getCompositionMzsxiRA().m6310unboximpl()));
        }
        if (z10 || (!z11 && !zB)) {
            this.mBuffer.commitComposition$ui_text();
            textFieldValue = TextFieldValue.m6549copy3r_uNRQ$default(textFieldValue, (AnnotatedString) null, 0L, (TextRange) null, 3, (Object) null);
        }
        TextFieldValue textFieldValue2 = this.mBufferState;
        this.mBufferState = textFieldValue;
        if (textInputSession != null) {
            textInputSession.updateState(textFieldValue2, textFieldValue);
        }
    }

    public final TextFieldValue toTextFieldValue() {
        return this.mBufferState;
    }
}
