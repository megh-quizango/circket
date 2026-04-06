package androidx.compose.foundation.text;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextKt$LayoutWithLinksAndInlineContent$4$1 extends t implements s9.a {
    final /* synthetic */ TextLinkScope $textScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextKt$LayoutWithLinksAndInlineContent$4$1(TextLinkScope textLinkScope) {
        super(0);
        this.$textScope = textLinkScope;
    }

    @Override // s9.a
    public final Boolean invoke() {
        TextLinkScope textLinkScope = this.$textScope;
        return Boolean.valueOf(textLinkScope != null ? ((Boolean) textLinkScope.getShouldMeasureLinks().invoke()).booleanValue() : false);
    }
}
