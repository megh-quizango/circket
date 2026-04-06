package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextKt$LayoutWithLinksAndInlineContent$styledText$1$1 extends t implements s9.a {
    final /* synthetic */ AnnotatedString $text;
    final /* synthetic */ TextLinkScope $textScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$LayoutWithLinksAndInlineContent$styledText$1$1(TextLinkScope textLinkScope, AnnotatedString annotatedString) {
        super(0);
        this.$textScope = textLinkScope;
        this.$text = annotatedString;
    }

    @Override // s9.a
    public final AnnotatedString invoke() {
        AnnotatedString annotatedStringApplyAnnotators$foundation_release;
        TextLinkScope textLinkScope = this.$textScope;
        return (textLinkScope == null || (annotatedStringApplyAnnotators$foundation_release = textLinkScope.applyAnnotators$foundation_release()) == null) ? this.$text : annotatedStringApplyAnnotators$foundation_release;
    }
}
