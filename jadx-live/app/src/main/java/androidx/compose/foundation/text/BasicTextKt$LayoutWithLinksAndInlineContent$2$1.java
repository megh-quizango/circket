package androidx.compose.foundation.text;

import androidx.compose.ui.text.TextLayoutResult;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextKt$LayoutWithLinksAndInlineContent$2$1 extends t implements c {
    final /* synthetic */ c $onTextLayout;
    final /* synthetic */ TextLinkScope $textScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$LayoutWithLinksAndInlineContent$2$1(TextLinkScope textLinkScope, c cVar) {
        super(1);
        this.$textScope = textLinkScope;
        this.$onTextLayout = cVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TextLayoutResult) obj);
        return r0.f1833a;
    }

    public final void invoke(TextLayoutResult textLayoutResult) {
        TextLinkScope textLinkScope = this.$textScope;
        if (textLinkScope != null) {
            textLinkScope.setTextLayoutResult(textLayoutResult);
        }
        c cVar = this.$onTextLayout;
        if (cVar != null) {
            cVar.invoke(textLayoutResult);
        }
    }
}
