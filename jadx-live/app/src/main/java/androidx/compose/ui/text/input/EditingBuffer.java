package androidx.compose.ui.text.input;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class EditingBuffer {
    public static final int NOWHERE = -1;
    private int compositionEnd;
    private int compositionStart;
    private final PartialGapBuffer gapBuffer;
    private int selectionEnd;
    private int selectionStart;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ EditingBuffer(AnnotatedString annotatedString, long j10, k kVar) {
        this(annotatedString, j10);
    }

    private final void setSelectionEnd(int i10) {
        if (!(i10 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot set selectionEnd to a negative value: " + i10);
        }
        this.selectionEnd = i10;
    }

    private final void setSelectionStart(int i10) {
        if (!(i10 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot set selectionStart to a negative value: " + i10);
        }
        this.selectionStart = i10;
    }

    public final void cancelComposition$ui_text() {
        replace$ui_text(this.compositionStart, this.compositionEnd, "");
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final void commitComposition$ui_text() {
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final void delete$ui_text(int i10, int i11) {
        long jTextRange = TextRangeKt.TextRange(i10, i11);
        this.gapBuffer.replace(i10, i11, "");
        long jM6468updateRangeAfterDeletepWDy79M = EditingBufferKt.m6468updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(this.selectionStart, this.selectionEnd), jTextRange);
        setSelectionStart(TextRange.m6304getMinimpl(jM6468updateRangeAfterDeletepWDy79M));
        setSelectionEnd(TextRange.m6303getMaximpl(jM6468updateRangeAfterDeletepWDy79M));
        if (hasComposition$ui_text()) {
            long jM6468updateRangeAfterDeletepWDy79M2 = EditingBufferKt.m6468updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(this.compositionStart, this.compositionEnd), jTextRange);
            if (TextRange.m6300getCollapsedimpl(jM6468updateRangeAfterDeletepWDy79M2)) {
                commitComposition$ui_text();
            } else {
                this.compositionStart = TextRange.m6304getMinimpl(jM6468updateRangeAfterDeletepWDy79M2);
                this.compositionEnd = TextRange.m6303getMaximpl(jM6468updateRangeAfterDeletepWDy79M2);
            }
        }
    }

    public final char get$ui_text(int i10) {
        return this.gapBuffer.get(i10);
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA$ui_text, reason: not valid java name */
    public final TextRange m6466getCompositionMzsxiRA$ui_text() {
        if (hasComposition$ui_text()) {
            return TextRange.m6294boximpl(TextRangeKt.TextRange(this.compositionStart, this.compositionEnd));
        }
        return null;
    }

    public final int getCompositionEnd$ui_text() {
        return this.compositionEnd;
    }

    public final int getCompositionStart$ui_text() {
        return this.compositionStart;
    }

    public final int getCursor$ui_text() {
        int i10 = this.selectionStart;
        int i11 = this.selectionEnd;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    public final int getLength$ui_text() {
        return this.gapBuffer.getLength();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE$ui_text, reason: not valid java name */
    public final long m6467getSelectiond9O1mEE$ui_text() {
        return TextRangeKt.TextRange(this.selectionStart, this.selectionEnd);
    }

    public final int getSelectionEnd$ui_text() {
        return this.selectionEnd;
    }

    public final int getSelectionStart$ui_text() {
        return this.selectionStart;
    }

    public final boolean hasComposition$ui_text() {
        return this.compositionStart != -1;
    }

    public final void replace$ui_text(int i10, int i11, AnnotatedString annotatedString) {
        replace$ui_text(i10, i11, annotatedString.getText());
    }

    public final void setComposition$ui_text(int i10, int i11) {
        if (i10 < 0 || i10 > this.gapBuffer.getLength()) {
            StringBuilder sbP = a5.a.p(i10, "start (", ") offset is outside of text region ");
            sbP.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i11 < 0 || i11 > this.gapBuffer.getLength()) {
            StringBuilder sbP2 = a5.a.p(i11, "end (", ") offset is outside of text region ");
            sbP2.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("Do not set reversed or empty range: ", i10, " > ", i11));
        }
        this.compositionStart = i10;
        this.compositionEnd = i11;
    }

    public final void setCursor$ui_text(int i10) {
        setSelection$ui_text(i10, i10);
    }

    public final void setSelection$ui_text(int i10, int i11) {
        if (i10 < 0 || i10 > this.gapBuffer.getLength()) {
            StringBuilder sbP = a5.a.p(i10, "start (", ") offset is outside of text region ");
            sbP.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i11 < 0 || i11 > this.gapBuffer.getLength()) {
            StringBuilder sbP2 = a5.a.p(i11, "end (", ") offset is outside of text region ");
            sbP2.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("Do not set reversed range: ", i10, " > ", i11));
        }
        setSelectionStart(i10);
        setSelectionEnd(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnnotatedString toAnnotatedString$ui_text() {
        return new AnnotatedString(toString(), null, 2, 0 == true ? 1 : 0);
    }

    public String toString() {
        return this.gapBuffer.toString();
    }

    public /* synthetic */ EditingBuffer(String str, long j10, k kVar) {
        this(str, j10);
    }

    public final void replace$ui_text(int i10, int i11, String str) {
        if (i10 < 0 || i10 > this.gapBuffer.getLength()) {
            StringBuilder sbP = a5.a.p(i10, "start (", ") offset is outside of text region ");
            sbP.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i11 < 0 || i11 > this.gapBuffer.getLength()) {
            StringBuilder sbP2 = a5.a.p(i11, "end (", ") offset is outside of text region ");
            sbP2.append(this.gapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("Do not set reversed range: ", i10, " > ", i11));
        }
        this.gapBuffer.replace(i10, i11, str);
        setSelectionStart(str.length() + i10);
        setSelectionEnd(str.length() + i10);
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    private EditingBuffer(AnnotatedString annotatedString, long j10) {
        this.gapBuffer = new PartialGapBuffer(annotatedString.getText());
        this.selectionStart = TextRange.m6304getMinimpl(j10);
        this.selectionEnd = TextRange.m6303getMaximpl(j10);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        int iM6304getMinimpl = TextRange.m6304getMinimpl(j10);
        int iM6303getMaximpl = TextRange.m6303getMaximpl(j10);
        if (iM6304getMinimpl >= 0 && iM6304getMinimpl <= annotatedString.length()) {
            if (iM6303getMaximpl < 0 || iM6303getMaximpl > annotatedString.length()) {
                StringBuilder sbP = a5.a.p(iM6303getMaximpl, "end (", ") offset is outside of text region ");
                sbP.append(annotatedString.length());
                throw new IndexOutOfBoundsException(sbP.toString());
            }
            if (iM6304getMinimpl > iM6303getMaximpl) {
                throw new IllegalArgumentException(androidx.compose.foundation.b.r("Do not set reversed range: ", iM6304getMinimpl, " > ", iM6303getMaximpl));
            }
            return;
        }
        StringBuilder sbP2 = a5.a.p(iM6304getMinimpl, "start (", ") offset is outside of text region ");
        sbP2.append(annotatedString.length());
        throw new IndexOutOfBoundsException(sbP2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private EditingBuffer(String str, long j10) {
        this(new AnnotatedString(str, null, 2, 0 == true ? 1 : 0), j10, (k) (0 == true ? 1 : 0));
    }
}
