package androidx.compose.ui.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.compose.ui.text.TextGranularity;
import androidx.compose.ui.text.android.SpannedExtensions_androidKt;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.style.IndentationFixSpan;
import androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidParagraph_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence attachIndentationFixSpan(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannableString == null) {
            spannableString = new SpannableString(charSequence);
        }
        if (!SpannedExtensions_androidKt.hasSpan(spannableString, IndentationFixSpan.class)) {
            SpannableExtensions_androidKt.setSpan(spannableString, new IndentationFixSpan(), spannableString.length() - 1, spannableString.length() - 1);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int numberOfLinesThatFitMaxHeight(TextLayout textLayout, int i10) {
        int lineCount = textLayout.getLineCount();
        for (int i11 = 0; i11 < lineCount; i11++) {
            if (textLayout.getLineBottom(i11) > i10) {
                return i11;
            }
        }
        return textLayout.getLineCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldAttachIndentationFixSpan(TextStyle textStyle, boolean z10) {
        if (z10 && !TextUnit.m7030equalsimpl0(textStyle.m6342getLetterSpacingXSAIIZE(), TextUnitKt.getSp(0)) && !TextUnit.m7030equalsimpl0(textStyle.m6342getLetterSpacingXSAIIZE(), TextUnit.Companion.m7044getUnspecifiedXSAIIZE())) {
            int iM6347getTextAligne0LSkKk = textStyle.m6347getTextAligne0LSkKk();
            TextAlign.Companion companion = TextAlign.Companion;
            if (!TextAlign.m6719equalsimpl0(iM6347getTextAligne0LSkKk, companion.m6729getUnspecifiede0LSkKk()) && !TextAlign.m6719equalsimpl0(textStyle.m6347getTextAligne0LSkKk(), companion.m6728getStarte0LSkKk()) && !TextAlign.m6719equalsimpl0(textStyle.m6347getTextAligne0LSkKk(), companion.m6725getJustifye0LSkKk())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutAlign-aXe7zB0, reason: not valid java name */
    public static final int m6135toLayoutAlignaXe7zB0(int i10) {
        TextAlign.Companion companion = TextAlign.Companion;
        if (TextAlign.m6719equalsimpl0(i10, companion.m6726getLefte0LSkKk())) {
            return 3;
        }
        if (TextAlign.m6719equalsimpl0(i10, companion.m6727getRighte0LSkKk())) {
            return 4;
        }
        if (TextAlign.m6719equalsimpl0(i10, companion.m6723getCentere0LSkKk())) {
            return 2;
        }
        return (!TextAlign.m6719equalsimpl0(i10, companion.m6728getStarte0LSkKk()) && TextAlign.m6719equalsimpl0(i10, companion.m6724getEnde0LSkKk())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutBreakStrategy-xImikfE, reason: not valid java name */
    public static final int m6136toLayoutBreakStrategyxImikfE(int i10) {
        LineBreak.Strategy.Companion companion = LineBreak.Strategy.Companion;
        if (LineBreak.Strategy.m6648equalsimpl0(i10, companion.m6654getSimplefcGXIks())) {
            return 0;
        }
        if (LineBreak.Strategy.m6648equalsimpl0(i10, companion.m6653getHighQualityfcGXIks())) {
            return 1;
        }
        return LineBreak.Strategy.m6648equalsimpl0(i10, companion.m6652getBalancedfcGXIks()) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutHyphenationFrequency--3fSNIE, reason: not valid java name */
    public static final int m6137toLayoutHyphenationFrequency3fSNIE(int i10) {
        Hyphens.Companion companion = Hyphens.Companion;
        if (Hyphens.m6617equalsimpl0(i10, companion.m6621getAutovmbZdU8())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        Hyphens.m6617equalsimpl0(i10, companion.m6622getNonevmbZdU8());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutLineBreakStyle-hpcqdu8, reason: not valid java name */
    public static final int m6138toLayoutLineBreakStylehpcqdu8(int i10) {
        LineBreak.Strictness.Companion companion = LineBreak.Strictness.Companion;
        if (LineBreak.Strictness.m6659equalsimpl0(i10, companion.m6663getDefaultusljTpc())) {
            return 0;
        }
        if (LineBreak.Strictness.m6659equalsimpl0(i10, companion.m6664getLooseusljTpc())) {
            return 1;
        }
        if (LineBreak.Strictness.m6659equalsimpl0(i10, companion.m6665getNormalusljTpc())) {
            return 2;
        }
        return LineBreak.Strictness.m6659equalsimpl0(i10, companion.m6666getStrictusljTpc()) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutLineBreakWordStyle-wPN0Rpw, reason: not valid java name */
    public static final int m6139toLayoutLineBreakWordStylewPN0Rpw(int i10) {
        LineBreak.WordBreak.Companion companion = LineBreak.WordBreak.Companion;
        return (!LineBreak.WordBreak.m6671equalsimpl0(i10, companion.m6675getDefaultjp8hJ3c()) && LineBreak.WordBreak.m6671equalsimpl0(i10, companion.m6676getPhrasejp8hJ3c())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toLayoutTextGranularity-duNsdkg, reason: not valid java name */
    public static final int m6140toLayoutTextGranularityduNsdkg(int i10) {
        TextGranularity.Companion companion = TextGranularity.Companion;
        return (!TextGranularity.m6264equalsimpl0(i10, companion.m6268getCharacterDRrd7Zo()) && TextGranularity.m6264equalsimpl0(i10, companion.m6269getWordDRrd7Zo())) ? 1 : 0;
    }
}
