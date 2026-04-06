package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextDelegateKt {
    public static final int ceilToIntPx(float f) {
        return Math.round((float) Math.ceil(f));
    }

    /* JADX INFO: renamed from: updateTextDelegate-rm0N8CA, reason: not valid java name */
    public static final TextDelegate m1082updateTextDelegaterm0N8CA(TextDelegate textDelegate, AnnotatedString annotatedString, TextStyle textStyle, Density density, FontFamily.Resolver resolver, boolean z10, int i10, int i11, int i12, List<AnnotatedString.Range<Placeholder>> list) {
        FontFamily.Resolver resolver2;
        boolean z11;
        int i13;
        int i14;
        int i15;
        List<AnnotatedString.Range<Placeholder>> list2;
        if (s.b(textDelegate.getText(), annotatedString) && s.b(textDelegate.getStyle(), textStyle)) {
            z11 = z10;
            if (textDelegate.getSoftWrap() == z11) {
                i13 = i10;
                if (!TextOverflow.m6765equalsimpl0(textDelegate.m1080getOverflowgIe3tQ8(), i13)) {
                    resolver2 = resolver;
                    i14 = i11;
                    i15 = i12;
                    list2 = list;
                    return new TextDelegate(annotatedString, textStyle, i14, i15, z11, i13, density, resolver2, list2, null);
                }
                i14 = i11;
                if (textDelegate.getMaxLines() != i14) {
                    resolver2 = resolver;
                    i15 = i12;
                    list2 = list;
                    return new TextDelegate(annotatedString, textStyle, i14, i15, z11, i13, density, resolver2, list2, null);
                }
                i15 = i12;
                if (textDelegate.getMinLines() != i15 || !s.b(textDelegate.getDensity(), density)) {
                    resolver2 = resolver;
                    list2 = list;
                    return new TextDelegate(annotatedString, textStyle, i14, i15, z11, i13, density, resolver2, list2, null);
                }
                list2 = list;
                if (s.b(textDelegate.getPlaceholders(), list2)) {
                    resolver2 = resolver;
                    if (textDelegate.getFontFamilyResolver() == resolver2) {
                        return textDelegate;
                    }
                } else {
                    resolver2 = resolver;
                }
                return new TextDelegate(annotatedString, textStyle, i14, i15, z11, i13, density, resolver2, list2, null);
            }
            resolver2 = resolver;
        } else {
            resolver2 = resolver;
            z11 = z10;
        }
        i13 = i10;
        i14 = i11;
        i15 = i12;
        list2 = list;
        return new TextDelegate(annotatedString, textStyle, i14, i15, z11, i13, density, resolver2, list2, null);
    }

    /* JADX INFO: renamed from: updateTextDelegate-rm0N8CA$default, reason: not valid java name */
    public static /* synthetic */ TextDelegate m1083updateTextDelegaterm0N8CA$default(TextDelegate textDelegate, AnnotatedString annotatedString, TextStyle textStyle, Density density, FontFamily.Resolver resolver, boolean z10, int i10, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 32) != 0) {
            z10 = true;
        }
        if ((i13 & 64) != 0) {
            i10 = TextOverflow.Companion.m6774getClipgIe3tQ8();
        }
        if ((i13 & 128) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i13 & 256) != 0) {
            i12 = 1;
        }
        return m1082updateTextDelegaterm0N8CA(textDelegate, annotatedString, textStyle, density, resolver, z10, i10, i11, i12, list);
    }
}
