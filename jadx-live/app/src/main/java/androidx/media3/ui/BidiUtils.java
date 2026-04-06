package androidx.media3.ui;

import android.text.BidiFormatter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextDirectionHeuristics;
import androidx.annotation.Nullable;
import androidx.media3.common.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o3.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class BidiUtils {
    private static final String TAG = "BidiUtils";
    private static final z LF_SPLITTER = z.a("\n");
    private static final z CRLF_SPLITTER = z.a("\r\n");
    private static final o3.m LF_JOINER = new o3.m("\n");

    public static boolean containsRtl(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
            byte directionality = Character.getDirectionality(iCodePointAt);
            if (directionality == 1 || directionality == 2 || directionality == 16 || directionality == 17) {
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    public static CharSequence wrapText(CharSequence charSequence) {
        Spanned spanned;
        Object[] spans;
        int[] iArr;
        int[] iArr2;
        List<String> listB;
        int i10;
        BidiFormatter bidiFormatter = BidiFormatter.getInstance();
        int i11 = 0;
        if (charSequence instanceof Spanned) {
            spanned = (Spanned) charSequence;
            spans = spanned.getSpans(0, charSequence.length(), Object.class);
            iArr = new int[spans.length];
            iArr2 = new int[spans.length];
            Arrays.fill(iArr, -1);
            Arrays.fill(iArr2, -1);
        } else {
            spanned = null;
            spans = null;
            iArr = null;
            iArr2 = null;
        }
        if (charSequence.toString().contains("\r\n")) {
            listB = CRLF_SPLITTER.b(charSequence);
            i10 = 2;
        } else {
            listB = LF_SPLITTER.b(charSequence);
            i10 = 1;
        }
        ArrayList arrayList = new ArrayList(listB.size());
        int i12 = 0;
        int iC = 0;
        for (String str : listB) {
            String strUnicodeWrap = bidiFormatter.unicodeWrap(str, TextDirectionHeuristics.LTR);
            if (spans != null) {
                spanned.getClass();
                iArr.getClass();
                iArr2.getClass();
                int length = strUnicodeWrap.length() - str.length();
                if (length > 0) {
                    i12++;
                }
                for (int i13 = i11; i13 < spans.length; i13++) {
                    if (iArr[i13] < 0 && spanned.getSpanStart(spans[i13]) >= iC) {
                        if (spanned.getSpanStart(spans[i13]) < str.length() + iC) {
                            iArr[i13] = i12;
                        }
                    }
                    if (iArr2[i13] < 0 && spanned.getSpanEnd(spans[i13]) - 1 >= iC && spanned.getSpanEnd(spans[i13]) - 1 < str.length() + iC) {
                        iArr2[i13] = i12;
                    }
                }
                iC = androidx.compose.ui.graphics.vector.a.c(i10, iC, str);
                if (length > 0) {
                    i12++;
                }
            }
            arrayList.add(strUnicodeWrap);
            i11 = 0;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(LF_JOINER.b(arrayList));
        if (spans != null) {
            spanned.getClass();
            iArr.getClass();
            iArr2.getClass();
            for (int i14 = 0; i14 < spans.length; i14++) {
                int spanStart = spanned.getSpanStart(spans[i14]) + iArr[i14];
                int spanEnd = spanned.getSpanEnd(spans[i14]) + iArr2[i14];
                int spanFlags = spanned.getSpanFlags(spans[i14]);
                if (spanStart < 0 || spanStart >= spannableStringBuilder.length() || spanEnd < 0 || spanEnd > spannableStringBuilder.length()) {
                    StringBuilder sbO = a5.a.o(spanStart, spanEnd, "Span out of bounds: start=", ",end=", ",len=");
                    sbO.append(spannableStringBuilder.length());
                    Log.w(TAG, sbO.toString());
                } else {
                    spannableStringBuilder.setSpan(spans[i14], spanStart, spanEnd, spanFlags);
                }
            }
        }
        return spannableStringBuilder;
    }
}
