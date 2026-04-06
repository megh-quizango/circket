package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.text.TextRangeKt;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDecoratorModifierNode$dragAndDropNode$5 extends t implements s9.c {
    final /* synthetic */ TextFieldDecoratorModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDecoratorModifierNode$dragAndDropNode$5(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        super(1);
        this.this$0 = textFieldDecoratorModifierNode;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m1225invokek4lQ0M(((Offset) obj).m3898unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
    public final void m1225invokek4lQ0M(long j10) {
        long jM1251fromWindowToDecorationUv8p0NA = TextLayoutStateKt.m1251fromWindowToDecorationUv8p0NA(this.this$0.getTextLayoutState(), j10);
        this.this$0.getTextFieldState().m1261selectCharsIn5zctL8(TextRangeKt.TextRange(TextLayoutState.m1241getOffsetForPosition3MmeM6k$default(this.this$0.getTextLayoutState(), jM1251fromWindowToDecorationUv8p0NA, false, 2, null)));
        this.this$0.getTextFieldSelectionState().m1298updateHandleDraggingUv8p0NA(Handle.Cursor, jM1251fromWindowToDecorationUv8p0NA);
    }
}
