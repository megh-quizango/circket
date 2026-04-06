package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorComponent$drawVectorBlock$1 extends t implements c {
    final /* synthetic */ VectorComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VectorComponent$drawVectorBlock$1(VectorComponent vectorComponent) {
        super(1);
        this.this$0 = vectorComponent;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        GroupComponent root = this.this$0.getRoot();
        VectorComponent vectorComponent = this.this$0;
        float f = vectorComponent.rootScaleX;
        float f8 = vectorComponent.rootScaleY;
        long jM3904getZeroF1C5BW0 = Offset.Companion.m3904getZeroF1C5BW0();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4628scale0AR0LA0(f, f8, jM3904getZeroF1C5BW0);
            root.draw(drawScope);
        } finally {
            a5.a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }
}
