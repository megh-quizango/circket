package androidx.compose.foundation.text.input.internal;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$1 extends t implements s9.a {
    final /* synthetic */ TransformedTextFieldState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$1(TransformedTextFieldState transformedTextFieldState) {
        super(0);
        this.$state = transformedTextFieldState;
    }

    @Override // s9.a
    public final String invoke() {
        return "createInputConnection(value=\"" + ((Object) this.$state.getVisualText()) + "\")";
    }
}
