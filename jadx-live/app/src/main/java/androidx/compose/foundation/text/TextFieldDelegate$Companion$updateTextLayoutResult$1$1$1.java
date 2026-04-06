package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1 extends t implements c {
    final /* synthetic */ LayoutCoordinates $innerTextFieldCoordinates;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1(LayoutCoordinates layoutCoordinates) {
        super(1);
        this.$innerTextFieldCoordinates = layoutCoordinates;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m1096invoke58bKbWc(((Matrix) obj).m4396unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
    public final void m1096invoke58bKbWc(float[] fArr) {
        if (this.$innerTextFieldCoordinates.isAttached()) {
            LayoutCoordinatesKt.findRootCoordinates(this.$innerTextFieldCoordinates).mo5558transformFromEL8BTi8(this.$innerTextFieldCoordinates, fArr);
        }
    }
}
