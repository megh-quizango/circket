package androidx.compose.foundation.text;

import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextLinkScope$LinksComposables$1$1$1 extends t implements s9.a {
    final /* synthetic */ AnnotatedString.Range<LinkAnnotation> $range;
    final /* synthetic */ UriHandler $uriHandler;
    final /* synthetic */ TextLinkScope this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextLinkScope$LinksComposables$1$1$1(TextLinkScope textLinkScope, AnnotatedString.Range<LinkAnnotation> range, UriHandler uriHandler) {
        super(0);
        this.this$0 = textLinkScope;
        this.$range = range;
        this.$uriHandler = uriHandler;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1123invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1123invoke() {
        this.this$0.handleLink(this.$range.getItem(), this.$uriHandler);
    }
}
