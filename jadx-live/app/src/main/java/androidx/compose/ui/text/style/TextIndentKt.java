package androidx.compose.ui.text.style;

import androidx.compose.ui.text.SpanStyleKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TextIndentKt {
    public static final TextIndent lerp(TextIndent textIndent, TextIndent textIndent2, float f) {
        return new TextIndent(SpanStyleKt.m6253lerpTextUnitInheritableC3pnCVY(textIndent.m6747getFirstLineXSAIIZE(), textIndent2.m6747getFirstLineXSAIIZE(), f), SpanStyleKt.m6253lerpTextUnitInheritableC3pnCVY(textIndent.m6748getRestLineXSAIIZE(), textIndent2.m6748getRestLineXSAIIZE(), f), null);
    }
}
