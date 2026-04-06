package androidx.compose.ui.text;

import androidx.activity.v;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.util.ListUtilsKt;
import e9.d0;
import e9.m0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MultiParagraphKt {
    private static final <T> int fastBinarySearch(List<? extends T> list, s9.c cVar) {
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int iIntValue = ((Number) cVar.invoke(list.get(i11))).intValue();
            if (iIntValue < 0) {
                i10 = i11 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int findParagraphByIndex(List<ParagraphInfo> list, int i10) {
        int i11;
        int endIndex = ((ParagraphInfo) m0.H(list)).getEndIndex();
        boolean z10 = false;
        if (!(i10 <= ((ParagraphInfo) m0.H(list)).getEndIndex())) {
            InlineClassHelperKt.throwIllegalArgumentException("Index " + i10 + " should be less or equal than last line's end " + endIndex);
        }
        int size = list.size() - 1;
        int i12 = 0;
        while (true) {
            if (i12 > size) {
                i11 = -(i12 + 1);
                break;
            }
            i11 = (i12 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i11);
            byte b = paragraphInfo.getStartIndex() > i10 ? (byte) 1 : paragraphInfo.getEndIndex() <= i10 ? (byte) -1 : (byte) 0;
            if (b >= 0) {
                if (b <= 0) {
                    break;
                }
                size = i11 - 1;
            } else {
                i12 = i11 + 1;
            }
        }
        if (i11 >= 0 && i11 < list.size()) {
            z10 = true;
        }
        if (!z10) {
            StringBuilder sbP = a5.a.p(i11, "Found paragraph index ", " should be in range [0, ");
            sbP.append(list.size());
            sbP.append(").\nDebug info: index=");
            sbP.append(i10);
            sbP.append(", paragraphs=[");
            sbP.append(ListUtilsKt.fastJoinToString$default(list, null, null, null, 0, null, new v(6), 31, null));
            sbP.append(']');
            InlineClassHelperKt.throwIllegalArgumentException(sbP.toString());
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence findParagraphByIndex$lambda$3$lambda$2(ParagraphInfo paragraphInfo) {
        return "[" + paragraphInfo.getStartIndex() + ", " + paragraphInfo.getEndIndex() + ')';
    }

    public static final int findParagraphByLineIndex(List<ParagraphInfo> list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i12);
            byte b = paragraphInfo.getStartLineIndex() > i10 ? (byte) 1 : paragraphInfo.getEndLineIndex() <= i10 ? (byte) -1 : (byte) 0;
            if (b < 0) {
                i11 = i12 + 1;
            } else {
                if (b <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final int findParagraphByY(List<ParagraphInfo> list, float f) {
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((ParagraphInfo) m0.H(list)).getBottom()) {
            return d0.h(list);
        }
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i11);
            byte b = paragraphInfo.getTop() > f ? (byte) 1 : paragraphInfo.getBottom() <= f ? (byte) -1 : (byte) 0;
            if (b < 0) {
                i10 = i11 + 1;
            } else {
                if (b <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: findParagraphsByRange-Sb-Bc2M, reason: not valid java name */
    public static final void m6173findParagraphsByRangeSbBc2M(List<ParagraphInfo> list, long j10, s9.c cVar) {
        int size = list.size();
        for (int iFindParagraphByIndex = findParagraphByIndex(list, TextRange.m6304getMinimpl(j10)); iFindParagraphByIndex < size; iFindParagraphByIndex++) {
            ParagraphInfo paragraphInfo = list.get(iFindParagraphByIndex);
            if (paragraphInfo.getStartIndex() >= TextRange.m6303getMaximpl(j10)) {
                return;
            }
            if (paragraphInfo.getStartIndex() != paragraphInfo.getEndIndex()) {
                cVar.invoke(paragraphInfo);
            }
        }
    }
}
