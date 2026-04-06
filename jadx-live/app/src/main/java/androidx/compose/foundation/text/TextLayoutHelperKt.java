package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextLayoutHelperKt {
    /* JADX INFO: renamed from: canReuse-7_7YC6M, reason: not valid java name */
    public static final boolean m1114canReuse7_7YC6M(TextLayoutResult textLayoutResult, AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range<Placeholder>> list, int i10, boolean z10, int i11, Density density, LayoutDirection layoutDirection, FontFamily.Resolver resolver, long j10) {
        TextLayoutInput layoutInput = textLayoutResult.getLayoutInput();
        if (textLayoutResult.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts() || !s.b(layoutInput.getText(), annotatedString) || !layoutInput.getStyle().hasSameLayoutAffectingAttributes(textStyle) || !s.b(layoutInput.getPlaceholders(), list) || layoutInput.getMaxLines() != i10 || layoutInput.getSoftWrap() != z10 || !TextOverflow.m6765equalsimpl0(layoutInput.m6273getOverflowgIe3tQ8(), i11) || !s.b(layoutInput.getDensity(), density) || layoutInput.getLayoutDirection() != layoutDirection || !s.b(layoutInput.getFontFamilyResolver(), resolver) || Constraints.m6794getMinWidthimpl(j10) != Constraints.m6794getMinWidthimpl(layoutInput.m6272getConstraintsmsEJaDk())) {
            return false;
        }
        if (z10 || TextOverflow.m6765equalsimpl0(i11, TextOverflow.Companion.m6775getEllipsisgIe3tQ8())) {
            return Constraints.m6792getMaxWidthimpl(j10) == Constraints.m6792getMaxWidthimpl(layoutInput.m6272getConstraintsmsEJaDk()) && Constraints.m6791getMaxHeightimpl(j10) == Constraints.m6791getMaxHeightimpl(layoutInput.m6272getConstraintsmsEJaDk());
        }
        return true;
    }
}
