package androidx.compose.foundation.text.input;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldStateKt$rememberTextFieldState$1$1 extends t implements a {
    final /* synthetic */ long $initialSelection;
    final /* synthetic */ String $initialText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldStateKt$rememberTextFieldState$1$1(String str, long j10) {
        super(0);
        this.$initialText = str;
        this.$initialSelection = j10;
    }

    @Override // s9.a
    public final TextFieldState invoke() {
        return new TextFieldState(this.$initialText, this.$initialSelection, (k) null);
    }
}
