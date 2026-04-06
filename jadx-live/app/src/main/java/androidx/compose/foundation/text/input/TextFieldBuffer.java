package androidx.compose.foundation.text.input;

import a5.a;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.b;
import androidx.compose.foundation.text.input.internal.ChangeTracker;
import androidx.compose.foundation.text.input.internal.OffsetMappingCalculator;
import androidx.compose.foundation.text.input.internal.PartialGapBuffer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class TextFieldBuffer implements Appendable {
    public static final int $stable = 8;
    private ChangeTracker backingChangeTracker;
    private final PartialGapBuffer buffer;
    private final OffsetMappingCalculator offsetMappingCalculator;
    private final TextFieldCharSequence originalValue;
    private long selectionInChars;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @ExperimentalFoundationApi
    public interface ChangeList {
        int getChangeCount();

        /* JADX INFO: renamed from: getOriginalRange--jx7JFs, reason: not valid java name */
        long mo1132getOriginalRangejx7JFs(int i10);

        /* JADX INFO: renamed from: getRange--jx7JFs, reason: not valid java name */
        long mo1133getRangejx7JFs(int i10);
    }

    public TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2, OffsetMappingCalculator offsetMappingCalculator) {
        this.originalValue = textFieldCharSequence2;
        this.offsetMappingCalculator = offsetMappingCalculator;
        this.buffer = new PartialGapBuffer(textFieldCharSequence);
        this.backingChangeTracker = changeTracker != null ? new ChangeTracker(changeTracker) : null;
        this.selectionInChars = textFieldCharSequence.m1135getSelectiond9O1mEE();
    }

    private final void clearChangeList() {
        getChangeTracker().clearChanges();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ChangeTracker getChangeTracker() {
        ChangeTracker changeTracker = this.backingChangeTracker;
        if (changeTracker != null) {
            return changeTracker;
        }
        ChangeTracker changeTracker2 = new ChangeTracker(null, 1, 0 == true ? 1 : 0);
        this.backingChangeTracker = changeTracker2;
        return changeTracker2;
    }

    @ExperimentalFoundationApi
    public static /* synthetic */ void getChanges$annotations() {
    }

    private final void onTextWillChange(int i10, int i11, int i12) {
        int i13;
        getChangeTracker().trackChange(i10, i11, i12);
        OffsetMappingCalculator offsetMappingCalculator = this.offsetMappingCalculator;
        if (offsetMappingCalculator != null) {
            offsetMappingCalculator.recordEditOperation(i10, i11, i12);
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int iM6304getMinimpl = TextRange.m6304getMinimpl(m1129getSelectiond9O1mEE());
        int iM6303getMaximpl = TextRange.m6303getMaximpl(m1129getSelectiond9O1mEE());
        if (iM6303getMaximpl < iMin) {
            return;
        }
        if (iM6304getMinimpl <= iMin && iMax <= iM6303getMaximpl) {
            i13 = i12 - (iMax - iMin);
            if (iM6304getMinimpl == iM6303getMaximpl) {
            }
            iMin = iM6303getMaximpl + i13;
            this.selectionInChars = TextRangeKt.TextRange(iM6304getMinimpl, iMin);
        }
        if (iM6304getMinimpl > iMin && iM6303getMaximpl < iMax) {
            iMin += i12;
            iM6304getMinimpl = iMin;
        } else if (iM6304getMinimpl >= iMax) {
            i13 = i12 - (iMax - iMin);
        } else if (iMin < iM6304getMinimpl) {
            iM6304getMinimpl = iMin + i12;
            iMin = (i12 - (iMax - iMin)) + iM6303getMaximpl;
        }
        this.selectionInChars = TextRangeKt.TextRange(iM6304getMinimpl, iMin);
        iM6304getMinimpl += i13;
        iMin = iM6303getMaximpl + i13;
        this.selectionInChars = TextRangeKt.TextRange(iM6304getMinimpl, iMin);
    }

    public static /* synthetic */ void replace$foundation_release$default(TextFieldBuffer textFieldBuffer, int i10, int i11, CharSequence charSequence, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        int i15 = i12;
        if ((i14 & 16) != 0) {
            i13 = charSequence.length();
        }
        textFieldBuffer.replace$foundation_release(i10, i11, charSequence, i15, i13);
    }

    private final void requireValidIndex(int i10, boolean z10, boolean z11) {
        int i11 = z10 ? 0 : -1;
        int length = z11 ? getLength() : getLength() + 1;
        if (i11 > i10 || i10 >= length) {
            throw new IllegalArgumentException(a.m(a.o(i10, i11, "Expected ", " to be in [", ", "), length, ')').toString());
        }
    }

    /* JADX INFO: renamed from: requireValidRange-5zc-tL8, reason: not valid java name */
    private final void m1126requireValidRange5zctL8(long j10) {
        long jTextRange = TextRangeKt.TextRange(0, getLength());
        if (TextRange.m6296contains5zctL8(jTextRange, j10)) {
            return;
        }
        throw new IllegalArgumentException(("Expected " + ((Object) TextRange.m6309toStringimpl(j10)) + " to be in " + ((Object) TextRange.m6309toStringimpl(jTextRange))).toString());
    }

    /* JADX INFO: renamed from: toTextFieldCharSequence-udt6zUU$foundation_release$default, reason: not valid java name */
    public static /* synthetic */ TextFieldCharSequence m1127toTextFieldCharSequenceudt6zUU$foundation_release$default(TextFieldBuffer textFieldBuffer, long j10, TextRange textRange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = textFieldBuffer.m1129getSelectiond9O1mEE();
        }
        if ((i10 & 2) != 0) {
            textRange = null;
        }
        return textFieldBuffer.m1131toTextFieldCharSequenceudt6zUU$foundation_release(j10, textRange);
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            onTextWillChange(getLength(), getLength(), charSequence.length());
            PartialGapBuffer partialGapBuffer = this.buffer;
            PartialGapBuffer.replace$default(partialGapBuffer, partialGapBuffer.length(), this.buffer.length(), charSequence, 0, 0, 24, null);
        }
        return this;
    }

    public final CharSequence asCharSequence() {
        return this.buffer;
    }

    public final char charAt(int i10) {
        return this.buffer.charAt(i10);
    }

    public final ChangeList getChanges() {
        return getChangeTracker();
    }

    public final int getLength() {
        return this.buffer.length();
    }

    /* JADX INFO: renamed from: getOriginalSelection-d9O1mEE, reason: not valid java name */
    public final long m1128getOriginalSelectiond9O1mEE() {
        return this.originalValue.m1135getSelectiond9O1mEE();
    }

    public final CharSequence getOriginalText() {
        return this.originalValue.getText();
    }

    public final TextFieldCharSequence getOriginalValue$foundation_release() {
        return this.originalValue;
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m1129getSelectiond9O1mEE() {
        return this.selectionInChars;
    }

    public final boolean hasSelection() {
        return !TextRange.m6300getCollapsedimpl(m1129getSelectiond9O1mEE());
    }

    public final void placeCursorAfterCharAt(int i10) {
        requireValidIndex(i10, false, true);
        int i11 = i10 + 1;
        int length = getLength();
        if (i11 > length) {
            i11 = length;
        }
        this.selectionInChars = TextRangeKt.TextRange(i11);
    }

    public final void placeCursorBeforeCharAt(int i10) {
        requireValidIndex(i10, true, false);
        this.selectionInChars = TextRangeKt.TextRange(i10);
    }

    public final void replace(int i10, int i11, CharSequence charSequence) {
        replace$foundation_release(i10, i11, charSequence, 0, charSequence.length());
    }

    public final void replace$foundation_release(int i10, int i11, CharSequence charSequence, int i12, int i13) {
        if (i10 > i11) {
            throw new IllegalArgumentException(b.r("Expected start=", i10, " <= end=", i11).toString());
        }
        if (i12 > i13) {
            throw new IllegalArgumentException(b.r("Expected textStart=", i12, " <= textEnd=", i13).toString());
        }
        onTextWillChange(i10, i11, i13 - i12);
        this.buffer.replace(i10, i11, charSequence, i12, i13);
    }

    public final void revertAllChanges() {
        replace(0, getLength(), this.originalValue.toString());
        m1130setSelection5zctL8(this.originalValue.m1135getSelectiond9O1mEE());
        clearChangeList();
    }

    /* JADX INFO: renamed from: setSelection-5zc-tL8, reason: not valid java name */
    public final void m1130setSelection5zctL8(long j10) {
        m1126requireValidRange5zctL8(j10);
        this.selectionInChars = j10;
    }

    public final void setTextIfChanged$foundation_release(CharSequence charSequence) {
        int i10;
        int i11;
        PartialGapBuffer partialGapBuffer = this.buffer;
        int length = partialGapBuffer.length();
        int length2 = charSequence.length();
        boolean z10 = false;
        if (partialGapBuffer.length() <= 0 || charSequence.length() <= 0) {
            i10 = 0;
            i11 = 0;
        } else {
            int i12 = 0;
            int i13 = 0;
            boolean z11 = false;
            while (true) {
                if (!z10) {
                    if (partialGapBuffer.charAt(i12) == charSequence.charAt(i13)) {
                        i12++;
                        i13++;
                    } else {
                        z10 = true;
                    }
                }
                if (!z11) {
                    if (partialGapBuffer.charAt(length - 1) == charSequence.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z11 = true;
                    }
                }
                if (i12 >= length || i13 >= length2 || (z10 && z11)) {
                    break;
                }
            }
            i10 = i12;
            i11 = i13;
        }
        int i14 = length;
        int i15 = length2;
        if (i10 < i14 || i11 < i15) {
            replace$foundation_release(i10, i14, charSequence, i11, i15);
        }
    }

    public String toString() {
        return this.buffer.toString();
    }

    /* JADX INFO: renamed from: toTextFieldCharSequence-udt6zUU$foundation_release, reason: not valid java name */
    public final TextFieldCharSequence m1131toTextFieldCharSequenceudt6zUU$foundation_release(long j10, TextRange textRange) {
        return new TextFieldCharSequence(this.buffer.toString(), j10, textRange, null, 8, null);
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i10, int i11) {
        if (charSequence != null) {
            onTextWillChange(getLength(), getLength(), i11 - i10);
            PartialGapBuffer partialGapBuffer = this.buffer;
            PartialGapBuffer.replace$default(partialGapBuffer, partialGapBuffer.length(), this.buffer.length(), charSequence.subSequence(i10, i11), 0, 0, 24, null);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c) {
        onTextWillChange(getLength(), getLength(), 1);
        PartialGapBuffer partialGapBuffer = this.buffer;
        PartialGapBuffer.replace$default(partialGapBuffer, partialGapBuffer.length(), this.buffer.length(), String.valueOf(c), 0, 0, 24, null);
        return this;
    }

    public /* synthetic */ TextFieldBuffer(TextFieldCharSequence textFieldCharSequence, ChangeTracker changeTracker, TextFieldCharSequence textFieldCharSequence2, OffsetMappingCalculator offsetMappingCalculator, int i10, k kVar) {
        this(textFieldCharSequence, (i10 & 2) != 0 ? null : changeTracker, (i10 & 4) != 0 ? textFieldCharSequence : textFieldCharSequence2, (i10 & 8) != 0 ? null : offsetMappingCalculator);
    }
}
