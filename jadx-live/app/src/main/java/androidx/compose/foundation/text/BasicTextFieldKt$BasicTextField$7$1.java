package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextFieldKt$BasicTextField$7$1 extends t implements s9.a {
    final /* synthetic */ TextFieldValue $textFieldValue;
    final /* synthetic */ MutableState<TextFieldValue> $textFieldValueState$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$BasicTextField$7$1(TextFieldValue textFieldValue, MutableState<TextFieldValue> mutableState) {
        super(0);
        this.$textFieldValue = textFieldValue;
        this.$textFieldValueState$delegate = mutableState;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m987invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m987invoke() {
        if (TextRange.m6299equalsimpl0(this.$textFieldValue.m6554getSelectiond9O1mEE(), BasicTextFieldKt.BasicTextField$lambda$21(this.$textFieldValueState$delegate).m6554getSelectiond9O1mEE()) && s.b(this.$textFieldValue.m6553getCompositionMzsxiRA(), BasicTextFieldKt.BasicTextField$lambda$21(this.$textFieldValueState$delegate).m6553getCompositionMzsxiRA())) {
            return;
        }
        this.$textFieldValueState$delegate.setValue(this.$textFieldValue);
    }
}
