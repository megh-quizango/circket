package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextHighlightType;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import d9.q;
import kotlin.jvm.internal.k;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class EditingBuffer {
    public static final int NOWHERE = -1;
    private final ChangeTracker changeTracker;
    private int compositionEnd;
    private int compositionStart;
    private final PartialGapBuffer gapBuffer;
    private q highlight;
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

    private final void checkRange(int i10, int i11) {
        if (i10 < 0 || i10 > this.gapBuffer.length()) {
            StringBuilder sbP = a5.a.p(i10, "start (", ") offset is outside of text region ");
            sbP.append(this.gapBuffer.length());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i11 < 0 || i11 > this.gapBuffer.length()) {
            StringBuilder sbP2 = a5.a.p(i11, "end (", ") offset is outside of text region ");
            sbP2.append(this.gapBuffer.length());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
    }

    private final void setSelectionEnd(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(a5.a.h(i10, "Cannot set selectionEnd to a negative value: ").toString());
        }
        this.selectionEnd = i10;
        this.highlight = null;
    }

    private final void setSelectionStart(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(a5.a.h(i10, "Cannot set selectionStart to a negative value: ").toString());
        }
        this.selectionStart = i10;
        this.highlight = null;
    }

    public final void clearHighlight() {
        this.highlight = null;
    }

    public final void commitComposition() {
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final void delete(int i10, int i11) {
        checkRange(i10, i11);
        long jTextRange = TextRangeKt.TextRange(i10, i11);
        this.changeTracker.trackChange(i10, i11, 0);
        PartialGapBuffer.replace$default(this.gapBuffer, TextRange.m6304getMinimpl(jTextRange), TextRange.m6303getMaximpl(jTextRange), "", 0, 0, 24, null);
        long jM1168updateRangeAfterDeletepWDy79M = EditingBufferKt.m1168updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(this.selectionStart, this.selectionEnd), jTextRange);
        setSelectionStart(TextRange.m6306getStartimpl(jM1168updateRangeAfterDeletepWDy79M));
        setSelectionEnd(TextRange.m6301getEndimpl(jM1168updateRangeAfterDeletepWDy79M));
        if (hasComposition()) {
            long jM1168updateRangeAfterDeletepWDy79M2 = EditingBufferKt.m1168updateRangeAfterDeletepWDy79M(TextRangeKt.TextRange(this.compositionStart, this.compositionEnd), jTextRange);
            if (TextRange.m6300getCollapsedimpl(jM1168updateRangeAfterDeletepWDy79M2)) {
                commitComposition();
            } else {
                this.compositionStart = TextRange.m6304getMinimpl(jM1168updateRangeAfterDeletepWDy79M2);
                this.compositionEnd = TextRange.m6303getMaximpl(jM1168updateRangeAfterDeletepWDy79M2);
            }
        }
        this.highlight = null;
    }

    public final char get(int i10) {
        return this.gapBuffer.charAt(i10);
    }

    public final ChangeTracker getChangeTracker() {
        return this.changeTracker;
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final TextRange m1165getCompositionMzsxiRA() {
        if (hasComposition()) {
            return TextRange.m6294boximpl(TextRangeKt.TextRange(this.compositionStart, this.compositionEnd));
        }
        return null;
    }

    public final int getCompositionEnd() {
        return this.compositionEnd;
    }

    public final int getCompositionStart() {
        return this.compositionStart;
    }

    public final int getCursor() {
        int i10 = this.selectionStart;
        int i11 = this.selectionEnd;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    public final q getHighlight() {
        return this.highlight;
    }

    public final int getLength() {
        return this.gapBuffer.length();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m1166getSelectiond9O1mEE() {
        return TextRangeKt.TextRange(this.selectionStart, this.selectionEnd);
    }

    public final int getSelectionEnd() {
        return this.selectionEnd;
    }

    public final int getSelectionStart() {
        return this.selectionStart;
    }

    public final boolean hasComposition() {
        return this.compositionStart != -1;
    }

    public final void replace(int i10, int i11, CharSequence charSequence) {
        checkRange(i10, i11);
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int i12 = 0;
        int i13 = iMin;
        while (i13 < iMax && i12 < charSequence.length() && charSequence.charAt(i12) == this.gapBuffer.charAt(i13)) {
            i12++;
            i13++;
        }
        int length = charSequence.length();
        int i14 = iMax;
        while (i14 > iMin && length > i12 && charSequence.charAt(length - 1) == this.gapBuffer.charAt(i14 - 1)) {
            length--;
            i14--;
        }
        this.changeTracker.trackChange(i13, i14, length - i12);
        PartialGapBuffer.replace$default(this.gapBuffer, iMin, iMax, charSequence, 0, 0, 24, null);
        setSelectionStart(charSequence.length() + iMin);
        setSelectionEnd(charSequence.length() + iMin);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        this.highlight = null;
    }

    public final void setComposition(int i10, int i11) {
        if (i10 < 0 || i10 > this.gapBuffer.length()) {
            StringBuilder sbP = a5.a.p(i10, "start (", ") offset is outside of text region ");
            sbP.append(this.gapBuffer.length());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i11 < 0 || i11 > this.gapBuffer.length()) {
            StringBuilder sbP2 = a5.a.p(i11, "end (", ") offset is outside of text region ");
            sbP2.append(this.gapBuffer.length());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("Do not set reversed or empty range: ", i10, " > ", i11));
        }
        this.compositionStart = i10;
        this.compositionEnd = i11;
    }

    public final void setCursor(int i10) {
        setSelection(i10, i10);
    }

    public final void setHighlight(q qVar) {
        this.highlight = qVar;
    }

    /* JADX INFO: renamed from: setHighlight-K7f2yys, reason: not valid java name */
    public final void m1167setHighlightK7f2yys(int i10, int i11, int i12) {
        if (i11 >= i12) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("Do not set reversed or empty range: ", i11, " > ", i12));
        }
        this.highlight = new q(TextHighlightType.m1140boximpl(i10), TextRange.m6294boximpl(TextRangeKt.TextRange(h.c(i11, 0, getLength()), h.c(i12, 0, getLength()))));
    }

    public final void setSelection(int i10, int i11) {
        int iC = h.c(i10, 0, getLength());
        int iC2 = h.c(i11, 0, getLength());
        setSelectionStart(iC);
        setSelectionEnd(iC2);
    }

    public final AnnotatedString toAnnotatedString() {
        return new AnnotatedString(toString(), null, null, 6, null);
    }

    public String toString() {
        return this.gapBuffer.toString();
    }

    public /* synthetic */ EditingBuffer(String str, long j10, k kVar) {
        this(str, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private EditingBuffer(AnnotatedString annotatedString, long j10) {
        this.gapBuffer = new PartialGapBuffer(annotatedString.getText());
        this.changeTracker = new ChangeTracker(null, 1, 0 == true ? 1 : 0);
        this.selectionStart = TextRange.m6306getStartimpl(j10);
        this.selectionEnd = TextRange.m6301getEndimpl(j10);
        this.compositionStart = -1;
        this.compositionEnd = -1;
        checkRange(TextRange.m6306getStartimpl(j10), TextRange.m6301getEndimpl(j10));
    }

    private EditingBuffer(String str, long j10) {
        this(new AnnotatedString(str, null, null, 6, null), j10, (k) null);
    }
}
