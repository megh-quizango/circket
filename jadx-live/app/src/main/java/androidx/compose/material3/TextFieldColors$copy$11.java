package androidx.compose.material3;

import androidx.compose.foundation.text.selection.TextSelectionColors;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldColors$copy$11 extends t implements s9.a {
    final /* synthetic */ TextFieldColors this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldColors$copy$11(TextFieldColors textFieldColors) {
        super(0);
        this.this$0 = textFieldColors;
    }

    @Override // s9.a
    public final TextSelectionColors invoke() {
        return this.this$0.getTextSelectionColors();
    }
}
