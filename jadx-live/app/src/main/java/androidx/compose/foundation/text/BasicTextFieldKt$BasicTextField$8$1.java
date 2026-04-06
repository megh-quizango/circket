package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.input.TextFieldValue;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextFieldKt$BasicTextField$8$1 extends t implements c {
    final /* synthetic */ MutableState<String> $lastTextValue$delegate;
    final /* synthetic */ c $onValueChange;
    final /* synthetic */ MutableState<TextFieldValue> $textFieldValueState$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$BasicTextField$8$1(c cVar, MutableState<TextFieldValue> mutableState, MutableState<String> mutableState2) {
        super(1);
        this.$onValueChange = cVar;
        this.$textFieldValueState$delegate = mutableState;
        this.$lastTextValue$delegate = mutableState2;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TextFieldValue) obj);
        return r0.f1833a;
    }

    public final void invoke(TextFieldValue textFieldValue) {
        this.$textFieldValueState$delegate.setValue(textFieldValue);
        boolean zB = s.b(BasicTextFieldKt.BasicTextField$lambda$25(this.$lastTextValue$delegate), textFieldValue.getText());
        this.$lastTextValue$delegate.setValue(textFieldValue.getText());
        if (zB) {
            return;
        }
        this.$onValueChange.invoke(textFieldValue.getText());
    }
}
