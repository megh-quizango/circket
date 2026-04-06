package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.ImeAction;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LegacyTextFieldState$onImeActionPerformed$1 extends t implements c {
    final /* synthetic */ LegacyTextFieldState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyTextFieldState$onImeActionPerformed$1(LegacyTextFieldState legacyTextFieldState) {
        super(1);
        this.this$0 = legacyTextFieldState;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m1044invokeKlQnJC8(((ImeAction) obj).m6475unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
    public final void m1044invokeKlQnJC8(int i10) {
        this.this$0.keyboardActionRunner.m1020runActionKlQnJC8(i10);
    }
}
