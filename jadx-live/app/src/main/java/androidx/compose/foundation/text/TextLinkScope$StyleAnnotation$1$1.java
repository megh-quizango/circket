package androidx.compose.foundation.text;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextLinkScope$StyleAnnotation$1$1 extends t implements c {
    final /* synthetic */ c $block;
    final /* synthetic */ TextLinkScope this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextLinkScope$StyleAnnotation$1$1(TextLinkScope textLinkScope, c cVar) {
        super(1);
        this.this$0 = textLinkScope;
        this.$block = cVar;
    }

    @Override // s9.c
    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
        this.this$0.annotators.add(this.$block);
        final TextLinkScope textLinkScope = this.this$0;
        final c cVar = this.$block;
        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$1$1$invoke$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                textLinkScope.annotators.remove(cVar);
            }
        };
    }
}
