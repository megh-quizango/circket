package androidx.compose.foundation.text;

import androidx.compose.runtime.State;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextLinkScope$LinksComposables$1$2$1 extends t implements c {
    final /* synthetic */ State<Boolean> $isFocused$delegate;
    final /* synthetic */ State<Boolean> $isHovered$delegate;
    final /* synthetic */ State<Boolean> $isPressed$delegate;
    final /* synthetic */ AnnotatedString.Range<LinkAnnotation> $range;
    final /* synthetic */ TextLinkScope this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextLinkScope$LinksComposables$1$2$1(TextLinkScope textLinkScope, AnnotatedString.Range<LinkAnnotation> range, State<Boolean> state, State<Boolean> state2, State<Boolean> state3) {
        super(1);
        this.this$0 = textLinkScope;
        this.$range = range;
        this.$isFocused$delegate = state;
        this.$isHovered$delegate = state2;
        this.$isPressed$delegate = state3;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TextAnnotatorScope) obj);
        return r0.f1833a;
    }

    public final void invoke(TextAnnotatorScope textAnnotatorScope) {
        TextLinkStyles styles;
        TextLinkStyles styles2;
        TextLinkStyles styles3;
        TextLinkScope textLinkScope = this.this$0;
        TextLinkStyles styles4 = this.$range.getItem().getStyles();
        SpanStyle pressedStyle = null;
        SpanStyle spanStyleMergeOrUse = textLinkScope.mergeOrUse(textLinkScope.mergeOrUse(styles4 != null ? styles4.getStyle() : null, (!TextLinkScope.LinksComposables$lambda$13$lambda$10(this.$isFocused$delegate) || (styles3 = this.$range.getItem().getStyles()) == null) ? null : styles3.getFocusedStyle()), (!TextLinkScope.LinksComposables$lambda$13$lambda$9(this.$isHovered$delegate) || (styles2 = this.$range.getItem().getStyles()) == null) ? null : styles2.getHoveredStyle());
        if (TextLinkScope.LinksComposables$lambda$13$lambda$11(this.$isPressed$delegate) && (styles = this.$range.getItem().getStyles()) != null) {
            pressedStyle = styles.getPressedStyle();
        }
        SpanStyle spanStyleMergeOrUse2 = textLinkScope.mergeOrUse(spanStyleMergeOrUse, pressedStyle);
        if (spanStyleMergeOrUse2 != null) {
            AnnotatedString.Range<LinkAnnotation> range = this.$range;
            textAnnotatorScope.replaceStyle(spanStyleMergeOrUse2, range.getStart(), range.getEnd());
        }
    }
}
