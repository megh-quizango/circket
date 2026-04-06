package androidx.compose.ui.text.platform.extensions;

import android.text.Spannable;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlaceholderVerticalAlign;
import androidx.compose.ui.text.android.style.PlaceholderSpan;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.emoji2.text.EmojiSpan;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaceholderExtensions_androidKt {
    /* JADX INFO: renamed from: getSpanUnit--R2X_6o, reason: not valid java name */
    private static final int m6575getSpanUnitR2X_6o(long j10) {
        long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
            return 0;
        }
        return TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA()) ? 1 : 2;
    }

    /* JADX INFO: renamed from: getSpanUnit--R2X_6o$annotations, reason: not valid java name */
    private static /* synthetic */ void m6576getSpanUnitR2X_6o$annotations(long j10) {
    }

    /* JADX INFO: renamed from: getSpanVerticalAlign-do9X-Gg, reason: not valid java name */
    private static final int m6577getSpanVerticalAligndo9XGg(int i10) {
        PlaceholderVerticalAlign.Companion companion = PlaceholderVerticalAlign.Companion;
        if (PlaceholderVerticalAlign.m6223equalsimpl0(i10, companion.m6227getAboveBaselineJ6kI3mc())) {
            return 0;
        }
        if (PlaceholderVerticalAlign.m6223equalsimpl0(i10, companion.m6233getTopJ6kI3mc())) {
            return 1;
        }
        if (PlaceholderVerticalAlign.m6223equalsimpl0(i10, companion.m6228getBottomJ6kI3mc())) {
            return 2;
        }
        if (PlaceholderVerticalAlign.m6223equalsimpl0(i10, companion.m6229getCenterJ6kI3mc())) {
            return 3;
        }
        if (PlaceholderVerticalAlign.m6223equalsimpl0(i10, companion.m6232getTextTopJ6kI3mc())) {
            return 4;
        }
        if (PlaceholderVerticalAlign.m6223equalsimpl0(i10, companion.m6230getTextBottomJ6kI3mc())) {
            return 5;
        }
        if (PlaceholderVerticalAlign.m6223equalsimpl0(i10, companion.m6231getTextCenterJ6kI3mc())) {
            return 6;
        }
        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
    }

    /* JADX INFO: renamed from: getSpanVerticalAlign-do9X-Gg$annotations, reason: not valid java name */
    private static /* synthetic */ void m6578getSpanVerticalAligndo9XGg$annotations(int i10) {
    }

    private static final void setPlaceholder(Spannable spannable, Placeholder placeholder, int i10, int i11, Density density) {
        for (Object obj : spannable.getSpans(i10, i11, EmojiSpan.class)) {
            spannable.removeSpan((EmojiSpan) obj);
        }
        SpannableExtensions_androidKt.setSpan(spannable, new PlaceholderSpan(TextUnit.m7033getValueimpl(placeholder.m6219getWidthXSAIIZE()), m6575getSpanUnitR2X_6o(placeholder.m6219getWidthXSAIIZE()), TextUnit.m7033getValueimpl(placeholder.m6217getHeightXSAIIZE()), m6575getSpanUnitR2X_6o(placeholder.m6217getHeightXSAIIZE()), density.getDensity() * density.getFontScale(), m6577getSpanVerticalAligndo9XGg(placeholder.m6218getPlaceholderVerticalAlignJ6kI3mc())), i10, i11);
    }

    public static final void setPlaceholders(Spannable spannable, List<AnnotatedString.Range<Placeholder>> list, Density density) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            AnnotatedString.Range<Placeholder> range = list.get(i10);
            setPlaceholder(spannable, range.component1(), range.component2(), range.component3(), density);
        }
    }
}
