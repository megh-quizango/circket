package androidx.compose.material3;

import androidx.compose.material3.internal.DateInputFormat;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import ba.a0;
import kotlin.jvm.internal.s;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class DateVisualTransformation implements VisualTransformation {
    private final int dateFormatLength;
    private final DateInputFormat dateInputFormat;
    private final DateVisualTransformation$dateOffsetTranslator$1 dateOffsetTranslator = new OffsetMapping() { // from class: androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1
        @Override // androidx.compose.ui.text.input.OffsetMapping
        public int originalToTransformed(int i10) {
            return i10 < this.this$0.firstDelimiterOffset ? i10 : i10 < this.this$0.secondDelimiterOffset ? i10 + 1 : i10 <= this.this$0.dateFormatLength ? i10 + 2 : this.this$0.dateFormatLength + 2;
        }

        @Override // androidx.compose.ui.text.input.OffsetMapping
        public int transformedToOriginal(int i10) {
            return i10 <= this.this$0.firstDelimiterOffset + (-1) ? i10 : i10 <= this.this$0.secondDelimiterOffset + (-1) ? i10 - 1 : i10 <= this.this$0.dateFormatLength + 1 ? i10 - 2 : this.this$0.dateFormatLength;
        }
    };
    private final int firstDelimiterOffset;
    private final int secondDelimiterOffset;

    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1] */
    public DateVisualTransformation(DateInputFormat dateInputFormat) {
        this.dateInputFormat = dateInputFormat;
        this.firstDelimiterOffset = a0.z(dateInputFormat.getPatternWithDelimiters(), dateInputFormat.getDelimiter(), 0, 6);
        this.secondDelimiterOffset = a0.E(dateInputFormat.getPatternWithDelimiters(), dateInputFormat.getDelimiter(), 0, 6);
        this.dateFormatLength = dateInputFormat.getPatternWithoutDelimiters().length();
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public TransformedText filter(AnnotatedString annotatedString) {
        String text;
        int i10 = 0;
        if (annotatedString.getText().length() > this.dateFormatLength) {
            String text2 = annotatedString.getText();
            f range = h.h(0, this.dateFormatLength);
            s.g(text2, "<this>");
            s.g(range, "range");
            text = text2.substring(range.f4030j, range.k + 1);
            s.f(text, "substring(...)");
        } else {
            text = annotatedString.getText();
        }
        String string = "";
        int i11 = 0;
        while (i10 < text.length()) {
            int i12 = i11 + 1;
            String str = string + text.charAt(i10);
            if (i12 == this.firstDelimiterOffset || i11 + 2 == this.secondDelimiterOffset) {
                StringBuilder sbY = androidx.compose.foundation.b.y(str);
                sbY.append(this.dateInputFormat.getDelimiter());
                string = sbY.toString();
            } else {
                string = str;
            }
            i10++;
            i11 = i12;
        }
        return new TransformedText(new AnnotatedString(string, null, null, 6, null), this.dateOffsetTranslator);
    }
}
