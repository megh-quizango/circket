package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.TextLayoutResult;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1 extends t implements s9.a {
    final /* synthetic */ TextLayoutState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1(TextLayoutState textLayoutState) {
        super(0);
        this.this$0 = textLayoutState;
    }

    @Override // s9.a
    public final TextLayoutResult invoke() {
        return this.this$0.layoutCache.getValue();
    }
}
