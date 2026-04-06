package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.ToCharArray_androidKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import ba.y;
import d9.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class TextFieldCharSequence implements CharSequence {
    public static final int $stable = 8;
    private final TextRange composition;
    private final q highlight;
    private final long selection;
    private final CharSequence text;

    public /* synthetic */ TextFieldCharSequence(CharSequence charSequence, long j10, TextRange textRange, q qVar, k kVar) {
        this(charSequence, j10, textRange, qVar);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public final boolean contentEquals(CharSequence charSequence) {
        return y.i(this.text, charSequence);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextFieldCharSequence.class != obj.getClass()) {
            return false;
        }
        TextFieldCharSequence textFieldCharSequence = (TextFieldCharSequence) obj;
        return TextRange.m6299equalsimpl0(this.selection, textFieldCharSequence.selection) && s.b(this.composition, textFieldCharSequence.composition) && s.b(this.highlight, textFieldCharSequence.highlight) && contentEquals(textFieldCharSequence.text);
    }

    public char get(int i10) {
        return this.text.charAt(i10);
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA, reason: not valid java name */
    public final TextRange m1134getCompositionMzsxiRA() {
        return this.composition;
    }

    public final q getHighlight() {
        return this.highlight;
    }

    public int getLength() {
        return this.text.length();
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m1135getSelectiond9O1mEE() {
        return this.selection;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        int iM6307hashCodeimpl = (TextRange.m6307hashCodeimpl(this.selection) + (this.text.hashCode() * 31)) * 31;
        TextRange textRange = this.composition;
        int iM6307hashCodeimpl2 = (iM6307hashCodeimpl + (textRange != null ? TextRange.m6307hashCodeimpl(textRange.m6310unboximpl()) : 0)) * 31;
        q qVar = this.highlight;
        return iM6307hashCodeimpl2 + (qVar != null ? qVar.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return getLength();
    }

    public final boolean shouldShowSelection() {
        return this.highlight == null;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.text.subSequence(i10, i11);
    }

    public final void toCharArray(char[] cArr, int i10, int i11, int i12) {
        ToCharArray_androidKt.toCharArray(this.text, cArr, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.text.toString();
    }

    private TextFieldCharSequence(CharSequence charSequence, long j10, TextRange textRange, q qVar) {
        this.text = charSequence instanceof TextFieldCharSequence ? ((TextFieldCharSequence) charSequence).text : charSequence;
        this.selection = TextRangeKt.m6312coerceIn8ffj60Q(j10, 0, charSequence.length());
        this.composition = textRange != null ? TextRange.m6294boximpl(TextRangeKt.m6312coerceIn8ffj60Q(textRange.m6310unboximpl(), 0, charSequence.length())) : null;
        this.highlight = qVar != null ? new q(qVar.f1832j, TextRange.m6294boximpl(TextRangeKt.m6312coerceIn8ffj60Q(((TextRange) qVar.k).m6310unboximpl(), 0, charSequence.length()))) : null;
    }

    public /* synthetic */ TextFieldCharSequence(String str, long j10, TextRange textRange, q qVar, int i10, k kVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? TextRange.Companion.m6311getZerod9O1mEE() : j10, (i10 & 4) != 0 ? null : textRange, (i10 & 8) != 0 ? null : qVar, null);
    }
}
