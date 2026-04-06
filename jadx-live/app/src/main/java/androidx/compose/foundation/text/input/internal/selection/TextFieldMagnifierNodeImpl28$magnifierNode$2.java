package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSizeKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldMagnifierNodeImpl28$magnifierNode$2 extends t implements c {
    final /* synthetic */ TextFieldMagnifierNodeImpl28 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldMagnifierNodeImpl28$magnifierNode$2(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28) {
        super(1);
        this.this$0 = textFieldMagnifierNodeImpl28;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m1279invokeEaSLcWc(((DpSize) obj).m6945unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-EaSLcWc, reason: not valid java name */
    public final void m1279invokeEaSLcWc(long j10) {
        TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = this.this$0;
        Density density = (Density) CompositionLocalConsumerModifierNodeKt.currentValueOf(textFieldMagnifierNodeImpl28, CompositionLocalsKt.getLocalDensity());
        textFieldMagnifierNodeImpl28.m1277setMagnifierSizeozmzZPI(IntSizeKt.IntSize(density.mo368roundToPx0680j_4(DpSize.m6937getWidthD9Ej5fM(j10)), density.mo368roundToPx0680j_4(DpSize.m6935getHeightD9Ej5fM(j10))));
    }
}
