package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.EmojiSupportMatch;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Density;
import androidx.core.text.TextUtilsCompat;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidParagraphIntrinsics_androidKt {
    public static final ParagraphIntrinsics ActualParagraphIntrinsics(String str, TextStyle textStyle, List<? extends AnnotatedString.Range<? extends AnnotatedString.Annotation>> list, List<AnnotatedString.Range<Placeholder>> list2, Density density, FontFamily.Resolver resolver) {
        return new AndroidParagraphIntrinsics(str, textStyle, list, list2, resolver, density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getHasEmojiCompat(TextStyle textStyle) {
        PlatformParagraphStyle paragraphStyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        return !(((platformStyle == null || (paragraphStyle = platformStyle.getParagraphStyle()) == null) ? null : EmojiSupportMatch.m6153boximpl(paragraphStyle.m6234getEmojiSupportMatch_3YsG6Y())) == null ? false : EmojiSupportMatch.m6156equalsimpl0(r1.m6159unboximpl(), EmojiSupportMatch.Companion.m6162getNone_3YsG6Y()));
    }

    /* JADX INFO: renamed from: resolveTextDirectionHeuristics-HklW4sA, reason: not valid java name */
    public static final int m6562resolveTextDirectionHeuristicsHklW4sA(int i10, LocaleList localeList) {
        Locale platformLocale;
        TextDirection.Companion companion = TextDirection.Companion;
        if (TextDirection.m6733equalsimpl0(i10, companion.m6738getContentOrLtrs_7Xco())) {
            return 2;
        }
        if (TextDirection.m6733equalsimpl0(i10, companion.m6739getContentOrRtls_7Xco())) {
            return 3;
        }
        if (TextDirection.m6733equalsimpl0(i10, companion.m6740getLtrs_7Xco())) {
            return 0;
        }
        if (TextDirection.m6733equalsimpl0(i10, companion.m6741getRtls_7Xco())) {
            return 1;
        }
        if (!TextDirection.m6733equalsimpl0(i10, companion.m6737getContents_7Xco()) && !TextDirection.m6733equalsimpl0(i10, companion.m6742getUnspecifieds_7Xco())) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (localeList == null || (platformLocale = localeList.get(0).getPlatformLocale()) == null) {
            platformLocale = Locale.getDefault();
        }
        int layoutDirectionFromLocale = TextUtilsCompat.getLayoutDirectionFromLocale(platformLocale);
        return (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) ? 2 : 3;
    }

    /* JADX INFO: renamed from: resolveTextDirectionHeuristics-HklW4sA$default, reason: not valid java name */
    public static /* synthetic */ int m6563resolveTextDirectionHeuristicsHklW4sA$default(int i10, LocaleList localeList, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            localeList = null;
        }
        return m6562resolveTextDirectionHeuristicsHklW4sA(i10, localeList);
    }
}
